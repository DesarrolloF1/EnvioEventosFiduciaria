/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.f1.database;

import com.f1.Utils.Constants;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author jljg
 */
public class ConnectionSql {
    
     private static Connection conn;
    


    public static Connection getConnection() throws SQLException{
        try {
            Class.forName(Constants.DB_DRIVER);
            conn = DriverManager.getConnection(Constants.DB_URL,Constants.DB_USER, Constants.DB_PASSWORD);
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
        return conn;
    }
    
    public static Connection getConnectionRadian() throws SQLException{
        try {
            Class.forName(Constants.DB_DRIVER);
            conn = DriverManager.getConnection(Constants.DB_URL_Radian,Constants.DB_USER, Constants.DB_PASSWORD);
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
        }
        return conn;
    }
}
