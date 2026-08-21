/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package niti;

import controller.Controller;
import java.io.IOException;
import java.net.Socket;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.logging.Level;
import java.util.logging.Logger;
import komunikacija.Odgovor;
import komunikacija.Operacija;
import static komunikacija.Operacija.OBRISI_POSLOVNOG_PARTNERA;
import static komunikacija.Operacija.UCITAJ_MESTA;
import static komunikacija.Operacija.UCITAJ_POSLOVNE_PARTNERE;
import komunikacija.Posiljalac;
import komunikacija.Primalac;
import komunikacija.Zahtev;
import model.ElektricnoVozilo;
import model.Iznajmljivanje;
import model.Mesto;
import model.PoslovniPartner;
import model.StavkaIznajmljivanja;
import model.Zaposleni;

public class ObradaKlijentskihZahteva extends Thread {

    private Socket s;
    private Posiljalac posiljalac;
    private Primalac primalac;
    private boolean kraj = false;
    private Zaposleni zaposleni;
    private boolean ulogovan = false;

    public ObradaKlijentskihZahteva(Socket s) {
        this.s = s;
        posiljalac = new Posiljalac(s);
        primalac = new Primalac(s);
    }

    @Override
    public void run() {
        while (!kraj) {
            try {

                Zahtev zahtev = (Zahtev) primalac.primi();
                Odgovor odgovor = new Odgovor();

                if (zahtev == null) {
                    System.out.println("Klijent diskonektovan.");
                    prekiniNit();
                    break;
                }

                switch (zahtev.getOperacija()) {
                    case LOGIN:

                        zaposleni = (Zaposleni) zahtev.getParametar();
                        if (server.Server.getInstance().getKlijenti().contains(this)) {
                            System.out.println("da");
                            odgovor.setOdgovor(new Zaposleni());
                        } else {
                            zaposleni = Controller.getInstance().login(zaposleni);
                            if (zaposleni != null) {
                                server.Server.getInstance().getKlijenti().add(this);
                            }
                            main.Main.sf.pripremiTabelu();
                            odgovor.setOdgovor(zaposleni);
                        }
                        break;

                    case UCITAJ_POSLOVNE_PARTNERE:
                        List<PoslovniPartner> poslovniPartneri = new ArrayList<>();
                        poslovniPartneri = Controller.getInstance().ucitajPoslovnePartnere();

                        odgovor.setOdgovor(poslovniPartneri);
                        break;
                    case OBRISI_POSLOVNOG_PARTNERA:
                        PoslovniPartner poslovniPartner = (PoslovniPartner) zahtev.getParametar();
                        try {
                            Controller.getInstance().obrisiPoslovnogPartnera(poslovniPartner);
                            odgovor.setOdgovor(null);

                        } catch (Exception e) {
                            e = new Exception(e.getMessage() + "poslovnog partnera");
                            odgovor.setOdgovor(e);
                        }
                        break;
                    case UCITAJ_MESTA:
                        List<Mesto> mesta = Controller.getInstance().ucitajMesta();
                        odgovor.setOdgovor(mesta);
                        break;
                    case DODAJ_POSLOVNOG_PARTNERA:
                        try {
                            PoslovniPartner partner = (PoslovniPartner) zahtev.getParametar();
                            Controller.getInstance().dodajPoslovnogPartnera(partner);
                            odgovor.setOdgovor(null);
                        } catch (Exception e) {
                            odgovor.setOdgovor(e);
                        }
                        break;
                    case AZURIRAJ_POSLOVNOG_PARTNERA:
                        try {
                            PoslovniPartner partner = (PoslovniPartner) zahtev.getParametar();
                            Controller.getInstance().izmeniPoslovnogPartnera(partner);
                            odgovor.setOdgovor(null);
                        } catch (Exception e) {
                            odgovor.setOdgovor(e);
                        }
                        break;
                    case OBRISI_MESTO:
                        try {
                            Mesto mesto = (Mesto) zahtev.getParametar();
                            Controller.getInstance().obrisiMesto(mesto);
                            odgovor.setOdgovor(null);
                        } catch (Exception e) {
                            Exception ex = new Exception(e.getMessage() + "mesto.");
                            odgovor.setOdgovor(ex);
                        }
                        break;
                    case DODAJ_MESTO:
                        try {
                            Mesto m = (Mesto) zahtev.getParametar();
                            Controller.getInstance().dodajMesto(m);
                            odgovor.setOdgovor(null);
                        } catch (Exception e) {
                            odgovor.setOdgovor(e);
                        }
                        break;
                    case AZURIRAJ_MESTO:
                        try {
                            Mesto mesto = (Mesto) zahtev.getParametar();
                            Controller.getInstance().izmeniMesto(mesto);
                            odgovor.setOdgovor(null);
                        } catch (Exception e) {
                            odgovor.setOdgovor(e);
                        }
                        break;
                    case UCITAJ_ELEKTRICNA_VOZILA:
                        List<ElektricnoVozilo> vozila = Controller.getInstance().ucitajElektricnaVozila();
                        odgovor.setOdgovor(vozila);
                        break;
                    case DODAJ_ELEKTRICNO_VOZILO:
                        try {
                            ElektricnoVozilo vozilo = (ElektricnoVozilo) zahtev.getParametar();
                            Controller.getInstance().dodajElektricnoVozilo(vozilo);
                            odgovor.setOdgovor(null);
                        } catch (Exception e) {
                            odgovor.setOdgovor(e);
                        }
                        break;
                    case OBRISI_ELEKTRICNO_VOZILO:
                        try {
                            ElektricnoVozilo vozilo = (ElektricnoVozilo) zahtev.getParametar();
                            Controller.getInstance().obrisiElektricnoVozilo(vozilo);
                            odgovor.setOdgovor(null);
                        } catch (Exception e) {
                            Exception ex = new Exception(e.getMessage() + "elektricno vozilo");
                            odgovor.setOdgovor(ex);
                        }
                        break;
                    case IZMENI_ELEKTRICNO_VOZILO:
                        try {
                            ElektricnoVozilo vozilo = (ElektricnoVozilo) zahtev.getParametar();
                            Controller.getInstance().izmeniElektricnoVozilo(vozilo);
                            odgovor.setOdgovor(null);
                        } catch (Exception e) {
                            odgovor.setOdgovor(e);
                        }
                        break;
                    case PRETRAZI_ELEKTRICNA_VOZILA:
                        String dodatakUpita = (String) zahtev.getParametar();
                        List<ElektricnoVozilo> novaVozila = Controller.getInstance().pretraziElektricnaVozila(dodatakUpita);
                        odgovor.setOdgovor(novaVozila);
                        break;
                    case UCITAJ_IZNAJMLJIVANJA:
                        List<Iznajmljivanje> iznajmljivanja = Controller.getInstance().ucitajIznajmljivanja();
                        odgovor.setOdgovor(iznajmljivanja);
                        for (Iznajmljivanje iznajmljivanje : iznajmljivanja) {
                            System.out.println(iznajmljivanje);
                        }
                        break;
                    case UCITAJ_STAVKE_RACUNA:
                        Iznajmljivanje iznajmljivanje = (Iznajmljivanje) zahtev.getParametar();
                        List<StavkaIznajmljivanja> stavke = Controller.getInstance().ucitajStavkeIznajmljivanja(iznajmljivanje);
                        odgovor.setOdgovor(stavke);
                        break;
                    case DODAJ_IZNAJMLJIVANJE:
                        try {
                            Iznajmljivanje i = (Iznajmljivanje) zahtev.getParametar();
                            Controller.getInstance().dodajIznajmljivanje(i);
                            odgovor.setOdgovor(null);
                        } catch (Exception e) {
                            System.out.println(e.getMessage());
                            odgovor.setOdgovor(e);
                        }
                        break;
                    case IZMENI_IZNAJMLJIVANJE:
                        try {
                            Iznajmljivanje i = (Iznajmljivanje) zahtev.getParametar();
                            Zaposleni trenutni = i.getZaposleni();

                            if (!trenutni.getIme().equals(zaposleni.getIme())) {

                                odgovor.setOdgovor(new Exception("MOZES SAMO IZMENITI IZNAJMLJIVANJA KOJE SI TI KREIRAO"));
                                break;
                            }
                           
                            Controller.getInstance().izmeniIznajmljivanje(i);
                            odgovor.setOdgovor(null);
                            
                        } catch (Exception e) {
                            System.out.println(e);
                            odgovor.setOdgovor(e);
                        }
                        break;
                    case UCITAJ_ZAPOSLENE:
                        List<Zaposleni> zaposlenii = Controller.getInstance().ucitajZaposlene();
                        odgovor.setOdgovor(zaposlenii);
                        break;
                    case PRETRAZI_IZNAJMLJIVANJA:
                        String upit = (String) zahtev.getParametar();
                        List<Iznajmljivanje> pretrazenaIznajmljivanja = Controller.getInstance().pretraziIznajmljivanja(upit);
                        odgovor.setOdgovor(pretrazenaIznajmljivanja);
                        break;
                    default:
                        System.out.println("greska kod switcha okz");
                }

                posiljalac.posalji(odgovor);
            } catch (Exception ex) {
                prekiniNit();
            }
        }
    }

    public void prekiniNit() {
        kraj = true;
        try {
            server.Server.getInstance().getKlijenti().remove(this);
            main.Main.sf.pripremiTabelu();
            s.close();
        } catch (Exception ex) {
            System.out.println("ovde");
            ex.printStackTrace();
        }
        interrupt();
    }

    public Zaposleni getZaposleni() {
        return zaposleni;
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
        final ObradaKlijentskihZahteva other = (ObradaKlijentskihZahteva) obj;
        return Objects.equals(this.zaposleni, other.zaposleni);
    }

    public void setUlogovan(boolean ulogovan) {
        this.ulogovan = ulogovan;
    }

}
