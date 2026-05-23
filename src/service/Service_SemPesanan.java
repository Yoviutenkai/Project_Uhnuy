/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service;
import java.util.List;
import model.Model_SemPemesanan;
/**
 *
 * @author user
 */
public interface Service_SemPesanan {
    void tambahData (Model_SemPemesanan mod_pesan);
    void perbaruiData (Model_SemPemesanan mod_pesan);
    void hapusData (Model_SemPemesanan mod_pesan);
    
     Model_SemPemesanan getById (String id);
     
     List<Model_SemPemesanan> ambildata();
    
}
