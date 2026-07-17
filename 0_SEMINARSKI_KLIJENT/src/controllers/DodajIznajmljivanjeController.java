/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import com.toedter.calendar.JDateChooser;
import cordinator.Cordinator;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.JOptionPane;
import model.ElektricnoVozilo;
import model.Iznajmljivanje;
import model.PoslovniPartner;
import model.StatusVozila;
import model.StavkaIznajmljivanja;
import model.Zaposleni;
import view.DodajIznajmljivanjeForma;
import view.FormaMod;
import view.modelTabele.ModelTabeleStavkaIznajmljivanja;
import java.time.LocalDate;
import java.util.concurrent.TimeUnit;
/**
 *
 * @author lukak
 */
public class DodajIznajmljivanjeController {
    
    private DodajIznajmljivanjeForma forma;
    private List<StavkaIznajmljivanja> stavke = new ArrayList<>();
    private List<ElektricnoVozilo> vozila = new ArrayList<>();
    private List<ElektricnoVozilo> vozilaZaPromenu = new ArrayList<>();
    private Date datumIznajmljivanja = new Date();
    private Zaposleni zaposleni = cordinator.Cordinator.getInstance().getUlogovani();
    private Iznajmljivanje iznajmljivanjeZaIzmenu;
    private FormaMod modForme;
   

    public DodajIznajmljivanjeController(DodajIznajmljivanjeForma forma) {
        this.forma = forma;
        vozila = komunikacija.Komunikacija.getInstance().ucitajElektricnaVozila();
        addActionListeners();
        addMouseListeners();
    }

    private void addActionListeners() {
        
        forma.dodajStavkuAddActionListeners(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                Date datumOd = forma.getjDateChooserDatumOD().getDate();
                Date datumDo = forma.getjDateChooserDatumDo().getDate();
                
                
                if(datumOd == null){
                    JOptionPane.showMessageDialog(forma, "NISTE UNELI DATUM OD", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return ;
                }
                if(datumDo == null){
                    JOptionPane.showMessageDialog(forma, "NISTE UNELI DATUM DO", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return ;
                }
                
                
                
                datumOd.setHours(0);
                datumOd.setMinutes(0);
                datumOd.setSeconds(0);
                

                datumDo.setHours(0);
                datumDo.setMinutes(0);
                datumDo.setSeconds(0);
                
                if(datumDo.before(datumOd) || datumDo.equals(datumOd)){
                    JOptionPane.showMessageDialog(forma, "DATUM DO MORA BITI POSLE DATUMA OD", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    System.out.println(datumDo.before(datumOd) +"sdas");
                    return ;
                }
                
                
                ElektricnoVozilo elektricnoVozilo = (ElektricnoVozilo) forma.getjComboBoxElektricnaVozila().getSelectedItem();
                elektricnoVozilo.setStatus(StatusVozila.izdato);
                int rb = -1;
                
                long brojMS = datumDo.getTime() - datumOd.getTime();
                
                int brojDana = (int) Math.round(brojMS / (1000.0 * 60 * 60 * 24));
                System.out.println(brojDana);
                double cena = brojDana* elektricnoVozilo.getCena();
                
                StavkaIznajmljivanja stavka = new StavkaIznajmljivanja(rb, datumOd, datumDo, cena, elektricnoVozilo);
                stavke.add(stavka);
                vozila.remove(elektricnoVozilo);
                vozilaZaPromenu.remove(elektricnoVozilo);
                
                
                prikaziFormu(modForme);
                
                
                
            }
        });
        
        forma.obrisiStavkuAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                int selektovaniRed = forma.getjTableStavkeIznajmljivanja().getSelectedRow();
                if(selektovaniRed == -1){
                    JOptionPane.showMessageDialog(forma, "MORATE SELEKTOVATI STAVKU ZA BRISANJE", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                ModelTabeleStavkaIznajmljivanja model = (ModelTabeleStavkaIznajmljivanja) forma.getjTableStavkeIznajmljivanja().getModel();
                StavkaIznajmljivanja stavka = model.getStavkeIznajmljivanja().get(selektovaniRed);
                
                if(stavka.getDatumDo().before(new Date())){
                    JOptionPane.showMessageDialog(forma, "NE MOZES OBRISATI STAVKU KOJA JE ZAVRSENA", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                ElektricnoVozilo evozilo = stavka.getVozilo();
                evozilo.setStatus(StatusVozila.slobodno);
                vozila.add(evozilo);
                model.getStavkeIznajmljivanja().remove(selektovaniRed);
                if(!vozilaZaPromenu.contains(stavka.getVozilo()))
                    vozilaZaPromenu.add(stavka.getVozilo());
                prikaziFormu(modForme);
            }
        });
        
        forma.odustaniAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                forma.dispose();
            }
        });
        
        forma.kreirajIznajmljivanjeAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
            
                
                Iznajmljivanje iznajmljivanje = new Iznajmljivanje();
                
                iznajmljivanje.setDatumIznajmljivanja(datumIznajmljivanja);
                iznajmljivanje.setPoslovniPartner((PoslovniPartner) forma.getjComboBoxPoslovniPartneri().getSelectedItem());
                iznajmljivanje.setZaposleni(zaposleni);
                iznajmljivanje.setStavkeIznajmljivanja(stavke);
                double ukupanIznos = 0;
                for (StavkaIznajmljivanja s : stavke) {
                    ukupanIznos += s.getCena();
                }
                System.out.println(ukupanIznos);
                iznajmljivanje.setUkupanIznos(ukupanIznos);
                
                
                try{
                    komunikacija.Komunikacija.getInstance().dodajIznajmljivanje(iznajmljivanje);
                    JOptionPane.showMessageDialog(forma, "SISTEM JE ZAPAMTIO IZNAJMLJIVANJE", "USPEH", JOptionPane.INFORMATION_MESSAGE);
                    
                    for (StavkaIznajmljivanja stavkaIznajmljivanja : stavke) {
                        ElektricnoVozilo evozilo = stavkaIznajmljivanja.getVozilo();
                        evozilo.setStatus(StatusVozila.izdato);
                        komunikacija.Komunikacija.getInstance().izmeniElektricnoVozilo(evozilo);
                    }
                    
                    
                    forma.dispose();
                    cordinator.Cordinator.getInstance().osveziGlavnuFormu();

                }catch(Exception ex){
                    JOptionPane.showMessageDialog(forma, ex.getMessage(), "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
            }
        });
        
        forma.izmeniIznajmljivanjeAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               
                
                if(forma.getjDateChooserDatumIznajmljivanja().getDate().after(new Date())){
                    JOptionPane.showMessageDialog(forma, "DATUM IZNAJMLJIVANJA POGRESAN, U BUDUCNOSTI JE", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return ;
                }
                
                iznajmljivanjeZaIzmenu.setDatumIznajmljivanja(forma.getjDateChooserDatumIznajmljivanja().getDate());
                iznajmljivanjeZaIzmenu.setPoslovniPartner((PoslovniPartner) forma.getjComboBoxPoslovniPartneri().getSelectedItem());
                iznajmljivanjeZaIzmenu.setZaposleni(zaposleni);
                iznajmljivanjeZaIzmenu.setStavkeIznajmljivanja(stavke);
                double ukupanIznos = 0;
                for (StavkaIznajmljivanja s : stavke) {
                    s.setIznajmljivanje(iznajmljivanjeZaIzmenu);
                    ukupanIznos += s.getCena();
                }
                
                iznajmljivanjeZaIzmenu.setUkupanIznos(ukupanIznos);
                
                
                try{
                    komunikacija.Komunikacija.getInstance().izmeniIznajmljivanje(iznajmljivanjeZaIzmenu);
                    JOptionPane.showMessageDialog(forma, "SISTEM JE USPEO DA SACUVA IZNAJMLJIVANJE", "USPEH", JOptionPane.INFORMATION_MESSAGE);
                    
                    for (StavkaIznajmljivanja stavkaIznajmljivanja : stavke) {
                        ElektricnoVozilo evozilo = stavkaIznajmljivanja.getVozilo();
                        evozilo.setStatus(StatusVozila.izdato);
                        komunikacija.Komunikacija.getInstance().izmeniElektricnoVozilo(evozilo);    
                    }
                    
                    for (ElektricnoVozilo evozilo : vozilaZaPromenu) {
                        evozilo.setStatus(StatusVozila.slobodno);
                        komunikacija.Komunikacija.getInstance().izmeniElektricnoVozilo(evozilo);
                    }
                    
                    forma.dispose();
                    cordinator.Cordinator.getInstance().osveziGlavnuFormu();

                }catch(Exception ex){
                    JOptionPane.showMessageDialog(forma, ex.getMessage(), "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
            }
        });
        
    }

    public void prikaziFormu(FormaMod mod) {
        modForme = mod;
        switch (mod) {
            case DODAJ:
                pripremiFormu();
                break;
            case IZMENI:
                forma.getjLabelPromeni().setText("IZMENI");
                forma.setTitle("E RENT Izmeni iznajmljivanje");
                pripremiFormuIzmena();
                break;
            default:
                throw new AssertionError();
        }
        
        forma.setVisible(true);
    }

    private void pripremiFormu() {
        
        forma.getjButtonIzmeniIznajmljivanje().setVisible(false);
        List<PoslovniPartner> poslovniPartneri = komunikacija.Komunikacija.getInstance().ucitajPoslovnePartnere();
        for (PoslovniPartner p : poslovniPartneri) {
            forma.getjComboBoxPoslovniPartneri().addItem(p);
        }
        
        forma.getjComboBoxElektricnaVozila().removeAllItems();
        for (ElektricnoVozilo v : vozila) {
            if(v.getStatus() == StatusVozila.slobodno){
                forma.getjComboBoxElektricnaVozila().addItem(v);
                
            }
        }
        
        
        Date datumOd = new Date();
        forma.getjDateChooserDatumOD().setDate(datumOd);
        forma.getjDateChooserDatumOD().setEnabled(false);
        
        ModelTabeleStavkaIznajmljivanja model = new ModelTabeleStavkaIznajmljivanja(stavke);
        forma.getjTableStavkeIznajmljivanja().setModel(model);
        
        
        
        forma.getjDateChooserDatumIznajmljivanja().setDate(datumIznajmljivanja);
        forma.getjDateChooserDatumIznajmljivanja().setEnabled(false);
        
    }
    
    
    private void pripremiFormuIzmena() {
        
        forma.getjButtonKreirajIznajmljivanje().setVisible(false);
        iznajmljivanjeZaIzmenu = (Iznajmljivanje) Cordinator.getInstance().vratiParametar("iznajmljivanje");
        
        List<PoslovniPartner> poslovniPartneri = komunikacija.Komunikacija.getInstance().ucitajPoslovnePartnere();
        for (PoslovniPartner p : poslovniPartneri) {
            forma.getjComboBoxPoslovniPartneri().addItem(p);
        }
        forma.getjComboBoxPoslovniPartneri().setSelectedItem(iznajmljivanjeZaIzmenu.getPoslovniPartner());
        
        forma.getjDateChooserDatumIznajmljivanja().setDate(iznajmljivanjeZaIzmenu.getDatumIznajmljivanja());
        
        forma.getjComboBoxElektricnaVozila().removeAllItems();
        for (ElektricnoVozilo v : vozila) {
            if(v.getStatus() == StatusVozila.slobodno){
                forma.getjComboBoxElektricnaVozila().addItem(v);
                
            }
        }
        
        /*
        Date datumOd = new Date();
        forma.getjDateChooserDatumOD().setDate(datumOd);
        forma.getjDateChooserDatumOD().setEnabled(false);
        */
        stavke = (List<StavkaIznajmljivanja>) Cordinator.getInstance().vratiParametar("stavke");
        ModelTabeleStavkaIznajmljivanja model = new ModelTabeleStavkaIznajmljivanja(stavke);
        forma.getjTableStavkeIznajmljivanja().setModel(model);
        
        
        
        
    }

    private void addMouseListeners() {
        forma.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int selektovaniRed = forma.getjTableStavkeIznajmljivanja().getSelectedRow();
                ModelTabeleStavkaIznajmljivanja model = (ModelTabeleStavkaIznajmljivanja) forma.getjTableStavkeIznajmljivanja().getModel();
                StavkaIznajmljivanja stavka = model.getStavkeIznajmljivanja().get(selektovaniRed);
                
                forma.getjComboBoxElektricnaVozila().setSelectedItem(stavka.getVozilo());
                forma.getjDateChooserDatumDo().setDate(stavka.getDatumDo());
                forma.getjDateChooserDatumOD().setDate(stavka.getDatumOd());
            }
            
            
        });
    }
    
    
    
}
