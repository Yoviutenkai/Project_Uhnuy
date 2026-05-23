package dao;

import config.koneksi;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException; // Tambahin import ini biar gak error
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import project_uhnuy.Menu_Utama;
import model.model_login;
import service.Service_Login;
import view.form_login;

/**
 *
 * @author user
 */
public class DAO_Login implements Service_Login {
    
    private Connection conn;
    
    public DAO_Login(){
        conn = koneksi.getConnection();
    }

    @Override
    public void prosesLogin(model_login mod_login) {
        PreparedStatement st = null;
        ResultSet rs = null;
        String Id = null;
        String Nama = null;
        String Level2 = null;
        
        // Perbaikan Query (Pastikan getter di model_login namanya sesuai)
        // Samakan dengan method yang ada di model_login kamu
        String sql = "SELECT * FROM pengguna WHERE (id_pengguna='"+mod_login.getId_pengguna()+"' "
                + "OR username='"+mod_login.getUsername()+"') "
                + "AND password='"+Encrypt.getmd5java(mod_login.getPassword())+"'";
    
        try {
            st = conn.prepareStatement(sql);
            rs = st.executeQuery();
            
            if(rs.next()){
                Id = rs.getString("id_pengguna");
                Nama = rs.getString("nama_pengguna"); // Benerin kutip di sini
                Level2 = rs.getString("level"); // Hapus kelebihan kurung
                
                Menu_Utama menu = new Menu_Utama(Id, Nama, Level2);
                menu.setVisible(true);
                menu.revalidate();
                
                form_login.tutup = true; // Langsung panggil variabel staticnya
            } else {
                // Hapus tanda kutip di null
                JOptionPane.showMessageDialog(null, "Username dan Password salah", "Pesan", JOptionPane.INFORMATION_MESSAGE);
                form_login.tutup = false;
            }
        } catch(SQLException ex) {
            Logger.getLogger(DAO_Login.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            if(st != null) {
                try {
                    st.close();
                } catch(SQLException ex) {
                    Logger.getLogger(DAO_Login.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }
}