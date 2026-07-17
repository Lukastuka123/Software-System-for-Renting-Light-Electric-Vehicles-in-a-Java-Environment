/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cordinator;

import controllers.DodajElektricnoVoziloController;
import controllers.DodajIznajmljivanjeController;
import controllers.DodajMestoController;
import controllers.DodajPoslovnogPartneraController;
import controllers.GlavnaFormaController;
import controllers.LoginController;
import controllers.PrikazElektricnihVozilaController;
import controllers.PrikazIznajmljivanjaController;
import controllers.PrikazMestaController;
import controllers.PrikazPoslovnihPartneraController;
import java.util.HashMap;
import java.util.Map;
import model.Zaposleni;
import view.DodajElektricnoVoziloForma;
import view.DodajIznajmljivanjeForma;
import view.DodajMestoForma;
import view.DodajPoslovnogPartneraForma;
import view.FormaMod;
import view.GlavnaForma;
import view.LoginForma;
import view.PrikazElektricnihVozilaForma;
import view.PrikazIznajmljivanjaForma;
import view.PrikazMestaForma;
import view.PrikazPoslovnihPartneraForma;

/**
 *
 * @author lukak
 */
public class Cordinator {
    
    private static Cordinator instance;
    private Zaposleni ulogovani;
    
    
    private LoginController loginController;
    private GlavnaFormaController glavnaFormaController;
    private PrikazPoslovnihPartneraController prikazPoslovnihPartneraController;
    private DodajPoslovnogPartneraController dodajPoslovnogPartneraController;
    private PrikazMestaController prikazMestaController;
    private DodajMestoController dodajMestoController;
    private PrikazElektricnihVozilaController prikazElektricnihVozilaController;
    private DodajElektricnoVoziloController dodajElektricnoVoziloController;
    private PrikazIznajmljivanjaController prikazIznajmljivanjaController;
    private DodajIznajmljivanjeController dodajIznajmljivanjeController;
    
    private Map<String, Object> parametri;
    
    public static Cordinator getInstance(){
        if(instance == null)
            instance = new Cordinator();
        return instance;
    }

    private Cordinator() {
        parametri = new HashMap<>();
    }

    public void setUlogovani(Zaposleni ulogovani) {
        this.ulogovani = ulogovani;
    }

    public Zaposleni getUlogovani() {
        return ulogovani;
    }

    
    public void otvoriLoginFormu() {
        loginController = new LoginController(new LoginForma());
        loginController.prikaziFormu();
    }

    public void otvoriGlavnuFormu() {
        glavnaFormaController = new GlavnaFormaController(new GlavnaForma());
        glavnaFormaController.otvoriFormu();
        
    }

    public void otvoriFormuPrikazPoslovnihPartnera() {
        prikazPoslovnihPartneraController = new PrikazPoslovnihPartneraController(new PrikazPoslovnihPartneraForma());
        prikazPoslovnihPartneraController.prikaziFormu();
    }

    public void otvoriFormuDodajPoslovnogPartnera() {
        dodajPoslovnogPartneraController = new DodajPoslovnogPartneraController(new DodajPoslovnogPartneraForma(null, false));
        dodajPoslovnogPartneraController.otvoriFormu(FormaMod.DODAJ);
        
    }

    public void dodajParametar(String key, Object value){
        parametri.put(key, value);
    }
    
    public Object vratiParametar(String key){
        return parametri.get(key);
    }

    public void otvoriFormuIzmeniPoslovnogPartnera() {
        dodajPoslovnogPartneraController = new DodajPoslovnogPartneraController(new DodajPoslovnogPartneraForma(null, false));
        dodajPoslovnogPartneraController.otvoriFormu(FormaMod.IZMENI);
    }

    public void osveziFormu() {
        prikazPoslovnihPartneraController.osveziFormu();
    }

    public void otvoriFormuPrikazMesta() {
        prikazMestaController = new PrikazMestaController(new PrikazMestaForma(null, false));
        prikazMestaController.otvoriFormu();
    }
    
    public void otvoriFormuDodajMesto(){
        dodajMestoController = new DodajMestoController(new DodajMestoForma(null, false));
        dodajMestoController.prikaziFormu(FormaMod.DODAJ);
    }

    public void otvoriFormuIzmeniMesto() {
        dodajMestoController = new DodajMestoController(new DodajMestoForma(null, false));
        dodajMestoController.prikaziFormu(FormaMod.IZMENI);
    }
    
    public void osveziFormuPrikaziMesa(){
        prikazMestaController.otvoriFormu();
    }
    
    public void otvoriFormuPrikazElektricnihVozila(){
        prikazElektricnihVozilaController = new PrikazElektricnihVozilaController(new PrikazElektricnihVozilaForma(null, false));
        prikazElektricnihVozilaController.prikaziFormu();
    }

    public void otvoriFormuDodajElektricnoVozilo() {
        dodajElektricnoVoziloController = new DodajElektricnoVoziloController(new DodajElektricnoVoziloForma(null, false));
        dodajElektricnoVoziloController.prikaziFormu(FormaMod.DODAJ);
    }

    public void otvoriFormuAzurirajElektricnoVozilo() {
        dodajElektricnoVoziloController = new DodajElektricnoVoziloController(new DodajElektricnoVoziloForma(null, false));
        dodajElektricnoVoziloController.prikaziFormu(FormaMod.IZMENI);
    }

    public void osveziFormuPrikazElektricnihVozila() {
        prikazElektricnihVozilaController.prikaziFormu();
    }
    
    public void otvoriFormuPrikazIznajmljivanja(){
        prikazIznajmljivanjaController = new PrikazIznajmljivanjaController(new PrikazIznajmljivanjaForma(null, false));
        prikazIznajmljivanjaController.pripremiFormu();
    }
    
    public void otvoriFormuDodajIznajmljivanje(){
        dodajIznajmljivanjeController = new DodajIznajmljivanjeController(new DodajIznajmljivanjeForma(null, false));
        dodajIznajmljivanjeController.prikaziFormu(FormaMod.DODAJ);
    }
    
    public void osveziGlavnuFormu(){
        glavnaFormaController.otvoriFormu();
    }

    public void otvoriFormuAzurirajIznajmljivanje() {
        dodajIznajmljivanjeController = new DodajIznajmljivanjeController(new DodajIznajmljivanjeForma(null, false));
        dodajIznajmljivanjeController.prikaziFormu(FormaMod.IZMENI);
    }
}
