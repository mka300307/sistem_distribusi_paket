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
public class AutentikasiService {
    private SllKurir daftarKurir;

    public AutentikasiService(SllKurir daftarKurir) {
        this.daftarKurir = daftarKurir;
    }

    public Kurir loginKurir(String username, String password) {
        Kurir kurir = daftarKurir.searchUsername(username);

        if (kurir != null && kurir.login(username, password)) {
            return kurir;
        }

        return null;
    }
}