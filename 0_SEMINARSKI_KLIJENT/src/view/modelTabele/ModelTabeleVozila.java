/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view.modelTabele;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import javax.swing.table.AbstractTableModel;
import model.ElektricnoVozilo;
import model.KategorijaVozila;
import model.StatusVozila;
import view.Filtriranje;

/**
 *
 * @author lukak
 */
public class ModelTabeleVozila extends AbstractTableModel {

    private List<ElektricnoVozilo> vozila = new ArrayList<>();
    private String[] kolone = {"ID","NAZIV","KATEGORIJA","CENA", "SNAGA U KW","KAPACITET BATERIJE", "STATUS"};
    
    public ModelTabeleVozila(List<ElektricnoVozilo> vozila){
        this.vozila = vozila;
        
    }
    
    @Override
    public int getRowCount() {
        return vozila.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        ElektricnoVozilo vozilo = vozila.get(rowIndex);
        
        switch (columnIndex) {
            case 0: return vozilo.getIdVozila();
            case 1: return vozilo.getNaziv();
            case 2: return vozilo.getKategorija();
            case 3: return vozilo.getCena();
            case 4: return vozilo.getSnagaUKW();
            case 5: return vozilo.getKapacitetBaterije();
            case 6: return vozilo.getStatus();
            default:
                return "N/A";
        }
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }

    public List<ElektricnoVozilo> getVozila() {
        return vozila;
    }

   
}
