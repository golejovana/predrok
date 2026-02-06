/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.ArrayList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author golej
 */
public class ModelTabeleKorisnici extends AbstractTableModel {

    private List<Korisnik> lista=new ArrayList<>();
    private String[] kolone={"korisnik", "ulogovan"};
    
    public ModelTabeleKorisnici(List<Korisnik> korisnici) {
        this.lista=korisnici;
    }
    
    @Override
    public int getRowCount() {
        return lista.size();
    }

    @Override
    public int getColumnCount() {
        return kolone.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Korisnik k=lista.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return k.getKorisnickoIme();
            case 1:
                if(k.isUlogovan()){
                    return "da";
                }else{
                    return "ne";
                }
            default:
                return "nA";
        }
        
    }

    @Override
    public String getColumnName(int column) {
        return kolone[column];
    }
    
    
}
