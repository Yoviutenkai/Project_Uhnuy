/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service;

import java.util.List;
import model.Model_DetPemesanan;
/**
 *
 * @author user
 */
public interface Service_DetPemesanan {
    void tambahData (Model_DetPemesanan mod_detpesan);
    void sumTotal (Model_DetPemesanan mod_detpesan);
    void hapusSementara (Model_DetPemesanan mod_detpesan);
    
    Model_DetPemesanan getById (String id);
    
    List<Model_DetPemesanan> ambildata();
    List<Model_DetPemesanan> pencarian(String id);

}
