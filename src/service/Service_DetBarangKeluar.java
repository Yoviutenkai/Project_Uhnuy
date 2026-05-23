/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service;

import java.util.List;
import model.Model_DetBarangKeluar;
/**
 *
 * @author user
 */
public interface Service_DetBarangKeluar {
    void tambahData (Model_DetBarangKeluar mod_detkeluar);
    void sumTotal (Model_DetBarangKeluar mod_detkeluar);
    void hapusSementara (Model_DetBarangKeluar mod_detkeluar);
    
    Model_DetBarangKeluar getById (String id);
    List<Model_DetBarangKeluar> ambildata();
    List<Model_DetBarangKeluar> pencarian(String id);
}
