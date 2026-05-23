package tablemodel;

import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.AbstractTableModel;
import model.model_barang;

public class TableMod_Barang extends AbstractTableModel {
    
    private List<model_barang> list = new ArrayList<>();
    
    public void tambahData(model_barang mod_bar){
        list.add(mod_bar);
        fireTableRowsInserted(list.size() - 1, list.size() - 1);
        JOptionPane.showMessageDialog(null, "Data berhasil ditambahkan");
    }
    
    public void perbaruiData(int row, model_barang mod_bar){
        list.set(row, mod_bar); // Pake .set bukan .add biar nimpa
        fireTableRowsUpdated(row, row);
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
    
    public void setData(List<model_barang> list){
        clear();
        this.list.addAll(list);
        fireTableDataChanged();
    }

    @Override
    public int getRowCount() { return list.size(); }
    
    private final String[] columnNames = {"No", "Kode Barang", "Kode Jenis", "Nama Jenis", "Nama Barang", "Satuan", "Harga", "Stok"};

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
public Object getValueAt(int rowIndex, int columnIndex) {
    if (columnIndex == 0) {
        return "    " + (rowIndex + 1); 
    } else {
        switch (columnIndex - 1) {
            case 0: return list.get(rowIndex).getKode_barang();
            case 1: return list.get(rowIndex).getJns_barang().getKode_jenis();
            case 2: return list.get(rowIndex).getJns_barang().getNama_jenis();
            case 3: return list.get(rowIndex).getNama_barang();
            case 4: return list.get(rowIndex).getSatuan();
            
            // MODIFIKASI DI SINI:
            case 5: 
                Double harga = list.get(rowIndex).getHarga();
                return formatRupiah(harga); // Kita panggil fungsi format
                
            case 6: return list.get(rowIndex).getStok();
            default: return null;
        }
    }
}

    @Override
    public String getColumnName(int column) {
        if (column == 0) {
            return "    " + columnNames[column]; // Ngambil nama "No" dari array
        } else {
            return columnNames[column];
        }
    }
    
    private String formatRupiah(Double harga) {
    java.text.DecimalFormat kursIndonesia = (java.text.DecimalFormat) java.text.DecimalFormat.getCurrencyInstance();
    java.text.DecimalFormatSymbols formatRp = new java.text.DecimalFormatSymbols();

    formatRp.setCurrencySymbol("Rp. ");
    formatRp.setMonetaryDecimalSeparator(',');
    formatRp.setGroupingSeparator('.');

    kursIndonesia.setDecimalFormatSymbols(formatRp);
    
    // replace(",00", "") supaya nggak ada buntut nol dua di belakang koma
    return kursIndonesia.format(harga).replace(",00", "");
}
    
}