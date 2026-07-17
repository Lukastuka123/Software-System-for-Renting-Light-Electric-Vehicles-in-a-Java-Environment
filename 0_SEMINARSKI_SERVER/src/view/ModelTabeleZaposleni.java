/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.PoslovniPartner;
import model.Zaposleni;

/**
 *
 * @author lukak
 */
public class ModelTabeleZaposleni extends AbstractTableModel {

    private List<Zaposleni> zaposleni = new ArrayList<>();
    private String[] kolone = {"ID","IME","PREZIME","KORISNICKO IME"};
    
    public ModelTabeleZaposleni(List<Zaposleni> zaposleni){
        this.zaposleni = zaposleni;
    }
    
    @Override
    public int getRowCount() {
        return zaposleni.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Zaposleni zaposlen = zaposleni.get(rowIndex);
        
        switch (columnIndex) {
            case 0:
                return zaposlen.getIdZaposleni();
            case 1:
                return zaposlen.getIme();
            case 2:
                return zaposlen.getPrezime();
            case 3:
                return zaposlen.getKorisnickoIme();
            default:
                return "N/A";
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    public List<Zaposleni> getZaposleni() {
        return zaposleni;
    }
    
    
    
}
