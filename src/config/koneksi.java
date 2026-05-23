/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author user
 */
public class koneksi {
    private static Connection connection;
    
   public static Connection getConnection(){
    if (connection == null) {
        try {
            String url = "jdbc:mysql://localhost:3306/db_inventory";
            String user = "root";
            String pass = "";

            connection = DriverManager.getConnection(url, user, pass);
            System.out.println("Koneksi berhasil!");

        } catch (SQLException ex) {
            System.out.println("Koneksi gagal: " + ex.getMessage());
        }
    }
    return connection;
}
}
