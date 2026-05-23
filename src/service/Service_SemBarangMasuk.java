/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service;
import java.util.List;
import model.Model_SemBarangMasuk;
/**
 *
 * @author user
 */
public interface Service_SemBarangMasuk {
    void tambahData (Model_SemBarangMasuk mod_masuk);
    void perbaruiData (Model_SemBarangMasuk mod_masuk);
    void hapusData (Model_SemBarangMasuk mod_masuk);
    
    Model_SemBarangMasuk getById (String id);
     
    List<Model_SemBarangMasuk> ambildata();
}
