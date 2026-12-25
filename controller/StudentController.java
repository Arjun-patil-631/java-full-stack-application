package controller;

import java.sql.*;
import model.Student;
import db.DBconnection;

public class StudentController{
    public static void addStudent(Student s){
        String query="insert into students values (?,?,?,?,?,?)";
        try (Connection con=DBconnection.getConnection();
            PreparedStatement pst =con.prepareStatement(query)){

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

    public static void removeStudent(String rollNo){
        String query="DELETE FROM STUDENTS WHERE student_id=?";
        try(Connection con=DBconnection.getConnection();
            PreparedStatement pst =con.prepareStatement(query)){
            
            pst.setString(1, rollNo);
            int success=pst.executeUpdate();
            if(success==1){
                System.out.println("Student deleted successfully!");
            }
            else{
                System.out.println("Error!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public static Student getStudentById(String id){
        String query="SELECT * FROM STUDENTS WHERE student_id=?";
        try(Connection con=DBconnection.getConnection();
            PreparedStatement pst =con.prepareStatement(query)) {
            
            pst.setString(1, id);
            ResultSet rs=pst.executeQuery();
            if (rs.next()) {

                Student s = new Student(
                    rs.getString("rollno"),
                    rs.getString("name"),
                    rs.getString("phoneno"),
                    rs.getInt("year"),
                    rs.getString("email"),
                    rs.getString("dept")
                );
            return s;
        }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public static void updateStudent(String id){
        String query="UPDATE students SET name=?, phoneno=?, email=?, dept=?, year=? WHERE student_id=?";
        try(Connection con=DBconnection.getConnection();
            PreparedStatement pst =con.prepareStatement(query)){

            Student student=getStudentById(id);
            
            pst.setString(1, student.getName());
            pst.setString(2, student.getPhoneNo());
            pst.setString(3, student.getEmail());
            pst.setString(4, student.getDepartment());
            pst.setInt(5, student.getYear());

            int exe=pst.executeUpdate();
            if(exe!=0){
                System.out.println("Stuent updated successfully");
            }else{
                System.out.println("some error occured at updating");
            }
            
        } catch (SQLException e) {
            System.out.println("error in connecting to DB!");
        } catch (NullPointerException ne){
            System.out.println("No student Found with id try again!");
        }
    }


}