/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.iznajmljivanje;

import java.util.Date;
import java.util.List;
import model.Iznajmljivanje;
import model.StavkaIznajmljivanja;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author lukak
 */
public class IzmeniIznajmljivanjeOperacija extends ApstraktnaGenerickaOperacija {

    @Override
    protected void preduslovi(Object objekat) throws Exception {
        
    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljic) throws Exception {
        Iznajmljivanje iznajmljivanje = (Iznajmljivanje)objekat;
        
        
        for (StavkaIznajmljivanja stavkaIznajmljivanja : iznajmljivanje.getStavkeIznajmljivanja()) {
            System.out.println(stavkaIznajmljivanja.getIznajmljivanje());
        }
        broker.edit(iznajmljivanje);
        
        List<StavkaIznajmljivanja> stavkeNove = iznajmljivanje.getStavkeIznajmljivanja();
        controller.Controller.getInstance().pobrisiSveStavke(iznajmljivanje.getIdIznajmljivanje());
        
        controller.Controller.getInstance().dodajStavkeIznajmljivanja(stavkeNove);
        
        
        
    }
    
}
