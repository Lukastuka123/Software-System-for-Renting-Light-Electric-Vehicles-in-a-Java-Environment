/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repository.db;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import konfiguracija.Konfiguracija;

/**
 *
 * @author lukak
 */
public class DbConnectionFactory {
    
    private Connection connection;
    private Konfiguracija konfiguracija = Konfiguracija.getInstance();
    
    private static DbConnectionFactory instance;
    public static DbConnectionFactory getInstance(){
        if(instance == null)
            instance = new DbConnectionFactory();
        return instance;
    }

    private DbConnectionFactory() {
         String url = konfiguracija.getProperty("url");
         String username = konfiguracija.getProperty("username");
         String password = konfiguracija.getProperty("password");
         
        try {
            connection = DriverManager.getConnection(url, username, password);
            connection.setAutoCommit(false);
        } catch (SQLException ex) {
            Logger.getLogger(DbConnectionFactory.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public Connection getConnection() {
        
        return connection;
    }
    
    
    
    
}
