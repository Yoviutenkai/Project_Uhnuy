package dao;

import config.koneksi; // Sesuaikan dengan nama class koneksimu
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.model_pengguna;
import service.Service_Pengguna;

public class DAO_Pengguna implements Service_Pengguna {

    private Connection conn;

    public DAO_Pengguna() {
        conn = koneksi.getConnection(); // Ambil koneksi database
    }

    @Override
    public void tambahData(model_pengguna mod_pengguna) {
        PreparedStatement st = null;
        String sql = "INSERT INTO pengguna (id_pengguna, nama_pengguna, username, password, telp_pengguna, alamat_pengguna, level) VALUES (?,?,?,?,?,?,?)";
        try {
            st = conn.prepareStatement(sql);
            st.setString(1, mod_pengguna.getId_pengguna());
            st.setString(2, mod_pengguna.getNama_pengguna());
            st.setString(3, mod_pengguna.getUsername());
            st.setString(4, mod_pengguna.getPassword());
            st.setString(5, mod_pengguna.getTelp_pengguna());
            st.setString(6, mod_pengguna.getAlamat_pengguna());
            st.setString(7, mod_pengguna.getLevel());

            st.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(DAO_Pengguna.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            if (st != null) {
                try {
                    st.close();
                } catch (SQLException ex) {
                    Logger.getLogger(DAO_Pengguna.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }

    @Override
    public void perbaruiData(model_pengguna mod_pengguna) {
        PreparedStatement st = null;
        String sql = "UPDATE pengguna SET nama_pengguna=?, username=?, password=?, telp_pengguna=?, alamat_pengguna=?, level=? WHERE id_pengguna=?";
        try {
            st = conn.prepareStatement(sql);
            st.setString(1, mod_pengguna.getNama_pengguna());
            st.setString(2, mod_pengguna.getUsername());
            st.setString(3, mod_pengguna.getPassword());
            st.setString(4, mod_pengguna.getTelp_pengguna());
            st.setString(5, mod_pengguna.getAlamat_pengguna());
            st.setString(6, mod_pengguna.getLevel());
            st.setString(7, mod_pengguna.getId_pengguna());

            st.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(DAO_Pengguna.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            if (st != null) {
                try {
                    st.close();
                } catch (SQLException ex) {
                    Logger.getLogger(DAO_Pengguna.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }

    @Override
    public void hapusData(model_pengguna mod_pengguna) {
        PreparedStatement st = null;
        String sql = "DELETE FROM pengguna WHERE id_pengguna=?";
        try {
            st = conn.prepareStatement(sql);
            st.setString(1, mod_pengguna.getId_pengguna());
            st.executeUpdate();
        } catch (SQLException ex) {
            Logger.getLogger(DAO_Pengguna.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            if (st != null) {
                try {
                    st.close();
                } catch (SQLException ex) {
                    Logger.getLogger(DAO_Pengguna.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }

    @Override
    public List<model_pengguna> ambildata() {
        PreparedStatement st = null;
        List list = new ArrayList();
        ResultSet rs = null;
        String sql = "SELECT * FROM pengguna";
        try {
            st = conn.prepareStatement(sql);
            rs = st.executeQuery();
            while (rs.next()) {
                model_pengguna mp = new model_pengguna();
                mp.setId_pengguna(rs.getString("id_pengguna"));
                mp.setNama_pengguna(rs.getString("nama_pengguna"));
                mp.setUsername(rs.getString("username"));
                mp.setPassword(rs.getString("password"));
                mp.setTelp_pengguna(rs.getString("telp_pengguna"));
                mp.setAlamat_pengguna(rs.getString("alamat_pengguna"));
                mp.setLevel(rs.getString("level"));
                list.add(mp);
            }
        } catch (SQLException ex) {
            Logger.getLogger(DAO_Pengguna.class.getName()).log(Level.SEVERE, null, ex);
        }
        return list;
    }

    @Override
    public List<model_pengguna> pencarian(String id) {
        PreparedStatement st = null;
        List list = new ArrayList();
        ResultSet rs = null;
        String sql = "SELECT * FROM pengguna WHERE id_pengguna LIKE ? OR nama_pengguna LIKE ? OR username LIKE ?";
        try {
            st = conn.prepareStatement(sql);
            st.setString(1, "%" + id + "%");
            st.setString(2, "%" + id + "%");
            st.setString(3, "%" + id + "%");
            rs = st.executeQuery();
            while (rs.next()) {
                model_pengguna mp = new model_pengguna();
                mp.setId_pengguna(rs.getString("id_pengguna"));
                mp.setNama_pengguna(rs.getString("nama_pengguna"));
                mp.setUsername(rs.getString("username"));
                mp.setPassword(rs.getString("password"));
                mp.setTelp_pengguna(rs.getString("telp_pengguna"));
                mp.setAlamat_pengguna(rs.getString("alamat_pengguna"));
                mp.setLevel(rs.getString("level"));
                list.add(mp);
            }
        } catch (SQLException ex) {
            Logger.getLogger(DAO_Pengguna.class.getName()).log(Level.SEVERE, null, ex);
        }
        return list;
    }

    @Override
    public String nomor() {
        PreparedStatement st = null;
        ResultSet rs = null;
        String urutan = null;
        // Logika auto-number: USR001, USR002, dst
        String sql = "SELECT RIGHT(id_pengguna, 3) AS Nomor FROM pengguna ORDER BY id_pengguna DESC LIMIT 1";
        try {
            st = conn.prepareStatement(sql);
            rs = st.executeQuery();
            if (rs.next()) {
                int no = rs.getInt("Nomor");
                no++;
                urutan = "USR" + String.format("%03d", no);
            } else {
                urutan = "USR001";
            }
        } catch (SQLException ex) {
            Logger.getLogger(DAO_Pengguna.class.getName()).log(Level.SEVERE, null, ex);
        }
        return urutan;
    }

    @Override
    public model_pengguna getById(String id) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }
}