/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import model.ElektricnoVozilo;
import model.KategorijaVozila;
import model.StatusVozila;
import view.Filtriranje;
import static view.Filtriranje.OPADAJUCE;
import static view.Filtriranje.RASTUCE;
import view.PrikazElektricnihVozilaForma;
import view.modelTabele.ModelTabeleVozila;

/**
 *
 * @author lukak
 */
public class PrikazElektricnihVozilaController {
    
    private PrikazElektricnihVozilaForma forma;
    private boolean filtrirana = false;

    public PrikazElektricnihVozilaController(PrikazElektricnihVozilaForma forma) {
        this.forma = forma;
        addActionListeners();
    }

    private void addActionListeners() {
        forma.obrisiAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selektovaniRed = forma.getjTableVozila().getSelectedRow();
                    
                if(selektovaniRed == -1){
                    JOptionPane.showMessageDialog(forma, "MORATE SELEKTOVATI ELEKTRICNO VOZILO ZA BRISANJE", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                ModelTabeleVozila mtv = (ModelTabeleVozila) forma.getjTableVozila().getModel();
                ElektricnoVozilo vozilo = mtv.getVozila().get(selektovaniRed);
                
                try{
                    komunikacija.Komunikacija.getInstance().obrisiElektricnoVozilo(vozilo);
                    JOptionPane.showMessageDialog(forma, "SISTEM JE OBRISAO ELEKTRICNO VOZILO", "USPEH", JOptionPane.INFORMATION_MESSAGE);
                    prikaziFormu();

                }catch(Exception ex){
                    JOptionPane.showMessageDialog(forma, ex.getMessage(), "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                        
            }
        });
        
        forma.azurirajAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selektovaniRed = forma.getjTableVozila().getSelectedRow();
                
                if(selektovaniRed == -1){
                    JOptionPane.showMessageDialog(forma, "MORATE SELEKTOVATI ELEKTRICNO VOZILO ZA IZMENU", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                ModelTabeleVozila mtv = (ModelTabeleVozila) forma.getjTableVozila().getModel();
                ElektricnoVozilo vozilo = mtv.getVozila().get(selektovaniRed);
                
                cordinator.Cordinator.getInstance().dodajParametar("elektricno vozilo", vozilo);
                cordinator.Cordinator.getInstance().otvoriFormuAzurirajElektricnoVozilo();
            }
        });
        
        forma.pretraziAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                String naziv = "";
                if(forma.getjTextFieldNaziv().getText().trim().isEmpty() || forma.getjTextFieldNaziv().getText().trim() == null){
                    naziv = " where 1=1 ";
                }else{
                    naziv = " where elektricnovozilo.naziv like '%" + forma.getjTextFieldNaziv().getText().trim() + "%' ";
                }
                Filtriranje c = (Filtriranje) forma.getjComboBoxCena().getSelectedItem();
                Filtriranje sn = (Filtriranje) forma.getjComboBoxSnagaUKW().getSelectedItem();
                Filtriranje kap = (Filtriranje) forma.getjComboBoxKapacitetBaterije().getSelectedItem();
                
                String cena ="";
                if(c!=null)
                switch (c) {
                    case OPADAJUCE: cena += ", elektricnovozilo.cena DESC"; break;
                    case RASTUCE: cena += ", elektricnovozilo.cena ASC"; break;
                    default: 
                }
                
                String snagaUKW = "";
                if(sn != null)
                switch (sn) {
                    case OPADAJUCE: snagaUKW += ", elektricnovozilo.snagaUKW DESC"; break;
                    case RASTUCE: snagaUKW += ", elektricnovozilo.snagaUKW ASC"; break;
                    default: 
                }
                
                String kapacitetBaterije = "";
                if(kap != null)
                switch (kap) {
                    case OPADAJUCE: snagaUKW += ", elektricnovozilo.kapacitetBaterije DESC"; break;
                    case RASTUCE: snagaUKW += ", elektricnovozilo.kapacitetBaterije ASC"; break;
                    default: 
                }
                
                StatusVozila status = (StatusVozila) forma.getjComboBoxStatus().getSelectedItem();
                KategorijaVozila kategorija = (KategorijaVozila)forma.getjComboBoxKategorija().getSelectedItem();
                
                
                String dodatakUpita =naziv;
                if(status != null) dodatakUpita += " and elektricnovozilo.status = '" + status.toString() + "'";
                if(kategorija != null) dodatakUpita += " and elektricnovozilo.kategorija = '" + kategorija.toString() + "'";
                if(c != null || sn != null || kap !=null) dodatakUpita += " ORDER BY 1=1";
                
                dodatakUpita += cena + snagaUKW + kapacitetBaterije;
                System.out.println(dodatakUpita);
                
                List<ElektricnoVozilo> novaVozila = komunikacija.Komunikacija.getInstance().pretraziElektricnaVozila(dodatakUpita);
                
                for (ElektricnoVozilo elektricnoVozilo : novaVozila) {
                    System.out.println(elektricnoVozilo.getKategorija());
                }
                
                ModelTabeleVozila mtv = new ModelTabeleVozila(novaVozila);
                forma.getjTableVozila().setModel(mtv);
                forma.setVisible(true);
                popuniComboBoxeve();
                
                
                
            }
        });
        
        
         
    }

    public void prikaziFormu() {
        pripremiFormu();
    }

    private void pripremiFormu() {
        List<ElektricnoVozilo> vozila = komunikacija.Komunikacija.getInstance().ucitajElektricnaVozila();
        ModelTabeleVozila mtv = new ModelTabeleVozila(vozila);
        forma.getjTableVozila().setModel(mtv);
        forma.setVisible(true);
        popuniComboBoxeve();
        
    }

    private void popuniComboBoxeve() {
       
        DefaultComboBoxModel modelCena = new DefaultComboBoxModel();
        modelCena.addElement(null);
        for (Filtriranje value : Filtriranje.values()) {
            modelCena.addElement(value);
        }
        forma.getjComboBoxCena().setModel(modelCena);
        
        DefaultComboBoxModel modelSnaga = new DefaultComboBoxModel();
        modelSnaga.addElement(null);
        for (Filtriranje value : Filtriranje.values()) {
            modelSnaga.addElement(value);
        }
        forma.getjComboBoxSnagaUKW().setModel(modelSnaga);
        
        DefaultComboBoxModel modelBaterija = new DefaultComboBoxModel();
        modelBaterija.addElement(null);
        for (Filtriranje value : Filtriranje.values()) {
            modelBaterija.addElement(value);
        }
        forma.getjComboBoxKapacitetBaterije().setModel(modelBaterija);
        
        DefaultComboBoxModel modelKategorija = new DefaultComboBoxModel();
        modelKategorija.addElement(null);
        for (KategorijaVozila value : KategorijaVozila.values()) {
            modelKategorija.addElement(value);
        }
        forma.getjComboBoxKategorija().setModel(modelKategorija);
        
        DefaultComboBoxModel modelStatus = new DefaultComboBoxModel();
        modelStatus.addElement(null);
        for (StatusVozila value : StatusVozila.values()) {
            modelStatus.addElement(value);
        }
        forma.getjComboBoxStatus().setModel(modelStatus);
    }
    
    
    
    
}
