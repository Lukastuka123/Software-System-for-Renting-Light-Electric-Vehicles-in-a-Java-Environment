/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import com.sun.java.accessibility.util.AWTEventMonitor;
import cordinator.Cordinator;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.event.MouseInputAdapter;
import model.ElektricnoVozilo;
import model.Iznajmljivanje;
import model.PoslovniPartner;
import model.StatusVozila;
import model.StavkaIznajmljivanja;
import model.Zaposleni;
import view.PrikazIznajmljivanjaForma;
import view.modelTabele.ModelTabeleIznejmljivanje;
import view.modelTabele.ModelTabeleStavkaIznajmljivanja;

/**
 *
 * @author lukak
 */
public class PrikazIznajmljivanjaController {
    
    private PrikazIznajmljivanjaForma forma;
    List<ElektricnoVozilo> Pvozila = komunikacija.Komunikacija.getInstance().ucitajElektricnaVozila();
    List<PoslovniPartner> Ppartneri = komunikacija.Komunikacija.getInstance().ucitajPoslovnePartnere();
    List<Zaposleni> Pzaposleni = komunikacija.Komunikacija.getInstance().ucitajZaposlene();

    public PrikazIznajmljivanjaController(PrikazIznajmljivanjaForma forma) {
        this.forma = forma;
        addMouseListeners();
        addActionListeners();
    }
    
    public void pripremiFormu(){
        pripremiComboBoxeve();
        popuniTabeluIznajmljivanja();
        forma.setVisible(true);
    }

    private void popuniTabeluIznajmljivanja() {
        List<Iznajmljivanje> iznajmljivanja = komunikacija.Komunikacija.getInstance().vratiIznajmljivanja();
        ModelTabeleIznejmljivanje model = new ModelTabeleIznejmljivanje(iznajmljivanja);
        forma.getjTableIznajmljivanja().setModel(model);
        
        List<StavkaIznajmljivanja> stavke = new ArrayList<>();
        ModelTabeleStavkaIznajmljivanja modelStavke = new ModelTabeleStavkaIznajmljivanja(stavke);
        forma.getjTableStavkeIznajmljivanja().setModel(modelStavke);
    }
    
   

    private void addMouseListeners() {
        forma.iznajmljivanjeAddMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int red = forma.getjTableIznajmljivanja().getSelectedRow();
                if(red != -1){
                    ModelTabeleIznejmljivanje model = (ModelTabeleIznejmljivanje) forma.getjTableIznajmljivanja().getModel();
                    Iznajmljivanje iznajmljivanje = model.getIznajmljivanja().get(red);
                    List<StavkaIznajmljivanja> stavke = komunikacija.Komunikacija.getInstance().ucitajStavkeRacuna(iznajmljivanje);
                    
                    ModelTabeleStavkaIznajmljivanja modelStavake = new ModelTabeleStavkaIznajmljivanja(stavke);
                    forma.getjTableStavkeIznajmljivanja().setModel(modelStavake);
                }
                
            }
        });
        
    }

    private void addActionListeners() {
        forma.izmeniAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selektovaniRed = forma.getjTableIznajmljivanja().getSelectedRow();
                
                if(selektovaniRed == -1){
                    JOptionPane.showMessageDialog(forma, "MORATE SELEKTOVATI IZNAJMLJIVANJE ZA IZMENU", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                ModelTabeleIznejmljivanje model = (ModelTabeleIznejmljivanje) forma.getjTableIznajmljivanja().getModel();
                Iznajmljivanje iznajmljivanjeZaIzmenu = model.getIznajmljivanja().get(selektovaniRed);
                System.out.println("zaposelni : "+iznajmljivanjeZaIzmenu.getZaposleni());
                /*if(!Cordinator.getInstance().getUlogovani().equals(iznajmljivanjeZaIzmenu.getZaposleni()) ){
                    JOptionPane.showMessageDialog(forma, "MOZES IZMANITI SAMO REZERVACIJE KOJE SI TI KREIRAO", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }*/
                
                ModelTabeleStavkaIznajmljivanja modelStavki = (ModelTabeleStavkaIznajmljivanja) forma.getjTableStavkeIznajmljivanja().getModel();
                List<StavkaIznajmljivanja> stavke = modelStavki.getStavkeIznajmljivanja();
                
                /*
                boolean zavrseno = true;
                for (StavkaIznajmljivanja s : stavke) {
                    if(s.getDatumDo().after(new Date())){
                        zavrseno = false;
                        break;
                    }
                        
                }
                
                if(zavrseno){
                    JOptionPane.showMessageDialog(forma, "NE MOZES IZMENITI IZNAJMLJIVANJE KOJE JE U POPUNOSTI ZAVRSENO", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                  */ 
                Cordinator.getInstance().dodajParametar("iznajmljivanje", iznajmljivanjeZaIzmenu);
                Cordinator.getInstance().dodajParametar("stavke", stavke);
                Cordinator.getInstance().otvoriFormuAzurirajIznajmljivanje();
            }
        });
        
        forma.pretraziAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                Date datumIznajmljivanja = forma.getjDateChooserDatumIznajmljivanja().getDate();
                Zaposleni zaposleni = (Zaposleni) forma.getjComboBoxZaposleni().getSelectedItem();
                PoslovniPartner partner = (PoslovniPartner)forma.getjComboBoxPoslovniPartneri().getSelectedItem();
                ElektricnoVozilo vozilo = (ElektricnoVozilo)forma.getjComboBoxElektricnoVozilo().getSelectedItem();
                
                String upit = " join stavkaiznajmljivanja on(iznajmljivanje.idIznajmljivanje = stavkaiznajmljivanja.iznajmljivanje)"
                        + " join poslovnipartner on(poslovnipartner.idPoslovniPartner = iznajmljivanje.poslovniPartner )"
                        + " join zaposleni on(zaposleni.idZaposleni = iznajmljivanje.zaposleni )where 1=1 ";
                if(datumIznajmljivanja != null){
                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
                    upit += " and iznajmljivanje.datumIznajmljivanja = '" + sdf.format(datumIznajmljivanja) + "'";
                }
                if(!zaposleni.equals(new Zaposleni(-11,"","","",""))){
                    upit += " and iznajmljivanje.zaposleni = " + zaposleni.getIdZaposleni();
                }
                if(!partner.equals(new PoslovniPartner(-11,"","","",null))){
                    upit += " and iznajmljivanje.poslovniPartner = " + partner.getIdPoslovniPartner();
                }
                if(!vozilo.equals(new ElektricnoVozilo(-11,"",null,0,0,0,null))){
                    upit += " and stavkaiznajmljivanja.vozilo = " + vozilo.getIdVozila();
                }
                
                List<Iznajmljivanje> pretrazenaIznajmljivanja = komunikacija.Komunikacija.getInstance().pretraziIznajmljivanja(upit);
                
                if(pretrazenaIznajmljivanja.isEmpty()){
                    JOptionPane.showMessageDialog(forma, "SISTEM NE MOZE DA NADJE IZNAJMLJIVANJA PO ZADATIM KRITERIJUMIMA", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                ModelTabeleIznejmljivanje model = new ModelTabeleIznejmljivanje(pretrazenaIznajmljivanja);
                forma.getjTableIznajmljivanja().setModel(model);
                pripremiComboBoxeve();
                JOptionPane.showMessageDialog(forma, "SISTEM JE NASAO IZNAJMLJIVANJA PO ZADATIM KRITERIJUMIMA", "USPEH", JOptionPane.INFORMATION_MESSAGE);

            }
        });
    }

    private void pripremiComboBoxeve() {
        ElektricnoVozilo vozilo = new ElektricnoVozilo();
        vozilo.setIdVozila(-11);
        PoslovniPartner partner = new PoslovniPartner();
        partner.setIme("");
        partner.setPrezime("");
        partner.setIdPoslovniPartner(-11);
        Zaposleni zaposlen = new Zaposleni();
        zaposlen.setKorisnickoIme("");
        zaposlen.setSifra("");
        
        
        List<ElektricnoVozilo> vozila = Pvozila;
        forma.getjComboBoxElektricnoVozilo().removeAllItems();
        forma.getjComboBoxElektricnoVozilo().addItem(vozilo);
        for (ElektricnoVozilo elektricnoVozilo : vozila) {
            forma.getjComboBoxElektricnoVozilo().addItem(elektricnoVozilo);
        }
        
        List<PoslovniPartner> partneri = Ppartneri;
        forma.getjComboBoxPoslovniPartneri().removeAllItems();
        forma.getjComboBoxPoslovniPartneri().addItem(partner);
        for (PoslovniPartner poslovniPartner : partneri) {
            forma.getjComboBoxPoslovniPartneri().addItem(poslovniPartner);
        }
        
        List<Zaposleni> zaposleni = Pzaposleni;
        forma.getjComboBoxZaposleni().removeAllItems();
        forma.getjComboBoxZaposleni().addItem(zaposlen);
        for (Zaposleni zaposleni1 : zaposleni) {
            forma.getjComboBoxZaposleni().addItem(zaposleni1);
        }
        
    }
    
}
