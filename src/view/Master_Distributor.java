/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package view;

import dao.DAO_Distributor; // Pastikan DAO ini sudah dibuat ya!
import java.util.List;
import javax.swing.JOptionPane;
import model.model_distributor;
import service.Service_Distributor;
import tablemodel.TableMod_Distributor;

public class Master_Distributor extends javax.swing.JPanel {
    
    private Service_Distributor servis = new DAO_Distributor();
    private TableMod_Distributor tblModel = new TableMod_Distributor();
    
    public Master_Distributor() {
        initComponents();
        tbl_barang.setModel(tblModel); // Nama variabel tabelnya tetep tbl_barang kan?
        loadData();
    }
    
    private void loadData() {
        btn_hapus.setVisible(false);
        btn_batal.setVisible(false);
        List<model_distributor> list = servis.ambildata();
        tblModel.setData(list);
    }
    
    private void simpanData() {
        if(validasiInput()){
            String id = txt_idDistributor.getText();
            String nama = txt_namaDistributor.getText();
            String telp = txt_teleponDistributor.getText();
            String alamat = txt_alamatDistributor.getText();

            model_distributor md = new model_distributor();
            md.setId_distributor(id);
            md.setNama_distributor(nama);
            md.setTelp_distributor(telp);
            md.setAlamat_distributor(alamat);

            servis.tambahData(md);
            tblModel.tambahData(md);
            loadData();
            resetForm();
            tampilPanel();
        }
    }
    
    private void ubahData() {
    int index = tbl_barang.getSelectedRow();
    if (index != -1) {
        if(validasiInput()){
            model_distributor md = new model_distributor();
            md.setId_distributor(txt_idDistributor.getText());
            md.setNama_distributor(txt_namaDistributor.getText());
            md.setTelp_distributor(txt_teleponDistributor.getText());
            md.setAlamat_distributor(txt_alamatDistributor.getText());

            servis.perbaruiData(md); // Proses ke database
            tblModel.setData(index, md); // Update tabel di layar
            
           JOptionPane.showMessageDialog(javax.swing.SwingUtilities.getWindowAncestor(this), 
                   "Data Berhasil Diperbarui!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
        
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
                String id = tbl_barang.getValueAt(index, 0).toString(); // Ambil ID dari kolom 0
                
                model_distributor md = new model_distributor();
                md.setId_distributor(id);
                
                servis.hapusData(md); 
                tblModel.hapusData(index);
                loadData();
                resetForm();
            }
        } else {
            JOptionPane.showMessageDialog(null, "Pilih data dulu di tabel!");
        }
    }
    
    
    private void resetForm() {
        txt_idDistributor.setText("");
        txt_namaDistributor.setText("");
        txt_teleponDistributor.setText("");
        txt_alamatDistributor.setText("");
    }

    private boolean validasiInput() {
        if (txt_namaDistributor.getText().isEmpty() || 
            txt_teleponDistributor.getText().isEmpty() || 
            txt_alamatDistributor.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Semua data wajib diisi!");
            return false;
        }
        return true;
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
    
    
    
    private void pencarian(){
        List<model_distributor> list = servis.pencarian(tbl_pencarian.getText());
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
        label_idDistributor = new javax.swing.JLabel();
        txt_idDistributor = new javax.swing.JTextField();
        label_namaDistributor = new javax.swing.JLabel();
        txt_namaDistributor = new javax.swing.JTextField();
        label_teleponDistributor = new javax.swing.JLabel();
        label_alamatDistributor = new javax.swing.JLabel();
        txt_teleponDistributor = new javax.swing.JTextField();
        txt_alamatDistributor = new javax.swing.JTextField();

        setLayout(new java.awt.CardLayout());

        mainPanel.setBackground(new java.awt.Color(255, 255, 255));
        mainPanel.setLayout(new java.awt.CardLayout());

        tampilData.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel1.setText("Data Distributor");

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
        jLabel2.setText("Tambah Data Distributor ");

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

        label_idDistributor.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        label_idDistributor.setText("Id Distributor");

        txt_idDistributor.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txt_idDistributor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_idDistributorActionPerformed(evt);
            }
        });

        label_namaDistributor.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        label_namaDistributor.setText("Nama Distributor");

        txt_namaDistributor.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txt_namaDistributor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_namaDistributorActionPerformed(evt);
            }
        });

        label_teleponDistributor.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        label_teleponDistributor.setText("Telepon");

        label_alamatDistributor.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        label_alamatDistributor.setText("Alamat");

        txt_teleponDistributor.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txt_teleponDistributor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_teleponDistributorActionPerformed(evt);
            }
        });

        txt_alamatDistributor.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txt_alamatDistributor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_alamatDistributorActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout tambahDataLayout = new javax.swing.GroupLayout(tambahData);
        tambahData.setLayout(tambahDataLayout);
        tambahDataLayout.setHorizontalGroup(
            tambahDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tambahDataLayout.createSequentialGroup()
                .addGroup(tambahDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(tambahDataLayout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(tambahDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txt_namaDistributor)
                            .addComponent(txt_idDistributor)
                            .addGroup(tambahDataLayout.createSequentialGroup()
                                .addGroup(tambahDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel2)
                                    .addGroup(tambahDataLayout.createSequentialGroup()
                                        .addComponent(btn_tambah2, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(btn_batal2, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(label_idDistributor)
                                    .addComponent(label_namaDistributor))
                                .addGap(0, 347, Short.MAX_VALUE))
                            .addComponent(txt_teleponDistributor)
                            .addComponent(txt_alamatDistributor)))
                    .addGroup(tambahDataLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(label_alamatDistributor)
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(tambahDataLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(label_teleponDistributor)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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
                .addComponent(label_idDistributor)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_idDistributor, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(23, 23, 23)
                .addComponent(label_namaDistributor)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_namaDistributor, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(label_teleponDistributor)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_teleponDistributor, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(label_alamatDistributor)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_alamatDistributor, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(110, Short.MAX_VALUE))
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
        txt_idDistributor.setText(servis.nomor()); 
        txt_idDistributor.setEnabled(false);
        btn_tambah2.setText("SIMPAN");
    } else {
        // Logika kalau teksnya "UBAH"
        mainPanel.removeAll();
        mainPanel.add(tambahData); // Pindah ke form input
        btn_tambah2.setText("PERBARUI"); 
        txt_idDistributor.setEnabled(false); 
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

    private void txt_idDistributorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_idDistributorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_idDistributorActionPerformed

    private void txt_namaDistributorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_namaDistributorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_namaDistributorActionPerformed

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
            btn_tambah.setText("UBAH");
            btn_hapus.setVisible(true);
            btn_batal.setVisible(true);
            
            txt_idDistributor.setText(tbl_barang.getValueAt(row, 0).toString());
            txt_namaDistributor.setText(tbl_barang.getValueAt(row, 1).toString());
            txt_teleponDistributor.setText(tbl_barang.getValueAt(row, 2).toString());
            txt_alamatDistributor.setText(tbl_barang.getValueAt(row, 3).toString());
        }
    }//GEN-LAST:event_tbl_barangMouseClicked

    private void txt_teleponDistributorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_teleponDistributorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_teleponDistributorActionPerformed

    private void txt_alamatDistributorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_alamatDistributorActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_alamatDistributorActionPerformed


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
    private javax.swing.JLabel label_alamatDistributor;
    private javax.swing.JLabel label_idDistributor;
    private javax.swing.JLabel label_namaDistributor;
    private javax.swing.JLabel label_teleponDistributor;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JPanel tambahData;
    private javax.swing.JPanel tampilData;
    private javax.swing.JTable tbl_barang;
    private javax.swing.JTextField tbl_pencarian;
    private javax.swing.JTextField txt_alamatDistributor;
    private javax.swing.JTextField txt_idDistributor;
    private javax.swing.JTextField txt_namaDistributor;
    private javax.swing.JTextField txt_teleponDistributor;
    // End of variables declaration//GEN-END:variables

   
}