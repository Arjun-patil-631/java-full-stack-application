import java.io.*;
import java.sql.*;
import java.util.Properties;

public class DBconnection{
    public static void main(String[] args) {
        Properties props=new Properties();
        try {
            InputStream is= DBconnection.class.getResourceAsStream("mysqlDB.properties");
            if(is==null){
                throw new FileNotFoundException("File not Found");
            }
            props.load(is);
            String url=props.getProperty("url");
            String user=props.getProperty("user");
            String password=props.getProperty("password");

            Connection con= DriverManager.getConnection(url,user,password);

            //for testing the connectivity
            System.err.println("Connection established successfully");

            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}