/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;

/**
 *
 * @author user
 */
public class Model_SemBarangKeluar {
    private model_barang mod_barang;
    private Model_DetBarangKeluar mod_detkeluar;

    public model_barang getMod_barang() {
        return mod_barang;
    }

    public void setMod_barang(model_barang mod_barang) {
        this.mod_barang = mod_barang;
    }

    public Model_DetBarangKeluar getMod_detkeluar() {
        return mod_detkeluar;
    }

    public void setMod_detkeluar(Model_DetBarangKeluar mod_detkeluar) {
        this.mod_detkeluar = mod_detkeluar;
    }

    
}
