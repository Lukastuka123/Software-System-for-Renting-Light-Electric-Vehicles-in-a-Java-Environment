/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view.modelTabele;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.Iznajmljivanje;

/**
 *
 * @author lukak
 */
public class ModelTabeleIznejmljivanje extends AbstractTableModel {
    
    private List<Iznajmljivanje> iznajmljivanja = new ArrayList<>();
    private String[] kolone = {"ID","DATUM","UKUPAN IZNOS","ZAPOSLENI","POSLOVNI PARTNER"};

    public ModelTabeleIznejmljivanje( List<Iznajmljivanje> iznajmljivanja){
        this.iznajmljivanja = iznajmljivanja;
    }
    
    @Override
    public int getRowCount() {
        return iznajmljivanja.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Iznajmljivanje iznajmljivanje = iznajmljivanja.get(rowIndex);
        
        switch (columnIndex) {
            case 0: return iznajmljivanje.getIdIznajmljivanje();
            case 1: return iznajmljivanje.getDatumIznajmljivanja();
            case 2: return iznajmljivanje.getUkupanIznos();
            case 3: return iznajmljivanje.getZaposleni();
            case 4: return iznajmljivanje.getPoslovniPartner();
            default: return "N/A";
                
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    public List<Iznajmljivanje> getIznajmljivanja() {
        return iznajmljivanja;
    }
    
}
