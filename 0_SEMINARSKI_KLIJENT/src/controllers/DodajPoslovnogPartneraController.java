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
import model.Mesto;
import model.PoslovniPartner;
import view.DodajPoslovnogPartneraForma;
import view.FormaMod;

/**
 *
 * @author lukak
 */
public class DodajPoslovnogPartneraController {
    
    private final DodajPoslovnogPartneraForma forma;
    private PoslovniPartner poslovniPartnerZaIzmenu;
    
    private List<Mesto> mesta = new ArrayList<>();
    
    public DodajPoslovnogPartneraController(DodajPoslovnogPartneraForma forma) {
        this.forma = forma;
        addActionListeners();
    }

    public void otvoriFormu(FormaMod mod){
        pripremiFormu(mod);
        forma.setVisible(true);
    }
    
    private void addActionListeners() {
        forma.dodajPPAddActionListeners(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                

                String ime = forma.getjTextFieldIme().getText().trim();
                String prezime = forma.getjTextFieldPrezime().getText().trim();
                String brojTelefona = forma.getjTextFieldBrojTelefona().getText().trim();
                Mesto mesto = (Mesto) forma.getjComboBoxMesta().getSelectedItem();
                
                //vidi za ovaj 1 za id
                PoslovniPartner partner = new PoslovniPartner(-1,ime,prezime,brojTelefona,mesto);
                try{
                    komunikacija.Komunikacija.getInstance().dodajPoslovnogPartnera(partner);
                    JOptionPane.showMessageDialog(forma, "SISTEM JE ZAPAMTIO POSLOVNOG PARTNERA", "USPEH", JOptionPane.INFORMATION_MESSAGE);

                    forma.dispose();
                }catch(Exception ex){
                    JOptionPane.showMessageDialog(forma, ex.getMessage(), "GRESKA", JOptionPane.ERROR_MESSAGE);

                    System.out.println(ex.getMessage());
                }
            }
        });
        
        forma.izmeniPPAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                String ime = forma.getjTextFieldIme().getText().trim();
                String prezime = forma.getjTextFieldPrezime().getText().trim();
                String brojTelefona = forma.getjTextFieldBrojTelefona().getText().trim();
                Mesto mesto = (Mesto) forma.getjComboBoxMesta().getSelectedItem();
                int id = poslovniPartnerZaIzmenu.getIdPoslovniPartner();
                
                PoslovniPartner noviPartner = new PoslovniPartner(id, ime, prezime, brojTelefona, mesto);
                
                try{
                    komunikacija.Komunikacija.getInstance().azurirajPoslovnogPartnera(noviPartner);
                    JOptionPane.showMessageDialog(forma, "SISTEM JE ZAPAMTIO POSLOVNOG PARTNERA", "USPEH", JOptionPane.INFORMATION_MESSAGE);
                    cordinator.Cordinator.getInstance().osveziFormu();
                    forma.dispose();
                }catch(Exception exe){
                    JOptionPane.showMessageDialog(forma, exe.getMessage(), "GRESKA", JOptionPane.INFORMATION_MESSAGE);
                    
                }
                
            }
        });
    }

    private void popuniComboBox() {
        
        forma.getjComboBoxMesta().removeAllItems();
        mesta = komunikacija.Komunikacija.getInstance().ucitajMesta();
        for (Mesto mesto : mesta) {
            System.out.println(mesto);
            forma.getjComboBoxMesta().addItem(mesto);
        }
    }

    private void pripremiFormu(FormaMod mod) {
        switch (mod) {
            case DODAJ:
                popuniComboBox();
                forma.getjButtonIzmeni().setVisible(false);
                break;
            case IZMENI:
                forma.setTitle("Izmeni poslovnog partnera");
                forma.setjLabelIme("IZMENI POSLOVNOG PARTNERA");
                forma.getjButtonDodaj().setVisible(false);
                popuniFormu();
                break;
            default:
                throw new AssertionError();
        }
    }

    private void popuniFormu() {
        
        popuniComboBox();
        
        poslovniPartnerZaIzmenu = (PoslovniPartner) cordinator.Cordinator.getInstance().vratiParametar("poslovni partner");
        
        forma.getjTextFieldIme().setText(poslovniPartnerZaIzmenu.getIme());
        forma.getjTextFieldPrezime().setText(poslovniPartnerZaIzmenu.getPrezime());
        forma.getjTextFieldBrojTelefona().setText(poslovniPartnerZaIzmenu.getBrojTelefona());
        System.out.println(poslovniPartnerZaIzmenu.getMesto());
        forma.getjComboBoxMesta().setSelectedItem(poslovniPartnerZaIzmenu.getMesto());
    }
    
    
   
    
}
