/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service;
import java.util.List;
import model.Model_SemBarangKeluar;
/**
 *
 * @author user
 */
public interface Service_SemBarangKeluar {
    void tambahData (Model_SemBarangKeluar mod_keluar);
    void perbaruiData (Model_SemBarangKeluar mod_keluar);
    void hapusData (Model_SemBarangKeluar mod_keluar);
    
    Model_SemBarangKeluar getById (String id);
     
    List<Model_SemBarangKeluar> ambildata();
}
