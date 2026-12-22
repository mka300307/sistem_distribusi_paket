/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistem_distribusi.model;

/**
 *
 * @author attau
 */
public enum KategoriPengantaran {
    REGULER(70, 500),
    CARGO(50, 250),
    BANTER(100, 1000);

    private final double kecepatan;
    private final int tarifPerKm;

    KategoriPengantaran(double kecepatan, int tarifPerKm) {
        this.kecepatan = kecepatan;
        this.tarifPerKm = tarifPerKm;
    }

    public double getKecepatan() {
        return kecepatan;
    }

    public int getTarifPerKm() {
        return tarifPerKm;
    }

    public long hitungHarga(double jarak) {
        return Math.round(jarak * tarifPerKm);
    }
}
