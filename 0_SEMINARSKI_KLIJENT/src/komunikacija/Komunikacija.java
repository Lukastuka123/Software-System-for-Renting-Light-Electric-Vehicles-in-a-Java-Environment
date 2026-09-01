/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package komunikacija;

import Util.UtilProp;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.ElektricnoVozilo;
import model.Iznajmljivanje;
import model.Mesto;
import model.PoslovniPartner;
import model.StavkaIznajmljivanja;
import model.Zaposleni;

/**
 *
 * @author lukak
 */
public class Komunikacija {
    
    private Socket socket;
    private Posiljalac posiljalac;
    private Primalac primalac;
    private UtilProp util = new UtilProp();
    
    private static Komunikacija instance;
    public static Komunikacija getInstance(){
        if(instance == null)
            instance = new Komunikacija();
        return instance;
    }
    
    public void konekcija(){
        try {
            int port = Integer.parseInt(util.getPort());
            socket = new Socket(util.getAdresa(), port);
            posiljalac = new Posiljalac(socket);
            primalac = new Primalac(socket);
        } catch (IOException ex) {
            System.out.println("NEUSPELA PRIJAVA NA SERVER");
        }
    }

    public Zaposleni login(String username, String password) {
        Zaposleni zaposleni = new Zaposleni();
        zaposleni.setKorisnickoIme(username);
        zaposleni.setSifra(password);
        
        Zahtev zahtev = new Zahtev(Operacija.LOGIN, zaposleni);
        posiljalac.posalji(zahtev);
        
        Odgovor odgovor = (Odgovor) primalac.primi(); 
        zaposleni = (Zaposleni) odgovor.getOdgovor();
        
        
        return zaposleni;
    }

    public List<PoslovniPartner> ucitajPoslovnePartnere() {
        List<PoslovniPartner> poslovniPartneri = new ArrayList<>();
        
        Zahtev zahtev = new Zahtev(Operacija.UCITAJ_POSLOVNE_PARTNERE, null);
        posiljalac.posalji(zahtev);
        
        Odgovor odgovor = (Odgovor) primalac.primi();
        poslovniPartneri = (List<PoslovniPartner>) odgovor.getOdgovor();
        
        
        return poslovniPartneri;
    }

    public void obrisiPoslovnogPartnera(PoslovniPartner pp) throws Exception {
        Zahtev zahtev = new Zahtev(Operacija.OBRISI_POSLOVNOG_PARTNERA, pp);
        posiljalac.posalji(zahtev);
        
        Odgovor odgovor = (Odgovor) primalac.primi();
        if(odgovor.getOdgovor() == null){
        }else{
            throw (Exception)odgovor.getOdgovor();
        }
        
    }

    public List<Mesto> ucitajMesta() {
        List<Mesto> mesta = new ArrayList<>();
        
        Zahtev zahtev = new Zahtev(Operacija.UCITAJ_MESTA, null);
        posiljalac.posalji(zahtev);
        Odgovor odgovor = (Odgovor)primalac.primi();
        mesta = (List<Mesto>) odgovor.getOdgovor();
        
        
        return mesta;
    }

    public void dodajPoslovnogPartnera(PoslovniPartner partner) throws Exception {
        Zahtev zahtev = new Zahtev(Operacija.DODAJ_POSLOVNOG_PARTNERA, partner);
        posiljalac.posalji(zahtev);
        
        Odgovor odgovor = (Odgovor) primalac.primi();
        if(odgovor.getOdgovor() instanceof Exception)
            throw (Exception)odgovor.getOdgovor();
    }

    public void azurirajPoslovnogPartnera(PoslovniPartner noviPartner) throws Exception {
        Zahtev zahtev = new Zahtev(Operacija.AZURIRAJ_POSLOVNOG_PARTNERA, noviPartner);
        posiljalac.posalji(zahtev);
        
        Odgovor odgovor = (Odgovor) primalac.primi();
        if(odgovor.getOdgovor() == null){
            cordinator.Cordinator.getInstance().osveziFormu();
        }else{
            throw (Exception)odgovor.getOdgovor();
        }
    }

    public void obrisiMesto(Mesto mesto) throws Exception {
        Zahtev zahtev = new Zahtev(Operacija.OBRISI_MESTO, mesto);
        posiljalac.posalji(zahtev);
        
        Odgovor odgovor = (Odgovor) primalac.primi();
        
        if(odgovor.getOdgovor() == null){
            
        }else{
            throw (Exception)odgovor.getOdgovor();
        }
        
        
    }

    public void dodajMesto(Mesto mesto) throws Exception {
        Zahtev zahtev = new Zahtev(Operacija.DODAJ_MESTO, mesto);
        posiljalac.posalji(zahtev);
        Odgovor odgovor = (Odgovor) primalac.primi();
        
        if(odgovor.getOdgovor() != null){
            throw (Exception)odgovor.getOdgovor();
        }
        
        
    }

    public void azurirajMesto(Mesto mesto) throws Exception {
        Zahtev zahtev = new Zahtev(Operacija.AZURIRAJ_MESTO, mesto);
        posiljalac.posalji(zahtev);
        Odgovor odgovor = (Odgovor) primalac.primi();
        if(odgovor.getOdgovor() != null){
            throw (Exception)odgovor.getOdgovor();
        }
       
    }

    public List<ElektricnoVozilo> ucitajElektricnaVozila()  {
        Zahtev zahtev = new Zahtev(Operacija.UCITAJ_ELEKTRICNA_VOZILA, null);
        posiljalac.posalji(zahtev);
        
        Odgovor odgovor = (Odgovor) primalac.primi();
        List<ElektricnoVozilo> vozila = (List<ElektricnoVozilo>)odgovor.getOdgovor();
        return vozila;
    }

    public void dodajElektricnoVozilo(ElektricnoVozilo vozilo) throws Exception {
        Zahtev zahtev = new Zahtev(Operacija.DODAJ_ELEKTRICNO_VOZILO, vozilo);
        posiljalac.posalji(zahtev);
        
        Odgovor odgovor = (Odgovor) primalac.primi();
        if(odgovor.getOdgovor()!=null){
            throw (Exception)odgovor.getOdgovor();
        }
    }

    public void obrisiElektricnoVozilo(ElektricnoVozilo vozilo) throws Exception {
        Zahtev zahtev = new Zahtev(Operacija.OBRISI_ELEKTRICNO_VOZILO, vozilo);
        posiljalac.posalji(zahtev);
        Odgovor odgovor = (Odgovor) primalac.primi();
        
        if(odgovor.getOdgovor() != null){
            throw (Exception)odgovor.getOdgovor();
        }
    }

    public void izmeniElektricnoVozilo(ElektricnoVozilo vozilo) throws Exception {
        Zahtev zahtev = new Zahtev(Operacija.IZMENI_ELEKTRICNO_VOZILO, vozilo);
        posiljalac.posalji(zahtev);
        Odgovor odgovor = (Odgovor) primalac.primi();
        
        if(odgovor.getOdgovor() != null){
            throw (Exception)odgovor.getOdgovor();
        }
    }

    public List<ElektricnoVozilo> pretraziElektricnaVozila(String dodatakUpita)  {
        Zahtev zahtev = new Zahtev(Operacija.PRETRAZI_ELEKTRICNA_VOZILA, dodatakUpita);
        posiljalac.posalji(zahtev);
        
        Odgovor odgovor = (Odgovor) primalac.primi();
        List<ElektricnoVozilo> novaVozila = new ArrayList<>();
        
        
        novaVozila = (List<ElektricnoVozilo>) odgovor.getOdgovor();
        
        return novaVozila;
        
    }

    public List<Iznajmljivanje> vratiIznajmljivanja() {
        Zahtev zahtev = new Zahtev(Operacija.UCITAJ_IZNAJMLJIVANJA, null);
        posiljalac.posalji(zahtev);
        Odgovor odgovor = (Odgovor) primalac.primi();
        List<Iznajmljivanje> iznajmljivanja = (List<Iznajmljivanje>) odgovor.getOdgovor();
        return iznajmljivanja;
    }

    public List<StavkaIznajmljivanja> ucitajStavkeRacuna(Iznajmljivanje iznajmljivanje) {
        Zahtev zahtev = new Zahtev(Operacija.UCITAJ_STAVKE_RACUNA, iznajmljivanje);
        posiljalac.posalji(zahtev);
        Odgovor odgovor = (Odgovor) primalac.primi();
        return (List<StavkaIznajmljivanja>) odgovor.getOdgovor();
    }

    public void dodajIznajmljivanje(Iznajmljivanje iznajmljivanje) throws Exception {
        Zahtev zahtev = new Zahtev(Operacija.DODAJ_IZNAJMLJIVANJE, iznajmljivanje);
        posiljalac.posalji(zahtev);

        Odgovor odgovor = (Odgovor) primalac.primi();

        if(odgovor.getOdgovor() != null){
            System.out.println("greska je ");
            throw (Exception)odgovor.getOdgovor();
        }
    }

    public void izmeniIznajmljivanje(Iznajmljivanje iznajmljivanje) throws Exception {
        Zahtev zahtev = new Zahtev(Operacija.IZMENI_IZNAJMLJIVANJE, iznajmljivanje);
        posiljalac.posalji(zahtev);

        Odgovor odgovor = (Odgovor) primalac.primi();

        if(odgovor.getOdgovor() != null){
            System.out.println("greska je ");
            throw (Exception)odgovor.getOdgovor();
        }
    }

    public List<Zaposleni> ucitajZaposlene() {
        Zahtev zahtev = new Zahtev(Operacija.UCITAJ_ZAPOSLENE, null);
        posiljalac.posalji(zahtev);
        
        Odgovor odgovor = (Odgovor) primalac.primi();
        List<Zaposleni> zaposleni = (List<Zaposleni>)odgovor.getOdgovor();
        return zaposleni;
    }

    public List<Iznajmljivanje> pretraziIznajmljivanja(String upit) {
        Zahtev zahtev = new Zahtev(Operacija.PRETRAZI_IZNAJMLJIVANJA, upit);
        posiljalac.posalji(zahtev);
        
        Odgovor odgovor = (Odgovor) primalac.primi();
        List<Iznajmljivanje> novaIznajmljivanja = new ArrayList<>();
        
        
        novaIznajmljivanja = (List<Iznajmljivanje>) odgovor.getOdgovor();
        
        return novaIznajmljivanja;
    }
    
    //
}
