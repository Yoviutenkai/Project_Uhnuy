/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package view;

import dao.DAO_Barang;
import java.util.List;
import javax.swing.JOptionPane;
import model.model_barang;
import model.model_jenisbarang;
import service.Service_Barang;
import tablemodel.TableMod_Barang;

public class Master_Barang extends javax.swing.JPanel {
    
    private Service_Barang servis = (Service_Barang) new DAO_Barang();
    private TableMod_Barang tblModel = new TableMod_Barang();
    
    public Master_Barang() {
        initComponents();
        tbl_barang.setModel(tblModel);
        loadData();
    }
    
    private void loadData() {
        btn_hapus.setVisible(false);
        btn_batal.setVisible(false);
        List<model_barang> list = servis.ambildata();
        tblModel.setData(list);
    }
    
    private void simpanData() {
        if(validasiInput()){
            String kode_barang = txt_kodeBarang.getText();
            String kode_jenis  = txt_jenisBarang.getText();
            String nama_barang = txt_namaBarang.getText();
            String satuan      = cmb_satuan.getSelectedItem().toString();
            Double harga       = Double.parseDouble(txt_harga.getText());
            int stok           = Integer.parseInt(txt_stok.getText());

            model_barang mb = new model_barang();
            model_jenisbarang mjb = new model_jenisbarang();

            mb.setKode_barang(kode_barang);
            mjb.setKode_jenis(kode_jenis);
            mb.setJns_barang(mjb);
            mb.setNama_barang(nama_barang);
            mb.setSatuan(satuan);
            mb.setHarga(harga);
            mb.setStok(stok);

            servis.tambahData(mb);
            tblModel.tambahData(mb);
            loadData();
            resetForm();
            tampilPanel();
        }
    }
    
    private void ubahData() {
        int index = tbl_barang.getSelectedRow();
        if (index != -1) {
            if(validasiInput()){
                model_barang mb = new model_barang();
                model_jenisbarang mjb = new model_jenisbarang();

                mb.setKode_barang(txt_kodeBarang.getText());
                mjb.setKode_jenis(txt_jenisBarang.getText());
                mb.setJns_barang(mjb);
                mb.setNama_barang(txt_namaBarang.getText());
                mb.setSatuan(cmb_satuan.getSelectedItem().toString());
                
                // PERBAIKAN: Gunakan Double.parseDouble (sebelumnya Long)
                mb.setHarga(Double.parseDouble(txt_harga.getText()));
                mb.setStok(Integer.parseInt(txt_stok.getText()));

                servis.perbaruiData(mb);
                tblModel.perbaruiData(index, mb);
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
            // PERBAIKAN: Ambil kolom index 1 (Kode Barang), bukan index 0 (No)
            String id = tbl_barang.getValueAt(index, 1).toString(); 
            
            model_barang mb = new model_barang();
            mb.setKode_barang(id);
            
            servis.hapusData(mb); 
            
            // Biar langsung ilang dari layar
            tblModel.hapusData(index);
            loadData();
            resetForm();
        }
    } else {
        JOptionPane.showMessageDialog(null, "Pilih data dulu di tabel!");
    }
}
    
    
    private void resetForm() {
        txt_kodeBarang.setText("");
        txt_jenisBarang.setText("");
        txt_namaJenisBarang.setText("");
        txt_namaBarang.setText("");
        cmb_satuan.setSelectedIndex(0);
        txt_harga.setText("");
        txt_stok.setText("");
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
       if (txt_kodeBarang.getText().isEmpty() || txt_jenisBarang.getText().isEmpty() || 
        txt_namaBarang.getText().isEmpty() || txt_harga.getText().isEmpty() || 
        txt_stok.getText().isEmpty() || cmb_satuan.getSelectedIndex() == 0) {
        
        JOptionPane.showMessageDialog(null, "Semua field harus diisi, termasuk Jenis Barang!");
        return false;
    }
    return true;
    }
    
    private void pencarian(){
        List<model_barang> list = servis.pencarian(tbl_pencarian.getText());
        tblModel.setData(list);
    }
    
    private String formatRupiah(Double harga) {
    java.text.DecimalFormat kursIndonesia = (java.text.DecimalFormat) java.text.DecimalFormat.getCurrencyInstance();
    java.text.DecimalFormatSymbols formatRp = new java.text.DecimalFormatSymbols();

    formatRp.setCurrencySymbol("Rp. ");
    formatRp.setMonetaryDecimalSeparator(',');
    formatRp.setGroupingSeparator('.');

    kursIndonesia.setDecimalFormatSymbols(formatRp);
    return kursIndonesia.format(harga).replace(",00", ""); // Menghilangkan ,00 di belakang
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
        txt_kodeBarang = new javax.swing.JTextField();
        label_jenisBarang = new javax.swing.JLabel();
        txt_jenisBarang = new javax.swing.JTextField();
        btn_jenisBarang = new javax.swing.JButton();
        txt_stok = new javax.swing.JTextField();
        label_namaJenisBarang = new javax.swing.JLabel();
        label_NamaBarang = new javax.swing.JLabel();
        txt_namaJenisBarang = new javax.swing.JTextField();
        label_satuan = new javax.swing.JLabel();
        txt_namaBarang = new javax.swing.JTextField();
        label_harga = new javax.swing.JLabel();
        cmb_satuan = new javax.swing.JComboBox<>();
        label_stok = new javax.swing.JLabel();
        txt_harga = new javax.swing.JTextField();

        setLayout(new java.awt.CardLayout());

        mainPanel.setBackground(new java.awt.Color(255, 255, 255));
        mainPanel.setLayout(new java.awt.CardLayout());

        tampilData.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel1.setText("Data Barang");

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
        label_kodeBarang.setText("Kode Barang");

        txt_kodeBarang.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txt_kodeBarang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_kodeBarangActionPerformed(evt);
            }
        });

        label_jenisBarang.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        label_jenisBarang.setText("Jenis Barang");

        txt_jenisBarang.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txt_jenisBarang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_jenisBarangActionPerformed(evt);
            }
        });

        btn_jenisBarang.setBackground(new java.awt.Color(102, 102, 102));
        btn_jenisBarang.setForeground(new java.awt.Color(255, 255, 255));
        btn_jenisBarang.setText("Pilih");
        btn_jenisBarang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btn_jenisBarangActionPerformed(evt);
            }
        });

        txt_stok.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txt_stok.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_stokActionPerformed(evt);
            }
        });

        label_namaJenisBarang.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        label_namaJenisBarang.setText("Nama Jenis Barang");

        label_NamaBarang.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        label_NamaBarang.setText("Nama Barang");

        txt_namaJenisBarang.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txt_namaJenisBarang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_namaJenisBarangActionPerformed(evt);
            }
        });

        label_satuan.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        label_satuan.setText("Satuan");

        txt_namaBarang.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txt_namaBarang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_namaBarangActionPerformed(evt);
            }
        });

        label_harga.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        label_harga.setText("Harga");

        cmb_satuan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "--Pilih Satuan--", "Ton", "Kilogram", "Gram", " " }));

        label_stok.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        label_stok.setText("Stok");

        txt_harga.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txt_harga.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_hargaActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout tambahDataLayout = new javax.swing.GroupLayout(tambahData);
        tambahData.setLayout(tambahDataLayout);
        tambahDataLayout.setHorizontalGroup(
            tambahDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(tambahDataLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(tambahDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txt_namaBarang, javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(txt_namaJenisBarang)
                    .addGroup(tambahDataLayout.createSequentialGroup()
                        .addComponent(txt_jenisBarang, javax.swing.GroupLayout.PREFERRED_SIZE, 427, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btn_jenisBarang, javax.swing.GroupLayout.DEFAULT_SIZE, 184, Short.MAX_VALUE))
                    .addComponent(txt_kodeBarang)
                    .addComponent(cmb_satuan, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(tambahDataLayout.createSequentialGroup()
                        .addGroup(tambahDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addGroup(tambahDataLayout.createSequentialGroup()
                                .addComponent(btn_tambah2, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btn_batal2, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(label_kodeBarang)
                            .addComponent(label_jenisBarang)
                            .addComponent(label_namaJenisBarang)
                            .addComponent(label_NamaBarang)
                            .addComponent(label_satuan)
                            .addComponent(label_harga)
                            .addComponent(label_stok))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(txt_harga)
                    .addComponent(txt_stok))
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
                .addComponent(txt_kodeBarang, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(label_jenisBarang)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(tambahDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txt_jenisBarang, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btn_jenisBarang, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(label_namaJenisBarang)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txt_namaJenisBarang, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(label_NamaBarang)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txt_namaBarang, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(label_satuan)
                .addGap(18, 18, 18)
                .addComponent(cmb_satuan, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addComponent(label_harga)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txt_harga, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(label_stok)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(txt_stok, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        mainPanel.add(tambahData, "card3");

        add(mainPanel, "card2");
    }// </editor-fold>//GEN-END:initComponents

    private void btn_tambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_tambahActionPerformed
       mainPanel.removeAll();
    mainPanel.add(tambahData);
    
    if (btn_tambah.getText().equals("Tambah")) {
        resetForm(); // BIAR FIELD KOSONG PAS MAU INPUT BARU
        txt_kodeBarang.setText(servis.nomor());
        txt_kodeBarang.setEnabled(false);
        btn_tambah2.setText("SIMPAN");
    } else {
        btn_tambah2.setText("PERBARUI"); 
        txt_kodeBarang.setEnabled(false);
    }
    
    mainPanel.repaint();
    mainPanel.revalidate();
    }//GEN-LAST:event_btn_tambahActionPerformed

    private void btn_batalActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_batalActionPerformed
      tampilPanel();
    loadData();
    resetForm(); // Pastikan form bersih
    btn_tambah.setText("Tambah"); // BALIKIN STATUS TOMBOL
    btn_hapus.setVisible(false);  // Sembunyiin lagi tombol hapus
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

    private void txt_kodeBarangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_kodeBarangActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_kodeBarangActionPerformed

    private void txt_jenisBarangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_jenisBarangActionPerformed
     
    }//GEN-LAST:event_txt_jenisBarangActionPerformed

    private void btn_jenisBarangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_jenisBarangActionPerformed
      Data_JenisBarang dialog = new Data_JenisBarang(null, true);
    dialog.setVisible(true);

    // 2. Ambil data yang dipilih dari dialog tersebut
    if (dialog.getMjb() != null) { 
        // Ini yang penting: Mengisi field agar saat simpan datanya ADA
        txt_jenisBarang.setText(dialog.getMjb().getKode_jenis());
        txt_namaJenisBarang.setText(dialog.getMjb().getNama_jenis());
        
        txt_namaBarang.requestFocus();
    }
    }//GEN-LAST:event_btn_jenisBarangActionPerformed

    private void txt_stokActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_stokActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_stokActionPerformed

    private void txt_namaJenisBarangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_namaJenisBarangActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_namaJenisBarangActionPerformed

    private void txt_namaBarangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_namaBarangActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_namaBarangActionPerformed

    private void txt_hargaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_hargaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_hargaActionPerformed

    private void btn_tambah2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_tambah2ActionPerformed
    if (btn_tambah2.getText().equalsIgnoreCase("SIMPAN")) {
        simpanData();
    } else if (btn_tambah2.getText().equalsIgnoreCase("PERBARUI")) {
        ubahData();
    }
   
    }//GEN-LAST:event_btn_tambah2ActionPerformed

    private void tbl_barangMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_barangMouseClicked
        int row = tbl_barang.getSelectedRow();
    if(row != -1){
        btn_tambah.setText("UBAH");
        btn_hapus.setVisible(true);
        btn_batal.setVisible(true);
        
        txt_kodeBarang.setText(tbl_barang.getValueAt(row, 1).toString());      
        txt_jenisBarang.setText(tbl_barang.getValueAt(row, 2).toString());      
        txt_namaJenisBarang.setText(tbl_barang.getValueAt(row, 3).toString()); 
        txt_namaBarang.setText(tbl_barang.getValueAt(row, 4).toString());      
        cmb_satuan.setSelectedItem(tbl_barang.getValueAt(row, 5).toString());  
        
        // --- BAGIAN BERSIHIN HARGA ---
        String hargaTabel = tbl_barang.getValueAt(row, 6).toString();
        // Hapus "Rp. ", hapus titik ribuan
        String hargaBersih = hargaTabel.replace("Rp. ", "").replace(".", "");
        txt_harga.setText(hargaBersih);
        // -----------------------------

        txt_stok.setText(tbl_barang.getValueAt(row, 7).toString());            
    }
    }//GEN-LAST:event_tbl_barangMouseClicked

    private void tbl_pencarianActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tbl_pencarianActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tbl_pencarianActionPerformed

    private void tbl_pencarianKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbl_pencarianKeyTyped
       pencarian();
    }//GEN-LAST:event_tbl_pencarianKeyTyped

    private void tbl_pencarianMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_pencarianMouseClicked
       tbl_pencarian.setText("");
    }//GEN-LAST:event_tbl_pencarianMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_batal;
    private javax.swing.JButton btn_batal2;
    private javax.swing.JButton btn_hapus;
    private javax.swing.JButton btn_jenisBarang;
    private javax.swing.JLabel btn_search;
    private javax.swing.JButton btn_tambah;
    private javax.swing.JButton btn_tambah2;
    private javax.swing.JComboBox<String> cmb_satuan;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel label_NamaBarang;
    private javax.swing.JLabel label_harga;
    private javax.swing.JLabel label_jenisBarang;
    private javax.swing.JLabel label_kodeBarang;
    private javax.swing.JLabel label_namaJenisBarang;
    private javax.swing.JLabel label_satuan;
    private javax.swing.JLabel label_stok;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JPanel tambahData;
    private javax.swing.JPanel tampilData;
    private javax.swing.JTable tbl_barang;
    private javax.swing.JTextField tbl_pencarian;
    private javax.swing.JTextField txt_harga;
    private javax.swing.JTextField txt_jenisBarang;
    private javax.swing.JTextField txt_kodeBarang;
    private javax.swing.JTextField txt_namaBarang;
    private javax.swing.JTextField txt_namaJenisBarang;
    private javax.swing.JTextField txt_stok;
    // End of variables declaration//GEN-END:variables

   
}