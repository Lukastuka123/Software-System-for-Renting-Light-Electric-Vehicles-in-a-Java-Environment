/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.mesto;

import java.util.ArrayList;
import java.util.List;
import model.ApstraktnaDomenskaKlasa;
import model.Mesto;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author lukak
 */
public class UcitajMestaOperacija extends ApstraktnaGenerickaOperacija {
    
    private List<Mesto> mesta = new ArrayList<>();
    
    @Override
    protected void preduslovi(Object objekat) throws Exception {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljic) throws Exception {
        
        mesta = broker.getAll(new Mesto(), null);
    }

    public List<Mesto> getMesta() {
        return mesta;
    }
    
    
    
}
