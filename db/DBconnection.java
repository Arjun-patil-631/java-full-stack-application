package db;
import java.io.*;
import java.sql.*;
import java.util.Properties;

public class DBconnection{

    public static Connection getConnection(){

        Properties props=new Properties();
        Connection con=null;
        try {
            FileInputStream fis = new FileInputStream("db/mysqlDB.properties");
            if(fis==null){
                throw new FileNotFoundException("File not Found");
            }
            props.load(fis);
            String url=props.getProperty("url");
            String user=props.getProperty("user");
            String password=props.getProperty("password");

            con= DriverManager.getConnection(url,user,password);

            //for testing the connectivity
            System.out.println("Connection established successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}