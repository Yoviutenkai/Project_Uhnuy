/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package view;

import dao.DAO_JenisBarang; // Pastikan DAO nya sudah dibuat
import java.util.List;
import javax.swing.JOptionPane;
import model.model_jenisbarang;
import service.Service_JenisBarang; // Pastikan Service-nya sudah dibuat
import tablemodel.TableMod_JenisBarang;

public class Master_JenisBarang extends javax.swing.JPanel {
    
    // Sesuaikan servis ke Service_JenisBarang
    private Service_JenisBarang servis = (Service_JenisBarang) new DAO_JenisBarang();
    private TableMod_JenisBarang tblModel = new TableMod_JenisBarang();
    
    public Master_JenisBarang() {
        initComponents();
        tbl_barang.setModel(tblModel);
        loadData();
    }
    
    private void loadData() {
        btn_hapus.setVisible(false);
        btn_batal.setVisible(false);
        List<model_jenisbarang> list = servis.ambildata();
        tblModel.setData(list);
    }
    
    private void simpanData() {
        if(validasiInput()){
            String kode_jenis = txt_kodeJenisBarang.getText(); // Kita pake field yang ada aja
            String nama_jenis = txt_namaJenisBarang.getText();

            model_jenisbarang mjb = new model_jenisbarang();
            mjb.setKode_jenis(kode_jenis);
            mjb.setNama_jenis(nama_jenis);

            servis.tambahData(mjb);
            tblModel.tambahData(mjb);
            loadData();
            resetForm();
            tampilPanel();
        }
    }
    
    private void ubahData() {
        int index = tbl_barang.getSelectedRow();
        if (index != -1) {
            if(validasiInput()){
                model_jenisbarang mjb = new model_jenisbarang();
                mjb.setKode_jenis(txt_kodeJenisBarang.getText());
                mjb.setNama_jenis(txt_namaJenisBarang.getText());

                servis.perbaruiData(mjb);
                tblModel.perbaruiData(index, mjb);
                loadData();
                resetForm();
                tampilPanel();
            }
        }
    }
    
   private void hapusData() {
        int index = tbl_barang.getSelectedRow();
        if (index != -1) {
            if (JOptionPane.showConfirmDialog(null, "Yakin data dihapus?", "Konfirmasi", JOptionPane.YES_NO_OPTION) == 0) {
                String id = tbl_barang.getValueAt(index, 1).toString(); 
                
                model_jenisbarang mjb = new model_jenisbarang();
                mjb.setKode_jenis(id);
                
                servis.hapusData(mjb); 
                tblModel.hapusData(index);
                loadData();
                resetForm();
            }
        } else {
            JOptionPane.showMessageDialog(null, "Pilih data dulu di tabel!");
        }
    }
    
    
    private void resetForm() {
        txt_kodeJenisBarang.setText("");
        txt_namaJenisBarang.setText("");
        // Field lain (stok, harga, dll) dikosongkan/diabaikan karena ini Master Jenis
    }
    
    private void tampilPanel() {
        mainPanel.removeAll();
        mainPanel.add(tampilData);
        btn_tambah.setText("Tambah"); 
        btn_hapus.setVisible(false);
        btn_batal.setVisible(false);
        mainPanel.repaint();
        mainPanel.revalidate();
    }
    
    private boolean validasiInput() {
        if (txt_kodeJenisBarang.getText().isEmpty() || txt_namaJenisBarang.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Kode dan Nama Jenis harus diisi!");
            return false;
        }
        return true;
    }
    
    private void pencarian(){
        List<model_jenisbarang> list = servis.pencarian(tbl_pencarian.getText());
        tblModel.setData(list);
    }

    
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        mainPanel = new javax.swing.JPanel();
        tampilData = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        btn_tambah = new javax.swing.JButton();
        btn_batal = new javax.swing.JButton();
        btn_hapus = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tbl_barang = new javax.swing.JTable();
        tbl_pencarian = new javax.swing.JTextField();
        btn_search = new javax.swing.JLabel();
        tambahData = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        btn_tambah2 = new javax.swing.JButton();
        btn_batal2 = new javax.swing.JButton();
        label_kodeBarang = new javax.swing.JLabel();
        txt_kodeJenisBarang = new javax.swing.JTextField();
        label_namaJenisBarang = new javax.swing.JLabel();
        txt_namaJenisBarang = new javax.swing.JTextField();

        setLayout(new java.awt.CardLayout());

        mainPanel.setBackground(new java.awt.Color(255, 255, 255));
        mainPanel.setLayout(new java.awt.CardLayout());

        tampilData.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel1.setText("Data Jenis Barang");

        btn_tambah.setBackground(new java.awt.Color(0, 102, 204));
        btn_tambah.setForeground(new java.awt.Color(255, 255, 255));
        btn_tambah.setText("Tambah");
        btn_tambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_tambahActionPerformed(evt);
            }
        });

        btn_batal.setBackground(new java.awt.Color(255, 153, 51));
        btn_batal.setForeground(new java.awt.Color(255, 255, 255));
        btn_batal.setText("Batal");
        btn_batal.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_batalActionPerformed(evt);
            }
        });

        btn_hapus.setBackground(new java.awt.Color(255, 51, 51));
        btn_hapus.setForeground(new java.awt.Color(255, 255, 255));
        btn_hapus.setText("Hapus");
        btn_hapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_hapusActionPerformed(evt);
            }
        });

        tbl_barang.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tbl_barang.setGridColor(new java.awt.Color(204, 204, 204));
        tbl_barang.setRowHeight(35);
        tbl_barang.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbl_barangMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tbl_barang);

        tbl_pencarian.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        tbl_pencarian.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        tbl_pencarian.setText(" Pencarian");
        tbl_pencarian.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        tbl_pencarian.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tbl_pencarianMouseClicked(evt);
            }
        });
        tbl_pencarian.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                tbl_pencarianActionPerformed(evt);
            }
        });
        tbl_pencarian.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                tbl_pencarianKeyTyped(evt);
            }
        });

        btn_search.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/Search_1.png"))); // NOI18N

        javax.swing.GroupLayout tampilDataLayout = new javax.swing.GroupLayout(tampilData);
        tampilData.setLayout(tampilDataLayout);
        tampilDataLayout.setHorizontalGroup(
            tampilDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tampilDataLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(tampilDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(tampilDataLayout.createSequentialGroup()
                        .addGroup(tampilDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1)
                            .addGroup(tampilDataLayout.createSequentialGroup()
                                .addComponent(jLabel1)
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addContainerGap())
                    .addGroup(tampilDataLayout.createSequentialGroup()
                        .addComponent(btn_tambah, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btn_hapus, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btn_batal, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 93, Short.MAX_VALUE)
                        .addComponent(tbl_pencarian, javax.swing.GroupLayout.PREFERRED_SIZE, 139, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btn_search)
                        .addGap(25, 25, 25))))
        );
        tampilDataLayout.setVerticalGroup(
            tampilDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tampilDataLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addGap(17, 17, 17)
                .addGroup(tampilDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btn_search)
                    .addGroup(tampilDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btn_tambah, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btn_hapus, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btn_batal, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(tbl_pencarian, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(13, 13, 13))
        );

        mainPanel.add(tampilData, "card2");

        tambahData.setBackground(new java.awt.Color(255, 255, 255));

        jLabel2.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        jLabel2.setText("Data Barang ");

        btn_tambah2.setBackground(new java.awt.Color(0, 102, 204));
        btn_tambah2.setForeground(new java.awt.Color(255, 255, 255));
        btn_tambah2.setText("Tambah");
        btn_tambah2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_tambah2ActionPerformed(evt);
            }
        });

        btn_batal2.setBackground(new java.awt.Color(255, 204, 51));
        btn_batal2.setForeground(new java.awt.Color(255, 255, 255));
        btn_batal2.setText("Batal");
        btn_batal2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_batal2ActionPerformed(evt);
            }
        });

        label_kodeBarang.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        label_kodeBarang.setText("Kode Jenis Barang");

        txt_kodeJenisBarang.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txt_kodeJenisBarang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_kodeJenisBarangActionPerformed(evt);
            }
        });

        label_namaJenisBarang.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        label_namaJenisBarang.setText("Nama Jenis Barang");

        txt_namaJenisBarang.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txt_namaJenisBarang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_namaJenisBarangActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout tambahDataLayout = new javax.swing.GroupLayout(tambahData);
        tambahData.setLayout(tambahDataLayout);
        tambahDataLayout.setHorizontalGroup(
            tambahDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tambahDataLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(tambahDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txt_namaJenisBarang)
                    .addComponent(txt_kodeJenisBarang)
                    .addGroup(tambahDataLayout.createSequentialGroup()
                        .addGroup(tambahDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addGroup(tambahDataLayout.createSequentialGroup()
                                .addComponent(btn_tambah2, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btn_batal2, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(label_kodeBarang)
                            .addComponent(label_namaJenisBarang))
                        .addGap(0, 379, Short.MAX_VALUE)))
                .addContainerGap())
        );
        tambahDataLayout.setVerticalGroup(
            tambahDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tambahDataLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addGroup(tambahDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btn_tambah2, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_batal2, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30)
                .addComponent(label_kodeBarang)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txt_kodeJenisBarang, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(label_namaJenisBarang)
                .addGap(18, 18, 18)
                .addComponent(txt_namaJenisBarang, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(410, Short.MAX_VALUE))
        );

        mainPanel.add(tambahData, "card3");

        add(mainPanel, "card2");
    }// </editor-fold>//GEN-END:initComponents

    private void btn_tambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_tambahActionPerformed
        if (btn_tambah.getText().equals("Tambah")) {
        // Logika untuk Tambah Baru
        mainPanel.removeAll();
        mainPanel.add(tambahData);
        resetForm();
        txt_kodeJenisBarang.setText(servis.nomor()); 
        txt_kodeJenisBarang.setEnabled(false);
        btn_tambah2.setText("SIMPAN");
    } else {
        // Logika kalau teksnya "UBAH"
        mainPanel.removeAll();
        mainPanel.add(tambahData); // Pindah ke form input
        btn_tambah2.setText("PERBARUI"); 
        txt_kodeJenisBarang.setEnabled(false); 
    }
    
    mainPanel.repaint();
    mainPanel.revalidate();
    }//GEN-LAST:event_btn_tambahActionPerformed

    private void btn_batalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_batalActionPerformed
      tampilPanel(); // Balik ke tampilan awal
      loadData();
      resetForm();
      btn_tambah.setText("Tambah"); // Kembalikan jadi Tambah
      btn_hapus.setVisible(false);  // Sembunyikan lagi
      btn_batal.setVisible(false);
    }//GEN-LAST:event_btn_batalActionPerformed

    private void btn_hapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_hapusActionPerformed
       hapusData();
    }//GEN-LAST:event_btn_hapusActionPerformed

    private void btn_batal2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_batal2ActionPerformed
        tampilPanel(); // Balik ke panel tabel
        loadData();    // Refresh data tabel
        resetForm();   // Bersihin textfield
        // Penting: Balikin text tombol utama ke "Tambah"
        btn_tambah.setText("Tambah");
    }//GEN-LAST:event_btn_batal2ActionPerformed

    private void txt_kodeJenisBarangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_kodeJenisBarangActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_kodeJenisBarangActionPerformed

    private void txt_namaJenisBarangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_namaJenisBarangActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_namaJenisBarangActionPerformed

    private void btn_tambah2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_tambah2ActionPerformed

        if (btn_tambah2.getText().equalsIgnoreCase("SIMPAN")) {
            simpanData();
        } else {
            ubahData();
        }
        
    }//GEN-LAST:event_btn_tambah2ActionPerformed

    private void tbl_pencarianActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tbl_pencarianActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tbl_pencarianActionPerformed

    private void tbl_pencarianKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbl_pencarianKeyTyped
       pencarian();
    }//GEN-LAST:event_tbl_pencarianKeyTyped

    private void tbl_pencarianMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_pencarianMouseClicked
       tbl_pencarian.setText("");
    }//GEN-LAST:event_tbl_pencarianMouseClicked

    private void tbl_barangMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_barangMouseClicked
        int row = tbl_barang.getSelectedRow();
    if (row != -1) {
        // Munculkan tombol-tombol aksi
        btn_tambah.setText("UBAH"); // Ganti teks Tambah jadi UBAH
        btn_hapus.setVisible(true);
        btn_batal.setVisible(true);
        
        // Data tetap diambil dulu ke field (di belakang layar)
        txt_kodeJenisBarang.setText(tbl_barang.getValueAt(row, 0).toString());
        txt_namaJenisBarang.setText(tbl_barang.getValueAt(row, 1).toString());
    }
    }//GEN-LAST:event_tbl_barangMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_batal;
    private javax.swing.JButton btn_batal2;
    private javax.swing.JButton btn_hapus;
    private javax.swing.JLabel btn_search;
    private javax.swing.JButton btn_tambah;
    private javax.swing.JButton btn_tambah2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel label_kodeBarang;
    private javax.swing.JLabel label_namaJenisBarang;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JPanel tambahData;
    private javax.swing.JPanel tampilData;
    private javax.swing.JTable tbl_barang;
    private javax.swing.JTextField tbl_pencarian;
    private javax.swing.JTextField txt_kodeJenisBarang;
    private javax.swing.JTextField txt_namaJenisBarang;
    // End of variables declaration//GEN-END:variables

   
}