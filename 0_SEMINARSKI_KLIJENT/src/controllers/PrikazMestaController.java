/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import cordinator.Cordinator;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import komunikacija.Komunikacija;
import model.Mesto;
import view.FormaMod;
import view.PrikazMestaForma;
import view.modelTabele.ModelTabeleMesto;
/**
 *
 * @author lukak
 */
public class PrikazMestaController {
    
    private final PrikazMestaForma pmf;
    private boolean filtrirana = false;
    
    public PrikazMestaController(PrikazMestaForma pmf) {
        this.pmf = pmf;
        addActionListeners();
    }

    private void addActionListeners() {
        pmf.obrisiAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int selektovaniRed = pmf.getjTableMesta().getSelectedRow();
                
                if(selektovaniRed == -1){
                    JOptionPane.showMessageDialog(pmf, "MORATE SELEKTOVATI MESTO ZA BRISANJE", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                ModelTabeleMesto model = (ModelTabeleMesto) pmf.getjTableMesta().getModel();
                Mesto mesto = model.getMesta().get(selektovaniRed);
                
                try {
                    komunikacija.Komunikacija.getInstance().obrisiMesto(mesto);
                    JOptionPane.showMessageDialog(pmf, "SISTEM JE IZBRISAO MESTO", "USPEH", JOptionPane.INFORMATION_MESSAGE);
                    pripremiFormu();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(pmf, ex.getMessage(), "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return ;
                }
                
            }
        });
        
        pmf.azurirajAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int red = pmf.getjTableMesta().getSelectedRow();
                
                if(red == -1){
                    JOptionPane.showMessageDialog(pmf, "NISTE SELEKTOVALI MESTO ZA IZMENU", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }
                
                ModelTabeleMesto mtm = (ModelTabeleMesto) pmf.getjTableMesta().getModel();
                Mesto mesto = mtm.getMesta().get(red);
                
                
                cordinator.Cordinator.getInstance().dodajParametar("mesto", mesto);
                Cordinator.getInstance().otvoriFormuIzmeniMesto();
               
                
            }
        });
        
        pmf.pretraziAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                
                if(filtrirana){
                    otvoriFormu();
                    filtrirana = false;
                    
                }
                
                String naziv = pmf.getjTextFieldNaziv().getText();
                String postanskiBroj = pmf.getjTextFieldPostanskiBroj().getText();
                
                ModelTabeleMesto mtm = (ModelTabeleMesto) pmf.getjTableMesta().getModel();
                mtm.filtriraj(naziv, postanskiBroj);
                filtrirana = true;

            }
        });
        
        pmf.ukloniFilterAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                pmf.getjTextFieldNaziv().setText("");
                pmf.getjTextFieldPostanskiBroj().setText("");
                otvoriFormu();
            }
        });
        
    }

    public void otvoriFormu() {
        pripremiFormu();
    }

    private void pripremiFormu() {
        List<Mesto> mesta = komunikacija.Komunikacija.getInstance().ucitajMesta();
        ModelTabeleMesto mtm = new ModelTabeleMesto(mesta);
        pmf.getjTableMesta().setModel(mtm);
        pmf.setVisible(true);
    }
    
   
    
}
