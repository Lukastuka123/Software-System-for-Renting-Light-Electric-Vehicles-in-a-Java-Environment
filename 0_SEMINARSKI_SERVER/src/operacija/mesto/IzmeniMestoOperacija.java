/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.mesto;

import model.Mesto;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author lukak
 */
public class IzmeniMestoOperacija extends ApstraktnaGenerickaOperacija {

    @Override
    protected void preduslovi(Object objekat) throws Exception {
        
        Mesto mesto = (Mesto)objekat;
        
        if(mesto.getNaziv() == null || mesto.getNaziv().isEmpty())
            throw new Exception("GRESKA, UNOS ZA NAZIV NEISPRAVAN");
        if(mesto.getPostanskiBroj() == null || mesto.getPostanskiBroj().isEmpty())
            throw new Exception("GRESKA, UNOS ZA POSTANSKI BROJ NEISPRAVAN");
        
        try{
            long a = Long.parseLong(mesto.getPostanskiBroj());
        }catch(NumberFormatException ex){
            throw new Exception("GRESKA, UNOS ZA POSTANSKI BROJ NEISPRAVAN");
        }   
    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljic) throws Exception {
        broker.edit((Mesto)objekat);
    }
    
}
