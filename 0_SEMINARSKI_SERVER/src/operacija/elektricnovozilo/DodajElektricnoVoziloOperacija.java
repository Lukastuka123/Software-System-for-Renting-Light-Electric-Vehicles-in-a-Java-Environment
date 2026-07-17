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
public class DodajElektricnoVoziloOperacija extends ApstraktnaGenerickaOperacija {

    @Override
    protected void preduslovi(Object objekat) throws Exception {
        ElektricnoVozilo vozilo = (ElektricnoVozilo)objekat;
        
        if(vozilo.getNaziv() == null || vozilo.getNaziv().isEmpty())
            throw new Exception("GRESKA PRI UNOSU NAZIVA");
        
        
    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljic) throws Exception {
        broker.add((ElektricnoVozilo)objekat);
    }
    
}
