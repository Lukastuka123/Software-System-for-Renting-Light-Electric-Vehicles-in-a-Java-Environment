/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.iznajmljivanje;

import java.util.ArrayList;
import java.util.List;
import model.Iznajmljivanje;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author lukak
 */
public class UcitajIznajmljivanjaOperacija extends ApstraktnaGenerickaOperacija{

    private List<Iznajmljivanje> iznajmljivanja = new ArrayList<>();
    @Override
    protected void preduslovi(Object objekat) throws Exception {
       // throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljic) throws Exception {
        
        iznajmljivanja = broker.getAll(new Iznajmljivanje(), " join poslovnipartner on(iznajmljivanje.poslovnipartner = poslovni"
                + "partner.idPoslovniPartner) join zaposleni on(iznajmljivanje.zaposleni = zaposleni.idZaposleni) ");
    }

    public List<Iznajmljivanje> getIznajmljivanja() {
        return iznajmljivanja;
    }
    
    
}
