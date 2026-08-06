package service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    
    private static final String url = "jdbc:mysql://localhost:3306/cms";
    private static final String user = "root";
    private static final String password = "3113";
    
    public static Connection con = null;
    
    public static Connection getConnection(){
        
        try{
            con = DriverManager.getConnection(url, user, password);
            //System.out.println("Connected!");
            return con;
        }
        catch(SQLException s){
            System.out.println(""+s.getMessage());
        }
        return null;
        
    }   
//    public static void main(String ar[]){
//        getConnection();
//    }
}
