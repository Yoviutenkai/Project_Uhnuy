/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package service;

import java.util.List;
import model.Model_Pemesanan;
/**
 *
 * @author user
 */
public interface Service_Pemesanan {
    void tambahData (Model_Pemesanan mod_pesan);
   
     Model_Pemesanan getById (String id);
     
     List<Model_Pemesanan> ambildata();
     List<Model_Pemesanan> pencarian(String id);
}
