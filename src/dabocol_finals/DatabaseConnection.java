/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dabocol_finals;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author jyrus
 */
public class DatabaseConnection {
    
    private static final String DB_NAME = "java_login_register";
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/"+DB_NAME;
    private static final String JDBC_USER = "root";
    private static final String JDBC_PASSWORD = "";
    
    private Connection connection;
    
    public DatabaseConnection(){
        
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASSWORD);
            
            if (connection != null)
            {
                System.out.println("connected");
            }
            
        }catch (ClassNotFoundException ex){
            
            System.out.println("JDBC Driver Not Found");
            
        }catch (SQLException ex){
            
            System.err.println("Failed to Connect - " + ex.getMessage());
            
        }
        
    }
    
    public Connection getConnection()
    {
        return connection;
    }
    
}
