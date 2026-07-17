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

/**
 *
 * @author lukak
 */
public class ModelTabeleMesto extends AbstractTableModel {

    private List<Mesto> mesta = new ArrayList<>();
    private String[] kolone = {"ID", "NAZIV", "POSTANSKI BROJ" };

    public ModelTabeleMesto(List<Mesto> mesta) {
        this.mesta = mesta;
    }

    @Override
    public int getRowCount() {
        return mesta.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        
        Mesto mesto = mesta.get(rowIndex);
        
        switch (columnIndex) {
            case 0: return mesto.getIdMesto();
            case 1: return mesto.getNaziv();
            case 2: return mesto.getPostanskiBroj();
            default: return "N/A";
                
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    public List<Mesto> getMesta() {
        return mesta;
    }
    
    public void filtriraj(String naziv, String postanskiBroj){
        
        List<Mesto> filtriranaLista = mesta.stream()
                .filter(m -> (naziv == null || naziv.isEmpty() || m.getNaziv().toLowerCase().contains(naziv.toLowerCase())))
                .filter(m -> (postanskiBroj == null || postanskiBroj.isEmpty() || m.getPostanskiBroj().toLowerCase().contains(postanskiBroj.toLowerCase())))
                .collect(Collectors.toList());
        mesta = filtriranaLista;
        fireTableDataChanged();
    }
    
}
