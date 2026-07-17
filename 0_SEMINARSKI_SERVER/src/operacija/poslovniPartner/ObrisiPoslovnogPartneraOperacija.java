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
public class ObrisiPoslovnogPartneraOperacija extends ApstraktnaGenerickaOperacija {

    @Override
    protected void preduslovi(Object objekat) throws Exception {
        
        if(objekat == null || !(objekat instanceof PoslovniPartner)){
            throw new Exception("SISTEM NE MOZE DA OBRISE POSLOVNOG PARTNERA");
        }
    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljic) throws Exception {
        broker.delete((PoslovniPartner)objekat);
        
    }
    
}
