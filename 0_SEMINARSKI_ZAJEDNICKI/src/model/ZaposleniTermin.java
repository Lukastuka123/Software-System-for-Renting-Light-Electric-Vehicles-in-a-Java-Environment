/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.io.Serializable;
import java.sql.ResultSet;
import java.util.Date;
import java.util.List;
import java.util.Objects;

/**
 *
 * @author lukak
 */
public class ZaposleniTermin implements ApstraktnaDomenskaKlasa{
    
    private Zaposleni zaposleni;
    private TerminDezurstva terminDezurstva;
    private Date datumDezurstva;

    public ZaposleniTermin() {
    }

    public ZaposleniTermin(Zaposleni zaposleni, TerminDezurstva terminDezurstva, Date datumDezurstva) {
        this.zaposleni = zaposleni;
        this.terminDezurstva = terminDezurstva;
        this.datumDezurstva = datumDezurstva;
    }

    public Zaposleni getZaposleni() {
        return zaposleni;
    }

    public void setZaposleni(Zaposleni zaposleni) {
        this.zaposleni = zaposleni;
    }

    public TerminDezurstva getTerminDezurstva() {
        return terminDezurstva;
    }

    public void setTerminDezurstva(TerminDezurstva terminDezurstva) {
        this.terminDezurstva = terminDezurstva;
    }

    public Date getDatumDezurstva() {
        return datumDezurstva;
    }

    public void setDatumDezurstva(Date datumDezurstva) {
        this.datumDezurstva = datumDezurstva;
    }

    @Override
    public String toString() {
        return "ZaposleniTermin{" + "zaposleni=" + zaposleni + ", terminDezurstva=" + terminDezurstva + ", datumDezurstva=" + datumDezurstva + '}';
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
        final ZaposleniTermin other = (ZaposleniTermin) obj;
        if (!Objects.equals(this.zaposleni, other.zaposleni)) {
            return false;
        }
        if (!Objects.equals(this.terminDezurstva, other.terminDezurstva)) {
            return false;
        }
        return Objects.equals(this.datumDezurstva, other.datumDezurstva);
    }

    @Override
    public String vratiNazivTabele() {
        return "ZaposleniTermin";
    }

    @Override
    public List<ApstraktnaDomenskaKlasa> vratiListu(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiKoloneZaUbacivanje() {
        return "zaposleni,terminDezurstva,datumDezurstva";
    }

    @Override
    public String vratiVrednostiZaUbacivanje() {
        return zaposleni.getIdZaposleni() + "," + terminDezurstva.getIdTerminDezurstva() + ",'" + datumDezurstva + "'";
    }

    @Override
    public String vratiPrimarniKljuc() {
        return "ZaposleniTermin.zaposleni =" + zaposleni.getIdZaposleni() + " and ZaposleniTermin.terminDezurstva =" + terminDezurstva.getIdTerminDezurstva() + " and ZaposleniTermin.datumDezurstva =" + datumDezurstva;
    }

    @Override
    public ApstraktnaDomenskaKlasa vratiObjekatIzRS(ResultSet rs) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public String vratiVrednostiZaIzmenu() {
        return "zaposleni =" + zaposleni.getIdZaposleni() + ",terminDezurstva =" + terminDezurstva.getIdTerminDezurstva() + ",datumDezurstva ='" + datumDezurstva + "'";
    }
    
    
    
}
