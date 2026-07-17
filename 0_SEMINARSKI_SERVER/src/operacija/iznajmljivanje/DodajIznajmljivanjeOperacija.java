/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.iznajmljivanje;

import controller.Controller;
import java.util.List;
import model.Iznajmljivanje;
import model.StavkaIznajmljivanja;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author lukak
 */
public class DodajIznajmljivanjeOperacija extends ApstraktnaGenerickaOperacija {

    private Iznajmljivanje iznajmljivanje;
    @Override
    protected void preduslovi(Object objekat) throws Exception {
    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljic) throws Exception {
        iznajmljivanje = (Iznajmljivanje)objekat;
        broker.add(iznajmljivanje);
        
        int id = Controller.getInstance().vratiSledeciIdIznajmljivanja();
        iznajmljivanje.setIdIznajmljivanje(id);
        List<StavkaIznajmljivanja> listaStavki = iznajmljivanje.getStavkeIznajmljivanja();
        for (StavkaIznajmljivanja stavka : listaStavki) {
            stavka.setIznajmljivanje(iznajmljivanje);
        }
        
        Controller.getInstance().dodajStavkeIznajmljivanja(listaStavki);
    }
    
}
