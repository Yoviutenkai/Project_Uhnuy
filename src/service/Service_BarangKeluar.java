/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service;

import java.util.List;
import model.model_barangkeluar;

/**
 *
 * @author user
 */
public interface Service_BarangKeluar {
    void tambahData (model_barangkeluar mod_keluar);
    
    model_barangkeluar getById (String id);
    List<model_barangkeluar> ambildata();
    List<model_barangkeluar> pencarian(String id);
    String nomor();
}
