/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.elektricnovozilo;

import model.ElektricnoVozilo;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author lukak
 */
public class ObrisiElektricnoVoziloOperacija extends ApstraktnaGenerickaOperacija {

    @Override
    protected void preduslovi(Object objekat) throws Exception {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljic) throws Exception {
        broker.delete((ElektricnoVozilo)objekat);
    }
    
}
