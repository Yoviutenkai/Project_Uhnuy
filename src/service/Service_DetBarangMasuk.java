/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service;

import java.util.List;
import model.Model_DetBarangMasuk;
/**
 *
 * @author user
 */
public interface Service_DetBarangMasuk {
    
    void tambahData (Model_DetBarangMasuk mod_detmasuk);
    void sumTotal (Model_DetBarangMasuk mod_detmasuk);
    void hapusSementara (Model_DetBarangMasuk mod_detmasuk);
    
    Model_DetBarangMasuk getById (String id);
    List<Model_DetBarangMasuk> ambildata(String id);
}
