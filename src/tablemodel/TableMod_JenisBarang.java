/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package tablemodel;

import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.AbstractTableModel;
import model.model_jenisbarang;
/**
 *
 * @author user
 */
public class TableMod_JenisBarang extends AbstractTableModel{
    private List<model_jenisbarang> list = new ArrayList();
    
    public void tambahData(model_jenisbarang mod_jenbar){
        list.add(mod_jenbar);
        fireTableRowsInserted(list.size() - 1, list.size() - 1);
        JOptionPane.showMessageDialog(null, "Data berhasil ditambahkan");
    }
    
    public void perbaruiData(int row, model_jenisbarang mod_jenbar){
    list.set(row, mod_jenbar); // Pakai SET, bukan ADD
    fireTableDataChanged();
    JOptionPane.showMessageDialog(null, "Data berhasil diperbarui");
    }
    
    public void hapusData(int index){
        list.remove(index);
        fireTableRowsDeleted(index, index);
        JOptionPane.showMessageDialog(null, "Data berhasil dihapus");
    }
    
    public void clear(){
        list.clear();
        fireTableDataChanged();
    }
    
    public void setData(List<model_jenisbarang> list){
        clear();
        this.list.addAll(list);
        fireTableDataChanged();
    }
    
    public void setData(int index, model_jenisbarang mod_jenbar){
        list.set(index, mod_jenbar);
        fireTableRowsUpdated(index, index);
    }
    
    public model_jenisbarang getData(int index){
        return list.get(index);
    }

    @Override
    public int getRowCount() {
        return list.size();
    }

    @Override
    public int getColumnCount() {
        return 2;
    }

    @Override
public Object getValueAt(int rowIndex, int columnIndex) {
    switch (columnIndex) {
        case 0: return list.get(rowIndex).getKode_jenis(); // Index 0 harus Kode
        case 1: return list.get(rowIndex).getNama_jenis(); // Index 1 harus Nama
        default: return null;
    }
}
    public String getColumnName (int column){
        switch(column) {
            case 0: return "Kode Jenis Barang";
            case 1: return "Nama Jenis Barang";
            
            default: return null;
        }
    }
    
}
