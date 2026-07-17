/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controllers;

import cordinator.Cordinator;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import view.LoginForma;
import komunikacija.Komunikacija;
import model.Zaposleni;

/**
 *
 * @author lukak
 */
public class LoginController {
    
    private final LoginForma lf;

    public LoginController(LoginForma lf) {
        this.lf = lf;
        addActionListeners();
    }

    private void addActionListeners() {
        lf.loginAddActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                prijava(e);
            }

            private void prijava(ActionEvent e) {
                String username = lf.getjTextFieldUsername().getText().trim();
                String password = String.copyValueOf(lf.getjPasswordFieldPassword().getPassword());
                
                Komunikacija.getInstance().konekcija();
                Zaposleni zaposleni = Komunikacija.getInstance().login(username,password);
                
                
                
                if(zaposleni == null){
                    JOptionPane.showMessageDialog(lf, "Ne moze da se otvori glavna forma i meni", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                    //Korisnicko ime i sifra nisu ispravni
                }
                
                
                if(zaposleni.getIme()==null || zaposleni.getIme().isEmpty()){
                    JOptionPane.showMessageDialog(lf, "Zaposleni je vec prijavljen", "GRESKA", JOptionPane.ERROR_MESSAGE);
                    return;
                }else{
                    Cordinator.getInstance().setUlogovani(zaposleni);
                    JOptionPane.showMessageDialog(lf, "Korisnicko ime i sifra su ispravni", "USPEH", JOptionPane.INFORMATION_MESSAGE);
                    Cordinator.getInstance().otvoriGlavnuFormu();
                    lf.dispose();
                }
            }
        });
    }

    public void prikaziFormu() {
        lf.setVisible(true);
    }
    
    
    
}
