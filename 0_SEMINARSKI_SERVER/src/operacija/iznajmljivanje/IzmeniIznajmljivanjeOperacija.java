/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.iznajmljivanje;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import model.Iznajmljivanje;
import model.StavkaIznajmljivanja;
import operacija.ApstraktnaGenerickaOperacija;

/**
 *
 * @author lukak
 */
public class IzmeniIznajmljivanjeOperacija extends ApstraktnaGenerickaOperacija {

    @Override
    protected void preduslovi(Object objekat) throws Exception {
        
        Iznajmljivanje i = (Iznajmljivanje)objekat;
        
        
        for (StavkaIznajmljivanja stavkaIznajmljivanja : i.getStavkeIznajmljivanja()) {
            if (i.getDatumIznajmljivanja().getTime()
                    > stavkaIznajmljivanja.getDatumOd().getTime()) {
                throw new Exception("DATUM IZNAJMLJIVANJA NE SME BITI POSLE DATUMA OD UZIMANJA NEKOG VOZILA");
            }
        }

    }

    @Override
    protected void izvrsiOperaciju(Object objekat, String kljic) throws Exception {
        Iznajmljivanje iznajmljivanje = (Iznajmljivanje) objekat;

        for (StavkaIznajmljivanja stavkaIznajmljivanja : iznajmljivanje.getStavkeIznajmljivanja()) {
            System.out.println(stavkaIznajmljivanja.getIznajmljivanje());
        }
        broker.edit(iznajmljivanje);

        UcitajStavkeIznajmljivanjaOperacija ucitajStavke = new UcitajStavkeIznajmljivanjaOperacija();
        ucitajStavke.izvrsi(null, iznajmljivanje.getIdIznajmljivanje() + "");

        List<StavkaIznajmljivanja> stavkeIzBaze = ucitajStavke.getStavke();
        List<StavkaIznajmljivanja> stavkeNove = iznajmljivanje.getStavkeIznajmljivanja();

        List<Integer> redniBrojevi = new ArrayList<>();

        ObrisiStavkuiznajmljivanjaOperacija obrisiStavku = new ObrisiStavkuiznajmljivanjaOperacija();
        for (StavkaIznajmljivanja stavkaIznajmljivanja : stavkeIzBaze) {
            if (!stavkeNove.contains(stavkaIznajmljivanja)) {
                redniBrojevi.add(stavkaIznajmljivanja.getRb());
                obrisiStavku.izvrsi(stavkaIznajmljivanja, kljic);

            }
        }

        int poslednjiRb = 1;
        DodajStavkuIznajmljivanjaOperacija dodajStavku = new DodajStavkuIznajmljivanjaOperacija();
        for (StavkaIznajmljivanja stavkaIznajmljivanja : stavkeNove) {
            if (!stavkeIzBaze.contains(stavkaIznajmljivanja)) {
                if (redniBrojevi.size() != 0) {
                    stavkaIznajmljivanja.setRb(redniBrojevi.get(0));
                    redniBrojevi.remove(0);
                    dodajStavku.izvrsi(stavkaIznajmljivanja, kljic);
                    poslednjiRb = dodajStavku.getRb();
                } else {
                    if (poslednjiRb == 1) {
                        for (StavkaIznajmljivanja stavkaIznajmljivanja1 : stavkeIzBaze) {
                            if (stavkaIznajmljivanja1.getRb() > poslednjiRb) {
                                poslednjiRb = stavkaIznajmljivanja1.getRb();
                            }
                        }
                    }
                    stavkaIznajmljivanja.setRb(++poslednjiRb);
                    dodajStavku.izvrsi(stavkaIznajmljivanja, kljic);
                }
            }
        }

        System.out.println(stavkeIzBaze);

    }

}
