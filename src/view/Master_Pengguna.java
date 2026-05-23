/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package view;

import dao.DAO_Pengguna;
import java.util.List;
import javax.swing.JOptionPane;
import model.model_pengguna;
import service.Service_Pengguna;
import tablemodel.TableMod_Pengguna;

public class Master_Pengguna extends javax.swing.JPanel {
    
    // Inisialisasi Service dan TableModel
    private Service_Pengguna servis = new DAO_Pengguna();
    private TableMod_Pengguna tblModel = new TableMod_Pengguna();
    
    public Master_Pengguna() {
        initComponents();
        
        // Set model ke JTable
        tbl_barang.setModel(tblModel); // Pastikan nama variabel JTable-nya benar
        
        loadData();
    }
    
    private void loadData() {
        List<model_pengguna> list = servis.ambildata();
        tblModel.setData(list);
    }

    // Method reset form input
    private void resetForm() {
        txt_id.setText("");
        txt_nama.setText("");
        txt_username.setText("");
        txt_password.setText("");
        txt_telepon.setText("");
        txt_alamat.setText("");
        comboBox_pengguna.setSelectedIndex(0);
        
        txt_id.setText(servis.nomor()); // Set ID Otomatis
        txt_id.setEnabled(false);
    }
    
    private void simpanData() {
        // Validasi simpel
        if (txt_nama.getText().trim().isEmpty() || txt_username.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Nama dan Username gak boleh kosong bro!");
        } else {
            model_pengguna mp = new model_pengguna();
            mp.setId_pengguna(txt_id.getText());
            mp.setNama_pengguna(txt_nama.getText());
            mp.setUsername(txt_username.getText());
            mp.setPassword(txt_password.getText());
            mp.setTelp_pengguna(txt_telepon.getText());
            mp.setAlamat_pengguna(txt_alamat.getText());
            mp.setLevel(comboBox_pengguna.getSelectedItem().toString());

            if (btn_tambah.getText().equals("TAMBAH")) {
                servis.tambahData(mp);
            } else {
                servis.perbaruiData(mp);
            }
            
            loadData();
            resetForm();
            // Pindah panel kembali ke data utama jika perlu
        }
    }
    
   private void hapusData() {
        int index = tbl_barang.getSelectedRow();
        if (index != -1) {
            if (JOptionPane.showConfirmDialog(null, "Yakin mau hapus?", "Konfirmasi", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                model_pengguna mp = tblModel.getData(index);
                servis.hapusData(mp);
                loadData();
                resetForm();
            }
        } else {
            JOptionPane.showMessageDialog(null, "Pilih data dulu di tabel!");
        }
    }
    

    private boolean validasiInput() {
        if (txt_nama.getText().isEmpty() || 
            txt_username.getText().isEmpty() || 
            txt_password.getText().isEmpty()) {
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
        label_id = new javax.swing.JLabel();
        txt_id = new javax.swing.JTextField();
        label_nama = new javax.swing.JLabel();
        txt_nama = new javax.swing.JTextField();
        label_username = new javax.swing.JLabel();
        label_password = new javax.swing.JLabel();
        txt_username = new javax.swing.JTextField();
        txt_password = new javax.swing.JTextField();
        label_alamat = new javax.swing.JLabel();
        txt_telepon = new javax.swing.JTextField();
        label_telepon = new javax.swing.JLabel();
        txt_alamat = new javax.swing.JTextField();
        label_level = new javax.swing.JLabel();
        comboBox_pengguna = new javax.swing.JComboBox<>();

        setLayout(new java.awt.CardLayout());

        mainPanel.setBackground(new java.awt.Color(255, 255, 255));
        mainPanel.setLayout(new java.awt.CardLayout());

        tampilData.setBackground(new java.awt.Color(255, 255, 255));

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel1.setText("Data Pengguna");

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
        jLabel2.setText("Tambah Data Pengguna ");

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

        label_id.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        label_id.setText("Id ");

        txt_id.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txt_id.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_idActionPerformed(evt);
            }
        });

        label_nama.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        label_nama.setText("Nama ");

        txt_nama.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txt_nama.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_namaActionPerformed(evt);
            }
        });

        label_username.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        label_username.setText("Username");

        label_password.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        label_password.setText("Password");

        txt_username.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txt_username.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_usernameActionPerformed(evt);
            }
        });

        txt_password.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txt_password.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_passwordActionPerformed(evt);
            }
        });

        label_alamat.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        label_alamat.setText("Alamat");

        txt_telepon.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txt_telepon.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_teleponActionPerformed(evt);
            }
        });

        label_telepon.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        label_telepon.setText("Telepon");

        txt_alamat.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(0, 0, 0)));
        txt_alamat.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txt_alamatActionPerformed(evt);
            }
        });

        label_level.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        label_level.setText("Level");

        comboBox_pengguna.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "--Pilih Akses Level--", "Owner", "Staff", " " }));

        javax.swing.GroupLayout tambahDataLayout = new javax.swing.GroupLayout(tambahData);
        tambahData.setLayout(tambahDataLayout);
        tambahDataLayout.setHorizontalGroup(
            tambahDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, tambahDataLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(tambahDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(comboBox_pengguna, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txt_nama, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txt_id, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txt_username, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txt_password, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txt_telepon, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txt_alamat)
                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, tambahDataLayout.createSequentialGroup()
                        .addGroup(tambahDataLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addGroup(tambahDataLayout.createSequentialGroup()
                                .addComponent(btn_tambah2, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btn_batal2, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(label_id)
                            .addComponent(label_nama)
                            .addComponent(label_password)
                            .addComponent(label_username)
                            .addComponent(label_alamat)
                            .addComponent(label_telepon)
                            .addComponent(label_level))
                        .addGap(0, 353, Short.MAX_VALUE)))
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
                .addComponent(label_id)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_id, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(23, 23, 23)
                .addComponent(label_nama)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_nama, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(label_username)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_username, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(label_password)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_password, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(label_telepon)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_telepon, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(label_alamat)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txt_alamat, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(label_level)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(comboBox_pengguna, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(39, Short.MAX_VALUE))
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
        txt_id.setText(servis.nomor()); 
        txt_id.setEnabled(false);
        btn_tambah2.setText("SIMPAN");
    } else {
        // Logika kalau teksnya "UBAH"
        mainPanel.removeAll();
        mainPanel.add(tambahData); // Pindah ke form input
        btn_tambah2.setText("PERBARUI"); 
        txt_id.setEnabled(false); 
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

    private void txt_idActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_idActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_idActionPerformed

    private void txt_namaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_namaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_namaActionPerformed

    private void btn_tambah2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_tambah2ActionPerformed

       if (validasiInput()) {
        model_pengguna mp = new model_pengguna();
        
        String id = txt_id.getText();
        String nama = txt_nama.getText();
        String user = txt_username.getText();
        String pass = txt_password.getText(); 
        String telp = txt_telepon.getText();
        String almt = txt_alamat.getText();
        String level = comboBox_pengguna.getSelectedItem().toString();

        String passwordTerenskripsi = dao.Encrypt.getmd5java(pass);

        mp.setId_pengguna(id);
        mp.setNama_pengguna(nama);
        mp.setUsername(user);
        mp.setPassword(passwordTerenskripsi); 
        mp.setTelp_pengguna(telp);
        mp.setAlamat_pengguna(almt);
        mp.setLevel(level);

        if (btn_tambah2.getText().equals("SIMPAN")) {
            servis.tambahData(mp);
            JOptionPane.showMessageDialog(null, "Mantap! Data berhasil ditambahkan."); // Notif Simpan
        } else if (btn_tambah2.getText().equals("PERBARUI")) {
            servis.perbaruiData(mp);
            JOptionPane.showMessageDialog(null, "Oke! Data berhasil diperbarui."); // Notif Update
        }

        tampilPanel();
        loadData();
        resetForm();
    }
    }//GEN-LAST:event_btn_tambah2ActionPerformed

    private void tbl_pencarianActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_tbl_pencarianActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_tbl_pencarianActionPerformed

    private void tbl_pencarianKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_tbl_pencarianKeyTyped

        String cari = tbl_pencarian.getText();
        List<model_pengguna> list = servis.pencarian(cari);
        tblModel.setData(list);
    }//GEN-LAST:event_tbl_pencarianKeyTyped

    private void tbl_pencarianMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_pencarianMouseClicked
       tbl_pencarian.setText("");
    }//GEN-LAST:event_tbl_pencarianMouseClicked

    private void tbl_barangMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tbl_barangMouseClicked
        int row = tbl_barang.getSelectedRow();
        if (row != -1) {
            model_pengguna mp = tblModel.getData(row);
            
            txt_id.setText(mp.getId_pengguna());
            txt_nama.setText(mp.getNama_pengguna());
            txt_username.setText(mp.getUsername());
            txt_password.setText(mp.getPassword());
            txt_telepon.setText(mp.getTelp_pengguna());
            txt_alamat.setText(mp.getAlamat_pengguna());
            comboBox_pengguna.setSelectedItem(mp.getLevel());
            
            btn_tambah.setText("UBAH"); // Ganti label tombol jadi Ubah
            btn_hapus.setVisible(true);
        }
    }//GEN-LAST:event_tbl_barangMouseClicked

    private void txt_usernameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_usernameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_usernameActionPerformed

    private void txt_passwordActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_passwordActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_passwordActionPerformed

    private void txt_teleponActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_teleponActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_teleponActionPerformed

    private void txt_alamatActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txt_alamatActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txt_alamatActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btn_batal;
    private javax.swing.JButton btn_batal2;
    private javax.swing.JButton btn_hapus;
    private javax.swing.JLabel btn_search;
    private javax.swing.JButton btn_tambah;
    private javax.swing.JButton btn_tambah2;
    private javax.swing.JComboBox<String> comboBox_pengguna;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel label_alamat;
    private javax.swing.JLabel label_id;
    private javax.swing.JLabel label_level;
    private javax.swing.JLabel label_nama;
    private javax.swing.JLabel label_password;
    private javax.swing.JLabel label_telepon;
    private javax.swing.JLabel label_username;
    private javax.swing.JPanel mainPanel;
    private javax.swing.JPanel tambahData;
    private javax.swing.JPanel tampilData;
    private javax.swing.JTable tbl_barang;
    private javax.swing.JTextField tbl_pencarian;
    private javax.swing.JTextField txt_alamat;
    private javax.swing.JTextField txt_id;
    private javax.swing.JTextField txt_nama;
    private javax.swing.JTextField txt_password;
    private javax.swing.JTextField txt_telepon;
    private javax.swing.JTextField txt_username;
    // End of variables declaration//GEN-END:variables

   
}