/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author lukak
 */
public class PoslovniPartner implements ApstraktnaDomenskaKlasa{
    
    private int idPoslovniPartner;
    private String ime;
    private String prezime;
    private String brojTelefona;
    private Mesto mesto;

    public PoslovniPartner() {
    }

    public PoslovniPartner(int idPoslovniPartner, String ime, String prezime, String brojTelefona, Mesto mesto) {
        this.idPoslovniPartner = idPoslovniPartner;
        this.ime = ime;
        this.prezime = prezime;
        this.brojTelefona = brojTelefona;
        this.mesto = mesto;
    }
    
    public PoslovniPartner(int idPoslovniPartner, String ime, String prezime, String brojTelefona) {
        this.idPoslovniPartner = idPoslovniPartner;
        this.ime = ime;
        this.prezime = prezime;
        this.brojTelefona = brojTelefona;
        this.mesto = mesto;
    }

    public int getIdPoslovniPartner() {
        return idPoslovniPartner;
    }

    public void setIdPoslovniPartner(int idPoslovniPartner) {
        this.idPoslovniPartner = idPoslovniPartner;
    }

    public String getIme() {
        return ime;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public String getBrojTelefona() {
        return brojTelefona;
    }

    public void setBrojTelefona(String brojTelefona) {
        this.brojTelefona = brojTelefona;
    }

    public Mesto getMesto() {
        return mesto;
    }

    public void setMesto(Mesto mesto) {
        this.mesto = mesto;
    }

    @Override
    public String toString() {
        return ime + " " + prezime;
    }

    @Override
    public int hashCode() {
        int hash = 3;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final PoslovniPartner other = (PoslovniPartner) obj;
        return this.idPoslovniPartner == other.idPoslovniPartner;
    }

    @Override
    public String vratiNazivTabele() {
        return "PoslovniPartner";
    }

    @Override
    public List<ApstraktnaDomenskaKlasa> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktnaDomenskaKlasa> poslovniPartneri = new ArrayList<>();
        
        while(rs.next()){
            int id = rs.getInt("poslovnipartner.idPoslovniPartner");
            String ime = rs.getString("poslovnipartner.ime");
            String prezime = rs.getString("poslovnipartner.prezime");
            String brojTelefona = rs.getString("poslovnipartner.brojTelefona");
            
            int idMesto = rs.getInt("mesto.idMesto");
            String naziv = rs.getString("mesto.naziv");
            String postanskiBroj = rs.getString("mesto.postanskiBroj");
            
            Mesto mesto = new Mesto(idMesto, naziv, postanskiBroj);
            
            
            
            PoslovniPartner poslovniPartner = new PoslovniPartner(id, ime, prezime, brojTelefona, mesto);
            
            poslovniPartneri.add(poslovniPartner);
            
        }
        
        return poslovniPartneri;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "ime,prezime,brojTelefona,mesto";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return "'" + ime + "','" + prezime + "','" + brojTelefona + "'," + mesto.getIdMesto();
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "poslovnipartner.idPoslovniPartner = " + idPoslovniPartner;
    }

    @Override
    public ApstraktnaDomenskaKlasa vratiObjekatIzRS(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "ime ='" + ime + "',prezime ='" + prezime + "',brojTelefona ='" + brojTelefona + "',mesto =" + mesto.getIdMesto();
    }
    
    
    
}
