/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view.modelTabele;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import javax.swing.table.AbstractTableModel;
import model.Mesto;
import model.PoslovniPartner;

/**
 *
 * @author lukak
 */
public class ModelTabelePoslovniPartner extends AbstractTableModel {

    private List<PoslovniPartner> poslovniPartneri = new ArrayList<>();
    private List<PoslovniPartner> novi = new ArrayList<>();
    
    private String[] kolone = {"ID","IME","PREZIME","BROJ TELEFONA","MESTO"};
    
    public ModelTabelePoslovniPartner(List<PoslovniPartner> poslovniPartneri){
        this.poslovniPartneri = poslovniPartneri;
        novi = poslovniPartneri;
    }
    @Override
    public int getRowCount() {
        return poslovniPartneri.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        PoslovniPartner poslovniPartner = poslovniPartneri.get(rowIndex);
        
        switch (columnIndex) {
            case 0:
                return poslovniPartner.getIdPoslovniPartner();
            case 1:
                return poslovniPartner.getIme();
            case 2:
                return poslovniPartner.getPrezime();
            case 3:
                return poslovniPartner.getBrojTelefona();
            case 4:
                return poslovniPartner.getMesto();
            default:
                return "N/A";
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    public List<PoslovniPartner> getPoslovniPartneri() {
        return poslovniPartneri;
    }

    public void izvrsiPretragu(String ime, String prezime, String brojTelefona, Mesto mesto) {
        
        
        List<PoslovniPartner> filtriranaLista = poslovniPartneri.stream()
                .filter(p -> (ime == null || ime.isEmpty() || p.getIme().toLowerCase().contains(ime.toLowerCase())))
                .filter(p -> (prezime == null || prezime.isEmpty() || p.getPrezime().toLowerCase().contains(prezime.toLowerCase())))
                .filter(p -> (brojTelefona == null || brojTelefona.isEmpty() || p.getBrojTelefona().contains(brojTelefona)))
                .filter(p -> (p.getMesto().equals(mesto) || mesto.equals(new Mesto(-1, "", ""))))
                .collect(Collectors.toList());
        this.poslovniPartneri = filtriranaLista;
        
        
        fireTableDataChanged();
    }
    
    
}
