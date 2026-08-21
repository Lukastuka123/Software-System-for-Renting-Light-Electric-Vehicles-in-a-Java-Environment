/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.iznajmljivanje;

import java.util.ArrayList;
import java.util.List;
import model.Iznajmljivanje;
import model.StavkaIznajmljivanja;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author lukak
 */
public class UcitajStavkeIznajmljivanjaOperacija extends ApstraktnaGenerickaOperacija {
    
    private List<StavkaIznajmljivanja> stavke = new ArrayList<>();
    @Override
    protected void preduslovi(Object objekat) throws Exception {
        //throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljic) throws Exception {
        stavke = broker.getAll(new StavkaIznajmljivanja(), " join elektricnovozilo on stavkaiznajmljivanja.vozilo = elektricnovozilo.idVozila "
                + " join iznajmljivanje on(stavkaiznajmljivanja.iznajmljivanje = iznajmljivanje.idIznajmljivanje) JOIN zaposleni ON(iznajmljivanje.zaposleni = zaposleni.idZaposleni)" + 
                " where iznajmljivanje = " + kljic );
        System.out.println("da");
        System.out.println(stavke.size());
    }

    public List<StavkaIznajmljivanja> getStavke() {
        return stavke;
    }
 
    
}
