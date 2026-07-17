/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.zaposleni;

import java.util.ArrayList;
import java.util.List;
import model.Zaposleni;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author lukak
 */
public class UcitajZaposleneOperacija extends ApstraktnaGenerickaOperacija {

    private List<Zaposleni> zaposleni = new ArrayList<>();
    @Override
    protected void preduslovi(Object objekat) throws Exception {
    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljic) throws Exception {
        zaposleni = broker.getAll(new Zaposleni(), null);
    }

    public List<Zaposleni> getZaposleni() {
        return zaposleni;
    }
    
}
