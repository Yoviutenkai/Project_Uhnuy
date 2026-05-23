package dao;

import config.koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.model_barang;
import model.model_jenisbarang;
import service.Service_Barang;

public class DAO_Barang implements Service_Barang {

    private Connection conn;

    public DAO_Barang() {
        conn = koneksi.getConnection();
    }

    @Override
    public void tambahData(model_barang mb) {
        PreparedStatement st = null;
        String sql = "INSERT INTO barang (kode_barang, kode_jenis, nama_barang, satuan, harga, stok) VALUES (?,?,?,?,?,?)";
        try {
            st = conn.prepareStatement(sql);
            st.setString(1, mb.getKode_barang());
            st.setString(2, mb.getJns_barang().getKode_jenis());
            st.setString(3, mb.getNama_barang());
            st.setString(4, mb.getSatuan());
            st.setDouble(5, mb.getHarga());
            st.setInt(6, mb.getStok());
            st.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Gagal Simpan: " + e.getMessage());
        } finally {
            if (st != null) { try { st.close(); } catch (SQLException e) {} }
        }
    }

    @Override
    public void perbaruiData(model_barang mb) {
        PreparedStatement st = null;
        String sql = "UPDATE barang SET kode_jenis=?, nama_barang=?, satuan=?, harga=?, stok=? WHERE kode_barang=?";
        try {
            st = conn.prepareStatement(sql);
            st.setString(1, mb.getJns_barang().getKode_jenis());
            st.setString(2, mb.getNama_barang());
            st.setString(3, mb.getSatuan());
            st.setDouble(4, mb.getHarga());
            st.setInt(5, mb.getStok());
            st.setString(6, mb.getKode_barang());
            st.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Gagal Update: " + e.getMessage());
        } finally {
            if (st != null) { try { st.close(); } catch (SQLException e) {} }
        }
    }

    @Override
    public void hapusData(model_barang mod_bar) {
        PreparedStatement st = null;
        String sql = "DELETE FROM barang WHERE kode_barang=?";
        try {
            st = conn.prepareStatement(sql);
            st.setString(1, mod_bar.getKode_barang());
            st.executeUpdate();
        } catch (SQLException ex) {
            java.util.logging.Logger.getLogger(DAO_Barang.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } finally {
            if (st != null) { try { st.close(); } catch (SQLException ex) {} }
        }
    }

    @Override
    public model_barang getById(String id) {
        return null; // Bisa diimplementasikan nanti kalau butuh
    }

    @Override
    public List<model_barang> ambildata() {
        PreparedStatement st = null;
        List<model_barang> list = new ArrayList<>();
        ResultSet rs = null;
        String sql = "SELECT bg.kode_barang, bg.kode_jenis, jb.nama_jenis, bg.nama_barang, bg.satuan, bg.harga, bg.stok "
                   + "FROM barang bg "
                   + "INNER JOIN jenis_barang jb ON jb.kode_jenis = bg.kode_jenis";
        try {
            st = conn.prepareStatement(sql);
            rs = st.executeQuery();
            while(rs.next()) {
                model_barang mb = new model_barang();
                model_jenisbarang mjb = new model_jenisbarang();
                mb.setKode_barang(rs.getString("kode_barang"));
                mjb.setKode_jenis(rs.getString("kode_jenis"));
                mjb.setNama_jenis(rs.getString("nama_jenis"));
                mb.setJns_barang(mjb);
                mb.setNama_barang(rs.getString("nama_barang"));
                mb.setSatuan(rs.getString("satuan"));
                mb.setHarga(rs.getDouble("harga"));
                mb.setStok(rs.getInt("stok"));
                list.add(mb);
            }
        } catch (SQLException ex) {
            System.out.println("Gagal Ambil Data: " + ex.getMessage());
        } finally {
            try { if(rs!=null) rs.close(); if(st!=null) st.close(); } catch (SQLException ex) {}
        }
        return list;
    }

    @Override
    public List<model_barang> pencarian(String id) {
        PreparedStatement st = null;
        List<model_barang> list = new ArrayList<>();
        ResultSet rs = null;
        String sql = "SELECT bg.kode_barang, bg.kode_jenis, jb.nama_jenis, bg.nama_barang, bg.satuan, bg.harga, bg.stok "
                   + "FROM barang bg "
                   + "INNER JOIN jenis_barang jb ON jb.kode_jenis = bg.kode_jenis "
                   + "WHERE bg.kode_barang LIKE ? OR bg.nama_barang LIKE ?";
        try {
            st = conn.prepareStatement(sql);
            st.setString(1, "%" + id + "%");
            st.setString(2, "%" + id + "%");
            rs = st.executeQuery();
            while(rs.next()) {
                model_barang mb = new model_barang();
                model_jenisbarang mjb = new model_jenisbarang();
                mb.setKode_barang(rs.getString("kode_barang"));
                mjb.setKode_jenis(rs.getString("kode_jenis"));
                mjb.setNama_jenis(rs.getString("nama_jenis"));
                mb.setJns_barang(mjb);
                mb.setNama_barang(rs.getString("nama_barang"));
                mb.setSatuan(rs.getString("satuan"));
                mb.setHarga(rs.getDouble("harga"));
                mb.setStok(rs.getInt("stok"));
                list.add(mb);
            }
        } catch (SQLException ex) {
            System.out.println("Gagal Cari Data: " + ex.getMessage());
        } finally {
            try { if(rs!=null) rs.close(); if(st!=null) st.close(); } catch (SQLException ex) {}
        }
        return list;
    }

    @Override
    public String nomor() {
        PreparedStatement st = null;
        ResultSet rs = null;
        String urutan = null;
        String sql = "SELECT RIGHT(kode_barang, 3) AS Nomor FROM barang ORDER BY kode_barang DESC LIMIT 1";
        try {
            st = conn.prepareStatement(sql);
            rs = st.executeQuery();
            if (rs.next()) {
                int no = rs.getInt("Nomor") + 1;
                urutan = String.format("B%03d", no);
            } else {
                urutan = "B001";
            }
        } catch (SQLException e) {
            System.out.println("Gagal Buat Nomor: " + e.getMessage());
        } finally {
            try { if(rs!=null) rs.close(); if(st!=null) st.close(); } catch (SQLException ex) {}
        }
        return urutan;
    }

    // Method yang belum dipakai tapi wajib ada karena Interface
    @Override public List<model_barang> ambildata2() { return new ArrayList<>(); }
    public List<model_barang> pencarian2(String id) { return new ArrayList<>(); } // Tambahin (String id)
    @Override public String nomor2() { return null; }

    @Override
    public List<model_barang> pencarian2() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
}