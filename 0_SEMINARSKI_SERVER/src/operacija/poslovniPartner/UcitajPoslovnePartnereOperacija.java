/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.poslovniPartner;

import java.util.ArrayList;
import java.util.List;
import model.PoslovniPartner;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author lukak
 */
public class UcitajPoslovnePartnereOperacija extends ApstraktnaGenerickaOperacija {

    List<PoslovniPartner> poslovniPartneri = new ArrayList<>();
    @Override
    protected void preduslovi(Object objekat) throws Exception {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljic) throws Exception {
        poslovniPartneri = broker.getAll(new PoslovniPartner(), " JOIN mesto on (poslovnipartner.mesto = mesto.idMesto)");
        
        
    }

    public List<PoslovniPartner> getPoslovniPartneri() {
        return poslovniPartneri;
    }
    
    
}
