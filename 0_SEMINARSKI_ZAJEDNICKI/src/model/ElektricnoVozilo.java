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
public class ElektricnoVozilo implements ApstraktnaDomenskaKlasa{
    
    private int idVozila;
    private String naziv;
    private KategorijaVozila kategorija;
    private double cena;
    private double snagaUKW;
    private double kapacitetBaterije;
    private StatusVozila status;

    public ElektricnoVozilo() {
    }

    public ElektricnoVozilo(int idVozila, String naziv, KategorijaVozila kategorija, double cena, double snagaUKW, double kapacitetBaterije, StatusVozila status) {
        this.idVozila = idVozila;
        this.naziv = naziv;
        this.kategorija = kategorija;
        this.cena = cena;
        this.snagaUKW = snagaUKW;
        this.kapacitetBaterije = kapacitetBaterije;
        this.status = status;
    }

    public StatusVozila getStatus() {
        return status;
    }

    public void setStatus(StatusVozila status) {
        this.status = status;
    }

    
    public int getIdVozila() {
        return idVozila;
    }

    public void setIdVozila(int idVozila) {
        this.idVozila = idVozila;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public KategorijaVozila getKategorija() {
        return kategorija;
    }

    public void setKategorija(KategorijaVozila kategorija) {
        this.kategorija = kategorija;
    }

    

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }

    public double getSnagaUKW() {
        return snagaUKW;
    }

    public void setSnagaUKW(double snagaUKW) {
        this.snagaUKW = snagaUKW;
    }

    public double getKapacitetBaterije() {
        return kapacitetBaterije;
    }

    public void setKapacitetBaterije(double kapacitetBaterije) {
        this.kapacitetBaterije = kapacitetBaterije;
    }

    @Override
    public String toString() {
        return naziv;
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
        final ElektricnoVozilo other = (ElektricnoVozilo) obj;
        return this.idVozila == other.idVozila;
    }

    @Override
    public String vratiNazivTabele() {
        return "ElektricnoVozilo";
    }

    @Override
    public List<ApstraktnaDomenskaKlasa> vratiListu(ResultSet rs) throws Exception {
        
        List<ApstraktnaDomenskaKlasa> vozila = new ArrayList<>();
        
        while(rs.next()){
            
            int id = rs.getInt("elektricnovozilo.idVozila");
            String naziv = rs.getString("elektricnovozilo.naziv");
            
            String k = rs.getString("elektricnovozilo.kategorija");
            KategorijaVozila kategorija = KategorijaVozila.valueOf(k);
            
            int cena = rs.getInt("elektricnovozilo.cena");
            double snaga = rs.getDouble("elektricnovozilo.snagaUKW");
            int kapacitetBaterije = rs.getInt("elektricnovozilo.kapacitetBaterije");
            
            String s = rs.getString("elektricnovozilo.status");
            StatusVozila status = StatusVozila.valueOf(s);
            
            ElektricnoVozilo vozilo = new ElektricnoVozilo(id, naziv, kategorija, cena, snaga, kapacitetBaterije, status);
            vozila.add(vozilo);
            
        }
        return vozila;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "naziv,kategorija,cena,snagaUKW,kapacitetBaterije,status";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return "'" + naziv + "','" + kategorija.toString() + "'," + cena + "," + snagaUKW + "," + kapacitetBaterije + ",'"+status.toString()+"'";
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "elektricnovozilo.idVozila = " + idVozila;
    }

    @Override
    public ApstraktnaDomenskaKlasa vratiObjekatIzRS(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "naziv ='" + naziv + "',kategorija ='" + kategorija.toString() + "',cena =" + cena + ",snagaUKW =" + snagaUKW + ",kapacitetBaterije =" + kapacitetBaterije + ", status ='"+status.toString()+"'";
    }

    
    
    
}
