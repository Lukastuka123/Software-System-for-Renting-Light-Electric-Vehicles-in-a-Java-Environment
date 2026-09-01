package Util;


import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author lukak
 */
public class UtilProp {
    private Properties prop;

    public UtilProp() {
        try {
            prop = new Properties();
            prop.load(new FileInputStream("porp.properties"));
        } catch (FileNotFoundException ex) {
            Logger.getLogger(UtilProp.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(UtilProp.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    
    public String getAdresa(){
        return prop.getProperty("adresa");
    }
    public String getPort(){
        return prop.getProperty("port");
    }
}
