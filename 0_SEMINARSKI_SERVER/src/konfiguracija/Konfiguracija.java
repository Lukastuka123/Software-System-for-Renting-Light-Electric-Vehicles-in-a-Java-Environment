    /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package konfiguracija;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

/**
 *
 * @author lukak
 */
public class Konfiguracija {
    
    private static Konfiguracija instance;
    private Properties konfiguracija;
    
    public static Konfiguracija getInstance(){
        if(instance == null)
            instance = new Konfiguracija();
        return instance;
    }
    
    private Konfiguracija(){
        try {
            konfiguracija = new Properties();
            konfiguracija.load(new FileInputStream("C:\\Users\\lukak\\Documents\\NetBeansProjects\\0_SEMINARSKI\\0_SEMINARSKI_SERVER\\config\\config.properties"));
        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
        } catch (IOException ex) {
            ex.printStackTrace();

        }
    }
    
    public String getProperty(String key){
        return konfiguracija.getProperty(key,"n/a");
    }
    
    public void setProperty(String key, String value){
        konfiguracija.setProperty(key, value);
    }
    
    public void sacuvajIzmene(){
        
        try {
            konfiguracija.store(new FileOutputStream("C:\\Users\\lukak\\Documents\\NetBeansProjects\\0_SEMINARSKI_SERVER\\config\\config.properties"), null);
        } catch (FileNotFoundException ex) {
            ex.printStackTrace();
            System.out.println("");
        } catch (IOException ex) {
            ex.printStackTrace();
        }
        
    }
}
