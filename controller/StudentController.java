package controller;

import db.DBconnection;
import java.sql.*;
import java.util.ArrayList;
import model.Student;

public class StudentController {

    public static void addStudent(Student s) {
        String query = "insert into students values (?,?,?,?,?,?)";
        try (Connection con = DBconnection.getConnection(); PreparedStatement pst = con.prepareStatement(query)) {

            pst.setString(1, s.getRollNo());
            pst.setString(2, s.getName());
            pst.setString(3, s.getEmail());
            pst.setString(4, s.getPhoneNo());
            pst.setString(5, s.getDepartment());
            pst.setInt(6, s.getYear());

            int rows = pst.executeUpdate();

            System.out.println(rows + " student added!");
            con.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static void removeStudent(String rollNo) {
        String query = "DELETE FROM STUDENTS WHERE student_id=?";
        try (Connection con = DBconnection.getConnection(); PreparedStatement pst = con.prepareStatement(query)) {

            pst.setString(1, rollNo);
            int success = pst.executeUpdate();
            if (success == 1) {
                System.out.println("Student deleted successfully!");
            } else {
                System.out.println("Error!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static Student getStudentById(String id) {
        String query = "SELECT * FROM STUDENTS WHERE student_id=?";
        try (Connection con = DBconnection.getConnection(); PreparedStatement pst = con.prepareStatement(query)) {

            pst.setString(1, id);
            ResultSet rs = pst.executeQuery();
            if (rs.next()) {

                Student s = new Student(
                        rs.getString("student_id"),
                        rs.getString("name"),
                        rs.getString("email"),
                        rs.getString("phoneno"),
                        rs.getString("dept"),
                        rs.getInt("year")
                );
                return s;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static boolean updateStudent(Student student) {

        String query = "UPDATE students SET name=?, phoneno=?, email=?, dept=?, year=? WHERE student_id=?";

        try (Connection con = DBconnection.getConnection(); PreparedStatement pst = con.prepareStatement(query)) {

            pst.setString(1, student.getName());
            pst.setString(2, student.getPhoneNo());
            pst.setString(3, student.getEmail());
            pst.setString(4, student.getDepartment());
            pst.setInt(5, student.getYear());
            pst.setString(6, student.getRollNo());

            int rows = pst.executeUpdate();

            return rows > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static ArrayList<Student> getAllStudents() {
        String query = "SELECT * FROM STUDENTS";
        ArrayList<Student> studentList=new ArrayList<>();
        try {
            Connection con = DBconnection.getConnection();
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery(query);

            while (rs.next()) {
                Student s = new Student(
                    rs.getString("student_id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("phoneno"),
                    rs.getString("dept"),
                    rs.getInt("year")
                );
                studentList.add(s);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return studentList;
    }

}
