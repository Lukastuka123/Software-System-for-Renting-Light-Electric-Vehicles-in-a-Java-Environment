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
public class StavkaIznajmljivanja implements ApstraktnaDomenskaKlasa{
    
    private Iznajmljivanje iznajmljivanje;
    private int rb;
    private Date datumOd;
    private Date datumDo;
    private double cena;
    private ElektricnoVozilo vozilo;

    public StavkaIznajmljivanja() {
    }

    public StavkaIznajmljivanja(Iznajmljivanje iznajmljivanje, int rb, Date datumOd, Date datumDo, double cena, ElektricnoVozilo vozilo) {
        this.iznajmljivanje = iznajmljivanje;
        this.rb = rb;
        this.datumOd = datumOd;
        this.datumDo = datumDo;
        this.cena = cena;
        this.vozilo = vozilo;
    }

    public StavkaIznajmljivanja(int rb, Date datumOd, Date datumDo, double cena, ElektricnoVozilo vozilo) {
        
        this.rb = rb;
        this.datumOd = datumOd;
        this.datumDo = datumDo;
        this.cena = cena;
        this.vozilo = vozilo;
    }

    public Iznajmljivanje getIznajmljivanje() {
        return iznajmljivanje;
    }

    public void setIznajmljivanje(Iznajmljivanje iznajmljivanje) {
        this.iznajmljivanje = iznajmljivanje;
    }

    public int getRb() {
        return rb;
    }

    public void setRb(int rb) {
        this.rb = rb;
    }

    public Date getDatumOd() {
        return datumOd;
    }

    public void setDatumOd(Date datumOd) {
        this.datumOd = datumOd;
    }

    public Date getDatumDo() {
        return datumDo;
    }

    public void setDatumDo(Date datumDo) {
        this.datumDo = datumDo;
    }

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }

   

    public ElektricnoVozilo getVozilo() {
        return vozilo;
    }

    public void setVozilo(ElektricnoVozilo vozilo) {
        this.vozilo = vozilo;
    }

    @Override
    public String toString() {
        return iznajmljivanje + ""+ rb +  vozilo ;
        
    }

    @Override
    public String vratiNazivTabele() {
        return "StavkaIznajmljivanja";
    }

    @Override
    public List<ApstraktnaDomenskaKlasa> vratiListu(ResultSet rs) throws Exception {
        List<ApstraktnaDomenskaKlasa> stavkeRacuna = new ArrayList<>();
        
        while(rs.next()){
            
            int rb = rs.getInt("stavkaiznajmljivanja.rb");
            Date datumOd = rs.getDate("stavkaiznajmljivanja.datumOd");
            Date datumDo = rs.getDate("stavkaiznajmljivanja.datumDo");
            int cenaStavke = rs.getInt("stavkaiznajmljivanja.cena");
            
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
            
            StavkaIznajmljivanja stavka = new StavkaIznajmljivanja(rb, datumOd, datumDo, cena, vozilo);
            stavkeRacuna.add(stavka);
        }
        
        
        return stavkeRacuna;
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "iznajmljivanje,datumOd,datumDo,cena,vozilo";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        java.sql.Date sqlDatumOd = new java.sql.Date(datumOd.getTime());
        java.sql.Date sqlDatumDo = new java.sql.Date(datumDo.getTime());
        
        return iznajmljivanje.getIdIznajmljivanje() + ",'" + sqlDatumOd + "','" + sqlDatumDo + "'," + cena + "," + vozilo.getIdVozila();
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "stavkaiznajmljivanja.iznajmljivanje =" + iznajmljivanje.getIdIznajmljivanje() + " and stavkaiznajmljivanja.rb =" + rb;
    }

    @Override
    public ApstraktnaDomenskaKlasa vratiObjekatIzRS(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        java.sql.Date sqlDatumOd = new java.sql.Date(datumOd.getTime());
        java.sql.Date sqlDatumDo = new java.sql.Date(datumDo.getTime());
        return "'iznajmljivanje =" + iznajmljivanje.getIdIznajmljivanje() + ",rb =" + rb + ",datumOd ='" + sqlDatumOd + "',datumDo ='" + sqlDatumDo + "',cena =" + cena  + ",vozio =" + vozilo.getIdVozila();
    }
    
    

    
    
    
}
