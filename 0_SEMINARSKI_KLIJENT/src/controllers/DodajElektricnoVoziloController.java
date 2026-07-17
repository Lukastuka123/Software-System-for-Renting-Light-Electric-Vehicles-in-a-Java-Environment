/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import model.ElektricnoVozilo;
import model.KategorijaVozila;
import model.StatusVozila;
import view.DodajElektricnoVoziloForma;
import view.FormaMod;

/**
 *
 * @author lukak
 */
public class DodajElektricnoVoziloController {
   
    private DodajElektricnoVoziloForma forma;
    private ElektricnoVozilo voziloZaIzmenu;

    public DodajElektricnoVoziloController(DodajElektricnoVoziloForma forma) {
        this.forma = forma;
        addActionListeners();
    }

    private void addActionListeners() {
        forma.dodajAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                String naziv = forma.getjTextFieldNaziv().getText().trim();
                KategorijaVozila k = (KategorijaVozila) forma.getjComboBoxKategorija().getSelectedItem();

                int cena;
                try{
                    cena = Integer.parseInt(forma.getjTextFieldCena().getText().trim());
                }catch(NumberFormatException ex){
                    JOptionPane.showMessageDialog(forma, "GRESKA PRILIKOM UNOSA CENE", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                double snagaUKW;
                try{
                    snagaUKW = Double.parseDouble(forma.getjTextFieldSnagaUKW().getText().trim());
                }catch(NumberFormatException ex){
                    JOptionPane.showMessageDialog(forma, "GRESKA PRILIKOM UNOSA SNAGE", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                int kapacitetBaterije;
                try{
                    kapacitetBaterije = Integer.parseInt(forma.getjTextFieldKapacitetBaterije().getText().trim());
                }catch(NumberFormatException ex){
                    JOptionPane.showMessageDialog(forma, "GRESKA PRILIKOM UNOSA KAPACITETA BATERIJE", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                StatusVozila status = (StatusVozila) forma.getjComboBoxStatus().getSelectedItem();
                
                ElektricnoVozilo vozilo = new ElektricnoVozilo(-1, naziv, k, cena, snagaUKW, kapacitetBaterije, status);
                
                try{

                    komunikacija.Komunikacija.getInstance().dodajElektricnoVozilo(vozilo);
                    JOptionPane.showMessageDialog(forma, "SISTEM JE ZAPAMTIO ELEKTRICNO VOZILO", "USPEH", JOptionPane.INFORMATION_MESSAGE);
                    //cordinator.Cordinator.getInstance().osveziFormuPrikazElektricnihVozila();
                    forma.dispose();
                }catch(Exception ex){
                    JOptionPane.showMessageDialog(forma, ex.getMessage() + "uso sam ovde", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
        });
        forma.izmeniAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                String naziv = forma.getjTextFieldNaziv().getText().trim();
                KategorijaVozila k = (KategorijaVozila) forma.getjComboBoxKategorija().getSelectedItem();

                int cena;
                try{
                    cena = Integer.parseInt(forma.getjTextFieldCena().getText().trim());
                }catch(NumberFormatException ex){
                    JOptionPane.showMessageDialog(forma, "GRESKA PRILIKOM UNOSA CENE", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                double snagaUKW;
                try{
                    snagaUKW = Double.parseDouble(forma.getjTextFieldSnagaUKW().getText().trim());
                }catch(NumberFormatException ex){
                    JOptionPane.showMessageDialog(forma, "GRESKA PRILIKOM UNOSA SNAGE", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                int kapacitetBaterije;
                try{
                    kapacitetBaterije = Integer.parseInt(forma.getjTextFieldKapacitetBaterije().getText().trim());
                }catch(NumberFormatException ex){
                    JOptionPane.showMessageDialog(forma, "GRESKA PRILIKOM UNOSA KAPACITETA BATERIJE", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                StatusVozila status = (StatusVozila) forma.getjComboBoxStatus().getSelectedItem();
                
                ElektricnoVozilo vozilo = new ElektricnoVozilo(voziloZaIzmenu.getIdVozila(), naziv, k, cena, snagaUKW, kapacitetBaterije, status);
                
                try{
                    komunikacija.Komunikacija.getInstance().izmeniElektricnoVozilo(vozilo);
                    JOptionPane.showMessageDialog(forma, "SISTEM JE USPEO DA ZAPAMTI ELEKTRICNO VOZILO", "USPEH", JOptionPane.INFORMATION_MESSAGE);
                    cordinator.Cordinator.getInstance().osveziFormuPrikazElektricnihVozila();
                    forma.dispose();
                }catch(Exception ex){
                    JOptionPane.showMessageDialog(forma, ex.getMessage(), "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
        });
         
        
    }

    public void prikaziFormu(FormaMod mod) {
        switch (mod) {
            case DODAJ:
                forma.getjButtonIzmeni().setVisible(false);
                forma.getjComboBoxStatus().setSelectedItem(StatusVozila.slobodno);
                forma.getjComboBoxStatus().setEnabled(false);
                break;
            case IZMENI:
                forma.setTitle("Izmeni elektricno vozilo");
                forma.setjLabelIme("IZMENI VOZILO");
                voziloZaIzmenu = (ElektricnoVozilo) cordinator.Cordinator.getInstance().vratiParametar("elektricno vozilo");
                pripremiFormu();
                break;
            default:
                throw new AssertionError();
        }
        
        forma.setVisible(true);
    }    
    
    public void pripremiFormu(){
        forma.getjButtonDodaj().setVisible(false);
        forma.getjTextFieldNaziv().setText(voziloZaIzmenu.getNaziv());
        forma.getjTextFieldCena().setText((int)voziloZaIzmenu.getCena() + "");
        forma.getjTextFieldKapacitetBaterije().setText((int)voziloZaIzmenu.getKapacitetBaterije() + "");
        forma.getjComboBoxStatus().setSelectedItem(voziloZaIzmenu.getStatus());
        forma.getjComboBoxKategorija().setSelectedItem(voziloZaIzmenu.getKategorija());
        forma.getjTextFieldSnagaUKW().setText(voziloZaIzmenu.getSnagaUKW() + "");
    }
}
