/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import model.Mesto;
import view.DodajMestoForma;
import view.FormaMod;

/**
 *
 * @author lukak
 */
public class DodajMestoController {
    
    private DodajMestoForma forma;
    private Mesto mestoZaIzmenu;

    public DodajMestoController(DodajMestoForma forma) {
        this.forma = forma;
        addActionListeners();
    }

    private void addActionListeners() {
        forma.dodajAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String naziv = forma.getjTextFieldNaziv().getText().trim();
                String postanskiBroj = forma.getjTextFieldPostanskiBroj().getText().trim();
                
                Mesto mesto = new Mesto(-1,naziv,postanskiBroj);
                
                try {
                    komunikacija.Komunikacija.getInstance().dodajMesto(mesto);
                    JOptionPane.showMessageDialog(forma, "SISTEM JE ZAPAMTIO MESTO", "USPEH", JOptionPane.INFORMATION_MESSAGE);
                    forma.dispose();
                    
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(forma, ex.getMessage(), "GRESKA", JOptionPane.ERROR_MESSAGE);
                }
            }
        });
        
        forma.izmeniAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String naziv = forma.getjTextFieldNaziv().getText().trim();
                String postanskiBroj = forma.getjTextFieldPostanskiBroj().getText().trim();
                
                Mesto mesto = new Mesto(mestoZaIzmenu.getIdMesto(),naziv,postanskiBroj);
                try{
                    komunikacija.Komunikacija.getInstance().azurirajMesto(mesto);
                    JOptionPane.showMessageDialog(forma, "SISTEM JE USPEO DA SACUVA MESTO", "USPEH", JOptionPane.INFORMATION_MESSAGE);
                    cordinator.Cordinator.getInstance().osveziFormuPrikaziMesa();
                    forma.dispose();
                }catch(Exception ex){
                    JOptionPane.showMessageDialog(forma, ex.getMessage(), "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
            }
        });
    }
    
    public void prikaziFormu(FormaMod mod){
        
        switch (mod) {
            case DODAJ: 
                forma.getjButtonIzmeni().setVisible(false);
                break;
            case IZMENI:
                forma.setTitle("Izmeni mesto");
                forma.setjLabelIme("IZMENI MESTO");
                forma.getjButtonDodaj().setVisible(false);
                pripremiFormu();
                break;
            default:
                throw new AssertionError();
        }
            forma.setVisible(true);

    }

    private void pripremiFormu() {
        mestoZaIzmenu = (Mesto) cordinator.Cordinator.getInstance().vratiParametar("mesto");
        
        forma.getjTextFieldNaziv().setText(mestoZaIzmenu.getNaziv());
        forma.getjTextFieldPostanskiBroj().setText(mestoZaIzmenu.getPostanskiBroj());
        
    }
    
}
