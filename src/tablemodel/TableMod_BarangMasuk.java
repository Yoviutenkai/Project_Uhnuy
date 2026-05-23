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
import model.model_barangmasuk;
/**
 *
 * @author user
 */
public class TableMod_BarangMasuk extends AbstractTableModel{

    private List<model_barangmasuk> list = new ArrayList();
    
    public void tambahData(model_barangmasuk mod_masuk){
        list.add(mod_masuk);
        fireTableRowsInserted(list.size() - 1, list.size() - 1);
        JOptionPane.showMessageDialog(null, "Data berhasil ditambahkan");
    }
    
    public void perbaruiData(int row, model_barangmasuk mod_masuk){
        list.add(row, mod_masuk);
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
    
    public void setData(List<model_barangmasuk> list){
        clear();
        this.list.addAll(list);
        fireTableDataChanged();
    }
    
    public void setData(int index, model_barangmasuk mod_masuk){
        list.set(index, mod_masuk);
        fireTableRowsUpdated(index, index);
    }
    
    public model_barangmasuk getData(int index){
        return list.get(index);
    }

    @Override
    public int getRowCount() {
        return list.size();
    }

    @Override
    public int getColumnCount() {
        return 5;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        switch (columnIndex) {
            
            case 0:  return list.get(rowIndex).getNo_masuk();
            case 1:  return list.get(rowIndex).getTgl_masuk();
            case 2:  return list.get(rowIndex).getTotal_masuk();
            case 3:  return list.get(rowIndex).getMod_distributor().getId_distributor();
            case 4:  return list.get(rowIndex).getMode_pengguna().getId_pengguna();
            
            default: return null;
        }

    }
    public String getColumnName (int column){
        switch(column) {
            case 0: return "No Masuk";
            case 1: return "Tanggal Masuk";
            case 2: return "Total Masuk";
            case 3: return "Id Distributor";
            case 4: return "Id Pengguna";
            
            default: return null;
        }
    }
    
}
