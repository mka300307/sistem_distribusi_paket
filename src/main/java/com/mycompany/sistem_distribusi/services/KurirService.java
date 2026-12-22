/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistem_distribusi.services;

import com.mycompany.sistem_distribusi.model.Kurir;
import com.mycompany.sistem_distribusi.strukturdata.SllKurir;

/**
 *
 * @author attau
 */

public class KurirService {

    private SllKurir daftarKurir;

    public KurirService(SllKurir daftarKurir) {
        this.daftarKurir = daftarKurir;
    }

    public Kurir tambahKurir(String nama, String username,
            String password) {

        if (daftarKurir.searchUsername(username) != null) {
            return null;
        }

        Kurir kurir = new Kurir(nama, username, password);

        daftarKurir.insertLast(kurir);

        return kurir;
    }

    public Kurir cariKurir(String idKurir) {
        return daftarKurir.search(idKurir);
    }

    public void tampilkanKurir() {
        daftarKurir.printAll();
    }
}