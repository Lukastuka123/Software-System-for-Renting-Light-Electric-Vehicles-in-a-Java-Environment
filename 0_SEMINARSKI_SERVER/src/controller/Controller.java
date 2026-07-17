/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.util.List;
import model.ElektricnoVozilo;
import model.Iznajmljivanje;
import model.Mesto;
import model.PoslovniPartner;
import model.StavkaIznajmljivanja;
import model.Zaposleni;
import operacija.poslovniPartner.DodajPoslovnogPartneraOperacija;
import operacija.zaposleni.LoginOperacija;
import operacija.mesto.UcitajMestaOperacija;
import operacija.elektricnovozilo.DodajElektricnoVoziloOperacija;
import operacija.elektricnovozilo.IzmeniElektricnoVoziloOperacija;
import operacija.elektricnovozilo.ObrisiElektricnoVoziloOperacija;
import operacija.elektricnovozilo.PretraziElektricnoVoziloOperacija;
import operacija.elektricnovozilo.UcitajElektricnaVozilaOperacija;
import operacija.iznajmljivanje.DodajIznajmljivanjeOperacija;
import operacija.iznajmljivanje.DodajStavkuIznajmljivanjaOperacija;
import operacija.iznajmljivanje.UcitajIznajmljivanjaOperacija;
import operacija.iznajmljivanje.UcitajStavkeIznajmljivanjaOperacija;
import operacija.mesto.DodajMestoOperacija;
import operacija.mesto.IzmeniMestoOperacija;
import operacija.mesto.ObrisiMestoOperacija;
import operacija.poslovniPartner.IzmeniPoslovnogPartneraOperacija;
import operacija.poslovniPartner.ObrisiPoslovnogPartneraOperacija;
import operacija.poslovniPartner.UcitajPoslovnePartnereOperacija;
import repository.db.DbConnectionFactory;
import java.sql.*;
import java.util.ArrayList;
import operacija.zaposleni.UcitajZaposleneOperacija;
import operacija.iznajmljivanje.IzmeniIznajmljivanjeOperacija;
import operacija.iznajmljivanje.PretraziIznajmljivanjaOperacija;

/**
 *
 * @author lukak
 */
public class Controller {
    
    private static Controller instance;
    public static Controller getInstance(){
        if(instance == null)
            instance = new Controller();
        return instance;
    }
    private Controller(){
        
    }

    public Zaposleni login(Zaposleni zaposleni) throws Exception {
        
        LoginOperacija login = new LoginOperacija();
        login.izvrsi(zaposleni, null);
        
        return login.getZaposleni();
    }

    public List<PoslovniPartner> ucitajPoslovnePartnere() throws Exception {
        
        UcitajPoslovnePartnereOperacija operacija = new UcitajPoslovnePartnereOperacija();
        operacija.izvrsi(null, null);
        
        return operacija.getPoslovniPartneri();
    }

    public void obrisiPoslovnogPartnera(PoslovniPartner poslovniPartner) throws Exception {
        
        try{
            ObrisiPoslovnogPartneraOperacija operacija = new ObrisiPoslovnogPartneraOperacija();
            operacija.izvrsi(poslovniPartner,null);
        }catch(Exception e){
            throw e;
        }
    }

    public List<Mesto> ucitajMesta() throws Exception {
        UcitajMestaOperacija operacija = new UcitajMestaOperacija();
        operacija.izvrsi(null, null);
        return operacija.getMesta();
    }

    public void dodajPoslovnogPartnera(PoslovniPartner partner) throws Exception {
        DodajPoslovnogPartneraOperacija operacija = new DodajPoslovnogPartneraOperacija();
        operacija.izvrsi(partner, null);
    }

    public void izmeniPoslovnogPartnera(PoslovniPartner partner) throws Exception {
        IzmeniPoslovnogPartneraOperacija operacija = new IzmeniPoslovnogPartneraOperacija();
        operacija.izvrsi(partner, null);
    }

    public void obrisiMesto(Mesto mesto) throws Exception {
        ObrisiMestoOperacija operacija = new ObrisiMestoOperacija();
        operacija.izvrsi(mesto, null);
    }

    public void dodajMesto(Mesto m) throws Exception {
        DodajMestoOperacija operacija = new DodajMestoOperacija();
        operacija.izvrsi(m, null);
    }

    public void izmeniMesto(Mesto mesto) throws Exception {
        IzmeniMestoOperacija operacija = new IzmeniMestoOperacija();
        operacija.izvrsi(mesto, null);
    }

    public List<ElektricnoVozilo> ucitajElektricnaVozila() throws Exception {
        UcitajElektricnaVozilaOperacija operacija = new UcitajElektricnaVozilaOperacija();
        operacija.izvrsi(new ElektricnoVozilo(), null);
        return operacija.getVozila();
    }

    public void dodajElektricnoVozilo(ElektricnoVozilo vozilo) throws Exception {
        DodajElektricnoVoziloOperacija operacija = new DodajElektricnoVoziloOperacija();
        operacija.izvrsi(vozilo, null);
    }

    public void obrisiElektricnoVozilo(ElektricnoVozilo vozilo) throws Exception {
        ObrisiElektricnoVoziloOperacija operacija = new ObrisiElektricnoVoziloOperacija();
        operacija.izvrsi(vozilo, null);
    }

    public void izmeniElektricnoVozilo(ElektricnoVozilo vozilo) throws Exception {
        IzmeniElektricnoVoziloOperacija operacija = new IzmeniElektricnoVoziloOperacija();
        operacija.izvrsi(vozilo, null);
    }

    public List<ElektricnoVozilo> pretraziElektricnaVozila(String dodatakUpita) throws Exception {
        PretraziElektricnoVoziloOperacija operacija = new PretraziElektricnoVoziloOperacija();
        operacija.izvrsi(new ElektricnoVozilo(), dodatakUpita);
        return operacija.getVozila();
    }

    public List<Iznajmljivanje> ucitajIznajmljivanja() throws Exception {
        UcitajIznajmljivanjaOperacija operacija = new UcitajIznajmljivanjaOperacija();
        operacija.izvrsi(null, null);
        return operacija.getIznajmljivanja();
    }

    public List<StavkaIznajmljivanja> ucitajStavkeIznajmljivanja(Iznajmljivanje iznajmljivanje) throws Exception {
        UcitajStavkeIznajmljivanjaOperacija operacija = new UcitajStavkeIznajmljivanjaOperacija();
        operacija.izvrsi(null, iznajmljivanje.getIdIznajmljivanje() + "");
        return operacija.getStavke();
    }

    public void dodajIznajmljivanje(Iznajmljivanje i) throws Exception {
        DodajIznajmljivanjeOperacija operacija = new DodajIznajmljivanjeOperacija();
        System.out.println("ajze");
        operacija.izvrsi(i, null);
    }

    public void dodajStavkeIznajmljivanja(List<StavkaIznajmljivanja> stavkeIznajmljivanja) throws Exception {
        
        Statement st = DbConnectionFactory.getInstance().getConnection().createStatement();
        st.executeUpdate("ALTER TABLE stavkaiznajmljivanja AUTO_INCREMENT = 1");
        DodajStavkuIznajmljivanjaOperacija operacija = new DodajStavkuIznajmljivanjaOperacija();
        for (StavkaIznajmljivanja stavka : stavkeIznajmljivanja) {
            System.out.println(stavka);
            operacija.izvrsi(stavka, null);
        }
    }

    public int vratiSledeciIdIznajmljivanja() throws SQLException {
        int id = -1;
        String upit = "select MAX(idIznajmljivanje) as max_id from iznajmljivanje";
        Statement st = DbConnectionFactory.getInstance().getConnection().createStatement();
        ResultSet rs = st.executeQuery(upit);
        
        if(rs.next())
            id = rs.getInt("max_id");
        
        return id;
        
    }

    public void pobrisiSveStavke(int iznajmljivanje) throws SQLException{
        String upit = "Delete from stavkaiznajmljivanja where iznajmljivanje = " + iznajmljivanje;
        Statement st = DbConnectionFactory.getInstance().getConnection().createStatement();
        st.executeUpdate(upit);
        st.executeUpdate("ALTER TABLE stavkaiznajmljivanja AUTO_INCREMENT = 1");
    }
    
    public void izmeniIznajmljivanje(Iznajmljivanje i) throws Exception {
        IzmeniIznajmljivanjeOperacija operacija = new IzmeniIznajmljivanjeOperacija();
        operacija.izvrsi(i, null);
    }

    public List<Zaposleni> ucitajZaposlene() throws Exception {
        List<Zaposleni> zaposleni = new ArrayList<>();
        UcitajZaposleneOperacija operacija = new UcitajZaposleneOperacija();
        operacija.izvrsi(null, null);
        return operacija.getZaposleni();
    }

    public List<Iznajmljivanje> pretraziIznajmljivanja(String upit) throws Exception {
        PretraziIznajmljivanjaOperacija operacija = new PretraziIznajmljivanjaOperacija();
        operacija.izvrsi(null, upit);
        return operacija.getIznajmljivanja();
    }
    
}
