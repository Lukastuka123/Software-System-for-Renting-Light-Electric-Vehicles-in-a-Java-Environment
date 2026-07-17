/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;
import model.Mesto;
import model.PoslovniPartner;
import view.PrikazPoslovnihPartneraForma;
import view.modelTabele.ModelTabelePoslovniPartner;

/**
 *
 * @author lukak
 */
public class PrikazPoslovnihPartneraController {
    
    private final PrikazPoslovnihPartneraForma pppf;
    private boolean izmenjena = false;
    private boolean ucitanComboBox = false;

    public PrikazPoslovnihPartneraController(PrikazPoslovnihPartneraForma pppf) {
        this.pppf = pppf;
        addActionListeners();
        addMouseListeners();
    }

    public void prikaziFormu() {
        pripremiFormu();
        pppf.setVisible(true);
    }

    public void pripremiFormu() {
        List<PoslovniPartner> poslovniPartneri = komunikacija.Komunikacija.getInstance().ucitajPoslovnePartnere();
        ModelTabelePoslovniPartner mtpp = new ModelTabelePoslovniPartner(poslovniPartneri);
        pppf.getjTablePoslovniPartneri().setModel(mtpp);
        if(ucitanComboBox == false)
        popuniComboBox();
    }
    
    private void addMouseListeners(){
        pppf.odaberiPoslovnogPartneraAddMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                JOptionPane.showMessageDialog(pppf, "Sistem je nasao poslovnog partnera", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
            }
            
        });
    }

    private void addActionListeners() {
        pppf.prikazPartneraListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = pppf.getjTablePoslovniPartneri().getSelectedRow();
                
                if(red == -1){
                    JOptionPane.showMessageDialog(pppf, "MORATE SELEKTOVATI POSLOVNOG PARTNERA ZA BRISANJE", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                ModelTabelePoslovniPartner mtpp = (ModelTabelePoslovniPartner) pppf.getjTablePoslovniPartneri().getModel();
                PoslovniPartner pp = mtpp.getPoslovniPartneri().get(red);
                
                try{
                    Komunikacija.getInstance().obrisiPoslovnogPartnera(pp);
                    JOptionPane.showMessageDialog(pppf, "SISTEM JE OBRISAO POSLOVNOG PARTNERA", "USPEH", JOptionPane.INFORMATION_MESSAGE);
                    prikaziFormu();
                    return;

                }catch(Exception c){
                    JOptionPane.showMessageDialog(pppf, c.getMessage(), "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            }
            
            
            
        });
        
        pppf.azurirajAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = pppf.getjTablePoslovniPartneri().getSelectedRow();
                
                if(red == -1){
                    JOptionPane.showMessageDialog(pppf, "MORATE SELEKTOVATI POSLOVNOG PARTNERA ZA AZURIRANJE", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                ModelTabelePoslovniPartner mtpp = (ModelTabelePoslovniPartner) pppf.getjTablePoslovniPartneri().getModel();
                PoslovniPartner poslovniPartner = mtpp.getPoslovniPartneri().get(red);
                
                cordinator.Cordinator.getInstance().dodajParametar("poslovni partner", poslovniPartner);
                cordinator.Cordinator.getInstance().otvoriFormuIzmeniPoslovnogPartnera();
                
                
            }
        });
        
        pppf.pretraziAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                if(izmenjena == true){
                    izmenjena = false;
                    osveziFormu();
                }
                String ime = pppf.getjTextFieldIme().getText().trim();
                String prezime = pppf.getjTextFieldPrezime().getText().trim();
                String brojTelefona = pppf.getjTextFieldBrojTelefona().getText().trim();
                Mesto mesto = (Mesto) pppf.getjComboBoxMesta().getSelectedItem();
                
                if(ime.isEmpty() && prezime.isEmpty() && brojTelefona.isEmpty() && mesto.equals(new Mesto(-1,"",""))){
                    osveziFormu();
                    izmenjena = false;
                    return;
                }
                
                ModelTabelePoslovniPartner mtpp = (ModelTabelePoslovniPartner)pppf.getjTablePoslovniPartneri().getModel();
                mtpp.izvrsiPretragu(ime, prezime, brojTelefona, mesto);
                if(mtpp.getPoslovniPartneri().size()==0){
                    JOptionPane.showMessageDialog(pppf, "Sistem ne moze da nadje poslovnog partnera", "Greska", JOptionPane.ERROR_MESSAGE);
                    izmenjena = true;
                    return;
                }
                JOptionPane.showMessageDialog(pppf, "Sistem je nasao poslovne partnere po zadatim kriterijumima", "Uspeh", JOptionPane.INFORMATION_MESSAGE);

                izmenjena = true;
            }
            
            
        });
        
        
        pppf.ukloniFiltereAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pppf.getjTextFieldIme().setText(null);
                pppf.getjTextFieldPrezime().setText(null);
                pppf.getjTextFieldBrojTelefona().setText(null);
                pppf.getjComboBoxMesta().setSelectedItem(new Mesto(-1,"", ""));
                izmenjena = false;
                osveziFormu();
            }
        });
        
    }

    public void osveziFormu() {
        pripremiFormu();
    }

     private void popuniComboBox() {
        
        pppf.getjComboBoxMesta().removeAllItems();
        List<Mesto> mesta = komunikacija.Komunikacija.getInstance().ucitajMesta();
        
        Mesto prazno = new Mesto(-1, "","");
        pppf.getjComboBoxMesta().addItem(prazno);
        
        for (Mesto mesto : mesta) {
            //System.out.println(mesto);
            pppf.getjComboBoxMesta().addItem(mesto);
        }
        ucitanComboBox = true;
    }
    
    
    
}
