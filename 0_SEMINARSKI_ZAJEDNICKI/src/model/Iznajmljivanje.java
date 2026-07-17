/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 *
 * @author lukak
 */
public class Iznajmljivanje implements ApstraktnaDomenskaKlasa{
    
    private int idIznajmljivanje;
    private Date datumIznajmljivanja;
    private double ukupanIznos;
    private Zaposleni zaposleni;
    private PoslovniPartner poslovniPartner;
    private List<StavkaIznajmljivanja> stavkeIznajmljivanja;

    public Iznajmljivanje() {
    }

    public Iznajmljivanje(int idIznajmljivanje, Date datumIznajmljivanja, double ukupanIznos, Zaposleni zaposleni, PoslovniPartner poslovniPartner, List<StavkaIznajmljivanja> stavkeIznajmljivanja) {
        this.idIznajmljivanje = idIznajmljivanje;
        this.datumIznajmljivanja = datumIznajmljivanja;
        this.ukupanIznos = ukupanIznos;
        this.zaposleni = zaposleni;
        this.poslovniPartner = poslovniPartner;
        this.stavkeIznajmljivanja = stavkeIznajmljivanja;
    }

    

    
    
    public int getIdIznajmljivanje() {
        return idIznajmljivanje;
    }

    public void setIdIznajmljivanje(int idIznajmljivanje) {
        this.idIznajmljivanje = idIznajmljivanje;
    }

    public Date getDatumIznajmljivanja() {
        return datumIznajmljivanja;
    }

    public void setDatumIznajmljivanja(Date datumIznajmljivanja) {
        this.datumIznajmljivanja = datumIznajmljivanja;
    }


    public double getUkupanIznos() {
        return ukupanIznos;
    }

    public void setUkupanIznos(double ukupanIznos) {
        this.ukupanIznos = ukupanIznos;
    }

    public Zaposleni getZaposleni() {
        return zaposleni;
    }

    public void setZaposleni(Zaposleni zaposleni) {
        this.zaposleni = zaposleni;
    }

    public PoslovniPartner getPoslovniPartner() {
        return poslovniPartner;
    }

    public void setPoslovniPartner(PoslovniPartner poslovniPartner) {
        this.poslovniPartner = poslovniPartner;
    }

    @Override
    public String toString() {
        return ""+ zaposleni + poslovniPartner;
    }

    @Override
    public int hashCode() {
        int hash = 7;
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
        final Iznajmljivanje other = (Iznajmljivanje) obj;
        return this.idIznajmljivanje == other.idIznajmljivanje;
    }

    public List<StavkaIznajmljivanja> getStavkeIznajmljivanja() {
        return stavkeIznajmljivanja;
    }

    public void setStavkeIznajmljivanja(List<StavkaIznajmljivanja> stavkeIznajmljivanja) {
        this.stavkeIznajmljivanja = stavkeIznajmljivanja;
    }

    @Override
    public String vratiNazivTabele() {
        return "Iznajmljivanje";
    }

    @Override
    public List<ApstraktnaDomenskaKlasa> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktnaDomenskaKlasa> iznajmljivanja = new ArrayList<>();
        
        while(rs.next()){
            
            int idIzn = rs.getInt("iznajmljivanje.idIznajmljivanje");
            Date datum = rs.getDate("iznajmljivanje.datumIznajmljivanja");
            List<StavkaIznajmljivanja> stavke = new ArrayList<>();
            int ukupanIznos = rs.getInt("iznajmljivanje.ukupanIznos");
            
            
            int idZaposleni = rs.getInt("zaposleni.idZaposleni");
            String imeZap = rs.getString("zaposleni.ime");
            String prezimeZap = rs.getString("zaposleni.prezime");
            String korisnickoIme = rs.getString("zaposleni.korisnickoIme");
            String sifra = rs.getString("zaposleni.sifra");
            Zaposleni z = new Zaposleni(idZaposleni, imeZap, prezimeZap, korisnickoIme, sifra);
            
            int id = rs.getInt("poslovnipartner.idPoslovniPartner");
            String imePos = rs.getString("poslovnipartner.ime");
            String prezimePos = rs.getString("poslovnipartner.prezime");
            String brojTelefona = rs.getString("poslovnipartner.brojTelefona");
            PoslovniPartner poslovniPartner = new PoslovniPartner(id, imePos, prezimePos, brojTelefona);
            
            
            
            Iznajmljivanje iznajmljivanje = new Iznajmljivanje(idIzn, datum, ukupanIznos, z, poslovniPartner, stavke);
            iznajmljivanja.add(iznajmljivanje);
        }
        
        return iznajmljivanja;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "datumIznajmljivanja,ukupanIznos,zaposleni,poslovniPartner";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        java.sql.Date sqldatumIznajmljivanja = new java.sql.Date(datumIznajmljivanja.getTime());
        return "'" + sqldatumIznajmljivanja + "'," + ukupanIznos + "," + zaposleni.getIdZaposleni() + "," + poslovniPartner.getIdPoslovniPartner();
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "iznajmljivanje.idIznajmljivanje = " + idIznajmljivanje;
    }

    @Override
    public ApstraktnaDomenskaKlasa vratiObjekatIzRS(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        java.sql.Date sqldatumIznajmljivanja = new java.sql.Date(datumIznajmljivanja.getTime());
        return "datumIznajmljivanja ='" + sqldatumIznajmljivanja + "',ukupanIznos =" + ukupanIznos + ",zaposleni =" + zaposleni.getIdZaposleni() + ",poslovniPartner =" + poslovniPartner.getIdPoslovniPartner();
    }
    
    
    
}
