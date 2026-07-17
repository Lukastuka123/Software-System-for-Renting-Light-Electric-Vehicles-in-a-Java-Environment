/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.zaposleni;

import java.util.List;
import model.Zaposleni;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author lukak
 */
public class LoginOperacija extends ApstraktnaGenerickaOperacija {

    private Zaposleni zaposleni;
    @Override
    protected void preduslovi(Object objekat) {
    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljuc) throws Exception {
        List<Zaposleni> sviZaposleni = broker.getAll((Zaposleni)objekat, null);
        
        for (Zaposleni zaposleni : sviZaposleni) {
            if(zaposleni.equals((Zaposleni)objekat)){
                this.zaposleni = zaposleni;
                return;
            }
            
        }
        zaposleni = null;
    }

    public Zaposleni getZaposleni() {
        return zaposleni;
    }
    
    
    
}
