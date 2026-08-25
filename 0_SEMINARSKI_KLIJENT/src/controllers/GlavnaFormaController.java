/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import cordinator.Cordinator;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import model.ElektricnoVozilo;
import model.StatusVozila;
import model.StavkaIznajmljivanja;
import model.Zaposleni;
import view.GlavnaForma;
import view.modelTabele.ModelTabeleVozila;

/**
 *
 * @author lukak
 */
public class GlavnaFormaController {
    
    private final GlavnaForma gf;
    private List<ElektricnoVozilo> izdataVozila = new ArrayList<>();
    private List<StavkaIznajmljivanja> stavke = new ArrayList<>();
    private List<ElektricnoVozilo> servisVozila = new ArrayList<>();

    public GlavnaFormaController(GlavnaForma gf) {
        this.gf = gf;
        addActionListeners();
    }

    private void addActionListeners() {
        gf.vratiAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = gf.getjTableIzdata().getSelectedRow();
                if(red == -1){
                    JOptionPane.showMessageDialog(gf, "SELEKTUJETE VOZILO ZA VRACANJE", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                ModelTabeleVozila model = (ModelTabeleVozila) gf.getjTableIzdata().getModel();
                ElektricnoVozilo vozilo = model.getVozila().get(red);
                vozilo.setStatus(StatusVozila.slobodno);
                try{
                    komunikacija.Komunikacija.getInstance().izmeniElektricnoVozilo(vozilo);
                    JOptionPane.showMessageDialog(gf, "VOZILO JE USPESNO VRACENO", "USPEH", JOptionPane.INFORMATION_MESSAGE);
                    otvoriFormu();
                }catch(Exception ex){
                    JOptionPane.showMessageDialog(gf, ex.getMessage(), "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
        });
        
        gf.preuzmiAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = gf.getjTableServis().getSelectedRow();
                if(red == -1){
                    JOptionPane.showMessageDialog(gf, "SELEKTUJETE VOZILO ZA PREUZIMANJE", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                ModelTabeleVozila model = (ModelTabeleVozila) gf.getjTableServis().getModel();
                ElektricnoVozilo vozilo = model.getVozila().get(red);
                vozilo.setStatus(StatusVozila.slobodno);
                try{
                    System.out.println("uso u try");
                    komunikacija.Komunikacija.getInstance().izmeniElektricnoVozilo(vozilo);
                    JOptionPane.showMessageDialog(gf, "VOZILO JE USPESNO PREUZETO", "USPEH", JOptionPane.INFORMATION_MESSAGE);
                    otvoriFormu();
                }catch(Exception ex){
                    JOptionPane.showMessageDialog(gf, ex.getMessage(), "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
        });
        
        gf.osveziFormuAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pripremiFormu();
            }
        });
    }

    public void otvoriFormu() {
        Zaposleni ulogovani = Cordinator.getInstance().getUlogovani();
        pripremiFormu();
        gf.setVisible(true);
        gf.getjLabelKorisnik().setText(ulogovani.getKorisnickoIme().toUpperCase());
    }

    public GlavnaForma getGf() {
        return gf;
    }

    private void pripremiFormu() {
        izdataVozila = komunikacija.Komunikacija.getInstance().ucitajElektricnaVozila();
        izdataVozila.removeIf(ev -> ev.getStatus() != StatusVozila.izdato);

        servisVozila = komunikacija.Komunikacija.getInstance().ucitajElektricnaVozila();
        servisVozila.removeIf(ev -> ev.getStatus() != StatusVozila.servis);
        
        ModelTabeleVozila modelIzdatih = new ModelTabeleVozila(izdataVozila);
        gf.getjTableIzdata().setModel(modelIzdatih);
        
        ModelTabeleVozila modelServis = new ModelTabeleVozila(servisVozila);
        gf.getjTableServis().setModel(modelServis);
        
        gf.getjTableIzdata().getColumnModel().getColumn(0).setMaxWidth(50);
        gf.getjTableIzdata().getColumnModel().getColumn(0).setMinWidth(50);

        gf.getjTableServis().getColumnModel().getColumn(0).setMaxWidth(50);
        gf.getjTableServis().getColumnModel().getColumn(0).setMinWidth(50);
    }
    
    
    
}
