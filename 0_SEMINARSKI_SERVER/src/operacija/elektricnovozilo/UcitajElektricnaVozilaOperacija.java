/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.elektricnovozilo;

import java.util.ArrayList;
import java.util.List;
import model.ElektricnoVozilo;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author lukak
 */
public class UcitajElektricnaVozilaOperacija extends ApstraktnaGenerickaOperacija{

    private List<ElektricnoVozilo> vozila = new ArrayList<>();
    @Override
    protected void preduslovi(Object objekat) throws Exception {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljic) throws Exception {
        vozila = broker.getAll((ElektricnoVozilo)objekat, null);
    }

    public List<ElektricnoVozilo> getVozila() {
        return vozila;
    }
    
}
