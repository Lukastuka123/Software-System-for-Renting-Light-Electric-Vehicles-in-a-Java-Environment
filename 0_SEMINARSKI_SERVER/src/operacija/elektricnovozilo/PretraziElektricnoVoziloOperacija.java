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
public class PretraziElektricnoVoziloOperacija extends ApstraktnaGenerickaOperacija {

    private List<ElektricnoVozilo> vozila = new ArrayList<>();
   
    @Override
    protected void preduslovi(Object objekat) throws Exception {
    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljic) throws Exception {
        vozila = broker.getAll(objekat, kljic);
        
    }

    public List<ElektricnoVozilo> getVozila() {
        return vozila;
    }
    
    
    
}
