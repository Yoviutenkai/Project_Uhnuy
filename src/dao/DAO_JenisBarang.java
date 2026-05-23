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
import model.model_jenisbarang;
import service.Service_JenisBarang;

public class DAO_JenisBarang implements Service_JenisBarang {
    private Connection conn;

    public DAO_JenisBarang() {
        conn = koneksi.getConnection();
    }

    @Override
    public List<model_jenisbarang> ambildata() {
        PreparedStatement st = null;
        List<model_jenisbarang> list = new ArrayList<>();
        ResultSet rs = null;
        String sql = "SELECT * FROM jenis_barang";
        try {
            st = conn.prepareStatement(sql);
            rs = st.executeQuery();
            while(rs.next()) {
                model_jenisbarang mjb = new model_jenisbarang();
                mjb.setKode_jenis(rs.getString("kode_jenis"));
                mjb.setNama_jenis(rs.getString("nama_jenis"));
                list.add(mjb);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); if (st != null) st.close(); } catch (SQLException e) {}
        }
        return list;
    }

    @Override
    public void tambahData(model_jenisbarang mod_jenbar) {
        PreparedStatement st = null;
        String sql = "INSERT INTO jenis_barang (kode_jenis, nama_jenis) VALUES (?,?)";
        try {
            st = conn.prepareStatement(sql);
            st.setString(1, mod_jenbar.getKode_jenis());
            st.setString(2, mod_jenbar.getNama_jenis());
            st.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try { if (st != null) st.close(); } catch (SQLException e) {}
        }
    }

    @Override
    public void perbaruiData(model_jenisbarang mod_jenbar) {
        PreparedStatement st = null;
        String sql = "UPDATE jenis_barang SET nama_jenis=? WHERE kode_jenis=?";
        try {
            st = conn.prepareStatement(sql);
            st.setString(1, mod_jenbar.getNama_jenis());
            st.setString(2, mod_jenbar.getKode_jenis());
            st.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try { if (st != null) st.close(); } catch (SQLException e) {}
        }
    }

    @Override
    public void hapusData(model_jenisbarang mod_jenbar) {
        PreparedStatement st = null;
        String sql = "DELETE FROM jenis_barang WHERE kode_jenis=?";
        try {
            st = conn.prepareStatement(sql);
            st.setString(1, mod_jenbar.getKode_jenis());
            st.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try { if (st != null) st.close(); } catch (SQLException e) {}
        }
    }

    @Override
    public List<model_jenisbarang> pencarian(String id) {
        PreparedStatement st = null;
        List<model_jenisbarang> list = new ArrayList<>();
        ResultSet rs = null;
        String sql = "SELECT * FROM jenis_barang WHERE kode_jenis LIKE ? OR nama_jenis LIKE ?";
        try {
            st = conn.prepareStatement(sql);
            st.setString(1, "%" + id + "%");
            st.setString(2, "%" + id + "%");
            rs = st.executeQuery();
            while(rs.next()) {
                model_jenisbarang mjb = new model_jenisbarang();
                mjb.setKode_jenis(rs.getString("kode_jenis"));
                mjb.setNama_jenis(rs.getString("nama_jenis"));
                list.add(mjb);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); if (st != null) st.close(); } catch (SQLException e) {}
        }
        return list;
    }

    @Override
    public String nomor() {
        PreparedStatement st = null;
        ResultSet rs = null;
        String urut = null;
        String sql = "SELECT RIGHT(kode_jenis, 3) AS Nomor FROM jenis_barang ORDER BY kode_jenis DESC LIMIT 1";
        try {
            st = conn.prepareStatement(sql);
            rs = st.executeQuery();
            if (rs.next()) {
                int no = rs.getInt("Nomor");
                no++;
                urut = "JB" + String.format("%03d", no);
            } else {
                urut = "JB001";
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); if (st != null) st.close(); } catch (SQLException e) {}
        }
        return urut;
    }

    @Override
    public model_jenisbarang getById(String id) {
        return null; // Bisa diisi nanti kalau butuh spesifik 1 data
    }

    @Override
    public boolean validasiNamaJenisBarang(model_jenisbarang mod_jenbar) {
        return false; // Bisa diisi untuk cek duplikasi nama
    }
}