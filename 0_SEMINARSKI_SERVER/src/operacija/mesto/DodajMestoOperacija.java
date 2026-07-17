/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package operacija.mesto;

import model.Mesto;
import operacija.ApstraktnaGenerickaOperacija;
import repository.Repository;
import repository.db.DbRepository;
import repository.db.impl.DbRepositoryGeneric;

/**
 *
 * @author lukak
 */
public class DodajMestoOperacija  {

    protected final Repository broker= new DbRepositoryGeneric();;
    
    public final void izvrsi(Object objekat, String kljuc) throws Exception{
        
        try{
            preduslovi(objekat);
            zapocniTransakciju();
            izvrsiOperaciju(objekat, kljuc);
            potvrdiTransakciju();
        }catch(Exception e){
            ponistiTransakciju();
            throw e;
        }finally{
           //ugasiKonekciju();
        }
        
        
    }
    private void zapocniTransakciju() throws Exception{
        ((DbRepository)broker).connect();
        
    }
    private void potvrdiTransakciju() throws Exception{
        ((DbRepository)broker).commit();
    }
    private void ponistiTransakciju() throws Exception{
        ((DbRepository)broker).rollback();

    }
    private void ugasiKonekciju() throws Exception{
        ((DbRepository)broker).disconnect();
    }
    
    protected void preduslovi(Object objekat) throws Exception {
        Mesto mesto = (Mesto)objekat;
        
        if(mesto.getNaziv() == null || mesto.getNaziv().isEmpty())
            throw new Exception("GRESKA, UNOS ZA NAZIV NEISPRAVAN");
        if(mesto.getPostanskiBroj() == null || mesto.getPostanskiBroj().isEmpty())
            throw new Exception("GRESKA, UNOS ZA POSTANSKI BROJ NEISPRAVAN");
        
        try{
            long a = Long.parseLong(mesto.getPostanskiBroj());
        }catch(NumberFormatException ex){
            throw new Exception("GRESKA, UNOS ZA POSTANSKI BROJ NEISPRAVAN");
        }

    }
    

    
    protected void izvrsiOperaciju(Object objekat, String kljic) throws Exception {
        
        broker.add((Mesto)objekat);
    }
    
}
