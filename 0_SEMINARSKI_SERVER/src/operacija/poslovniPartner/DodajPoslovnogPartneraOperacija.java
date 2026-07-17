/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.poslovniPartner;

import model.PoslovniPartner;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author lukak
 */
public class DodajPoslovnogPartneraOperacija extends ApstraktnaGenerickaOperacija {

    @Override
    protected void preduslovi(Object objekat) throws Exception {
        PoslovniPartner poslovniPartner = (PoslovniPartner)objekat;
        System.out.println(poslovniPartner.getBrojTelefona());
        
        if(poslovniPartner.getIme() == null || poslovniPartner.getIme().isEmpty())
            throw new Exception("GRESKA, UNOS ZA IME NEISPRAVAN");
        if(poslovniPartner.getPrezime() == null || poslovniPartner.getPrezime().isEmpty())
            throw new Exception("GRESKA, UNOS ZA PREZIME NEISPRAVAN");
        if(poslovniPartner.getBrojTelefona() == null || poslovniPartner.getBrojTelefona().isEmpty() 
                || poslovniPartner.getBrojTelefona().length() < 9  || poslovniPartner.getBrojTelefona().length() > 11)
            throw new Exception("GRESKA, UNOS ZA BROJ TELEFONA NEISPRAVAN");
        
        
        try{
            System.out.println();
            long brojTelefona = Long.parseLong(poslovniPartner.getBrojTelefona());
        }catch(NumberFormatException e){
            throw new Exception("GRESKA, UNOS ZA BROJ TELEFONA NEISPRAVANn");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljic) throws Exception {
        broker.add((PoslovniPartner)objekat);
    }
    
}
