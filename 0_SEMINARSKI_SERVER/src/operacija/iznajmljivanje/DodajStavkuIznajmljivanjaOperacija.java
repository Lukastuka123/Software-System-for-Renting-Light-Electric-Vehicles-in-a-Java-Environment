/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.iznajmljivanje;

import model.StavkaIznajmljivanja;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author lukak
 */
public class DodajStavkuIznajmljivanjaOperacija extends ApstraktnaGenerickaOperacija {

    private int rb = 0;
    @Override
    protected void preduslovi(Object objekat) throws Exception {
    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljic) throws Exception {
         rb = broker.add((StavkaIznajmljivanja)objekat);
    }
    
    public int getRb(){
        return rb;
    }
}
