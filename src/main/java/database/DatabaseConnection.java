/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

// Database Connextion       كلاص مسؤولة عن الإتصال بقاعدة البيانات 
package database;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author Bilal
 */
public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/cfa";
    private static final String USER = "root" ;
    private static final String PASSWORD = "";
    
    public static Connection getConnection (){
        try {
            Connection con = DriverManager.getConnection(URL,USER,PASSWORD);
            System.out.println("Connection reussie");
            return con;
        } catch (SQLException e){
            System.out.println("Erreur de connexion!");
            e.printStackTrace();
            return null;
        }
    }
    
}
