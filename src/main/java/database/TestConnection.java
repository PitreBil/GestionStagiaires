/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package database;
import database.DatabaseConnection;
import java.sql.Connection;
/**
 *
 * @author Bilal
 */
public class TestConnection {
    public static void main(String[]args){
        Connection con = DatabaseConnection.getConnection();
        if (con!= null){
            System.out.println("Database connected!");
        }else{
            System.out.println("Connectin failed!");

        }
        
    }
    
}
