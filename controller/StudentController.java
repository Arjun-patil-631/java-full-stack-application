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

}