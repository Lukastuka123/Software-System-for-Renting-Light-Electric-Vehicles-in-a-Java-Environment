/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view.modelTabele;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;
import model.StavkaIznajmljivanja;

/**
 *
 * @author lukak
 */
public class ModelTabeleStavkaIznajmljivanja extends AbstractTableModel {
    
    private List<StavkaIznajmljivanja> stavkeIznajmljivanja = new ArrayList<>();
    private String[] kolone = { "DATUM OD", "DATUM DO", "CENA", "VOZILO"};
    private SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy");

    
    public ModelTabeleStavkaIznajmljivanja(List<StavkaIznajmljivanja> stavkeIznajmljivanja){
        this.stavkeIznajmljivanja = stavkeIznajmljivanja;
    }
    
    @Override
    public int getRowCount() {
        return stavkeIznajmljivanja.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        StavkaIznajmljivanja stavka = stavkeIznajmljivanja.get(rowIndex);
        
        switch (columnIndex) {
            case 0: return sdf.format(stavka.getDatumOd());
            case 1: return sdf.format(stavka.getDatumDo());
            case 2: return stavka.getCena();
            case 3: return stavka.getVozilo();
            default: return "N/A";
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }
    
    
    
    public List<StavkaIznajmljivanja> getStavkeIznajmljivanja() {
        return stavkeIznajmljivanja;
    }
    
    
}
