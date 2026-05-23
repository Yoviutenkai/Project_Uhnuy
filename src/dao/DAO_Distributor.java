/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package dao;

import config.koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.model_distributor;
import service.Service_Distributor;
/**
 *
 * @author user
 */
public class DAO_Distributor implements Service_Distributor {
    
    private Connection conn;

    public DAO_Distributor() {
        conn = koneksi.getConnection();
    }
    
    @Override
    public void tambahData(model_distributor mod_dis) {
        PreparedStatement st = null;
        String sql = "INSERT INTO distributor (id_distributor, nama_distributor, telp_distributor, alamat_distributor) VALUES (?,?,?,?)";
        try {
            st = conn.prepareStatement(sql);
            st.setString(1, mod_dis.getId_distributor());
            st.setString(2, mod_dis.getNama_distributor());
            st.setString(3, mod_dis.getTelp_distributor());
            st.setString(4, mod_dis.getAlamat_distributor());

            st.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(DAO_Distributor.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            if (st != null) {
                try {
                    st.close();
                } catch (SQLException ex) {
                    Logger.getLogger(DAO_Distributor.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }
    
    @Override
    public void perbaruiData(model_distributor mod_dis) {
        PreparedStatement st = null;
        String sql = "UPDATE distributor SET nama_distributor=?, telp_distributor=?, alamat_distributor=? WHERE id_distributor=?";
        try {
            st = conn.prepareStatement(sql);
            st.setString(1, mod_dis.getNama_distributor());
            st.setString(2, mod_dis.getTelp_distributor());
            st.setString(3, mod_dis.getAlamat_distributor());
            st.setString(4, mod_dis.getId_distributor());

            st.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(DAO_Distributor.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            if (st != null) {
                try {
                    st.close();
                } catch (SQLException ex) {
                    Logger.getLogger(DAO_Distributor.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }
    
    @Override
    public void hapusData(model_distributor mod_dis) {
        PreparedStatement st = null;
        String sql = "DELETE FROM distributor WHERE id_distributor=?";
        try {
            st = conn.prepareStatement(sql);
            st.setString(1, mod_dis.getId_distributor());

            st.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(DAO_Distributor.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            if (st != null) {
                try {
                    st.close();
                } catch (SQLException ex) {
                    Logger.getLogger(DAO_Distributor.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }
    
    @Override
    public List<model_distributor> ambildata() { // Tambahin <model_distributor>
    PreparedStatement st = null;
    List<model_distributor> list = new ArrayList<>(); // Tambahin generic di sini juga
    ResultSet rs = null;
        String sql = "SELECT * FROM distributor";
        try {
            st = conn.prepareStatement(sql);
            rs = st.executeQuery();
            while (rs.next()) {
                model_distributor md = new model_distributor();
                md.setId_distributor(rs.getString("id_distributor"));
                md.setNama_distributor(rs.getString("nama_distributor"));
                md.setTelp_distributor(rs.getString("telp_distributor"));
                md.setAlamat_distributor(rs.getString("alamat_distributor"));

                list.add(md);
            }
        } catch (SQLException ex) {
            Logger.getLogger(DAO_Distributor.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            if (st != null) {
                try {
                    st.close();
                } catch (SQLException ex) {
                    Logger.getLogger(DAO_Distributor.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
            if (rs != null) {
                try {
                    rs.close();
                } catch (SQLException ex) {
                    Logger.getLogger(DAO_Distributor.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
        return list;
    }
    
    @Override
    public List<model_distributor> pencarian(String id) { // Tambahin <model_distributor>
    PreparedStatement st = null;
    List<model_distributor> list = new ArrayList<>(); // Tambahin generic
    ResultSet rs = null;
        String sql = "SELECT * FROM distributor WHERE id_distributor LIKE ? OR nama_distributor LIKE ?";
        try {
            st = conn.prepareStatement(sql);
            st.setString(1, "%" + id + "%");
            st.setString(2, "%" + id + "%");
            
            rs = st.executeQuery();
            while (rs.next()) {
                model_distributor md = new model_distributor();
                md.setId_distributor(rs.getString("id_distributor"));
                md.setNama_distributor(rs.getString("nama_distributor"));
                md.setTelp_distributor(rs.getString("telp_distributor"));
                md.setAlamat_distributor(rs.getString("alamat_distributor"));

                list.add(md);
            }
        } catch (SQLException ex) {
            Logger.getLogger(DAO_Distributor.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            // ... (tutup resource sama kayak ambildata)
        }
        return list;
    }
    
    @Override
    public String nomor() {
        PreparedStatement st = null;
        ResultSet rs = null;
        String urutan = null;
        
        // Logic auto number (DS001, DS002, dst)
        String sql = "SELECT RIGHT(id_distributor, 3) AS Nomor FROM distributor ORDER BY id_distributor DESC LIMIT 1";
        try {
            st = conn.prepareStatement(sql);
            rs = st.executeQuery();
            if (rs.next()) {
                int no = rs.getInt("Nomor");
                no++;
                urutan = "DS" + String.format("%03d", no);
            } else {
                urutan = "DS001";
            }
        } catch (SQLException ex) {
            Logger.getLogger(DAO_Distributor.class.getName()).log(Level.SEVERE, null, ex);
        }
        return urutan;
    }
    
    public model_distributor getById(String id) {
        // Ini opsional kalau butuh ambil 1 data spesifik pake ID
        return null; 
    }
}