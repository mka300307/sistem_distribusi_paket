package com.mycompany.sistem_distribusi.model;

import java.io.Serializable;
import java.util.LinkedList;

import com.mycompany.sistem_distribusi.model.enums.KategoriKurir;
import com.mycompany.sistem_distribusi.model.enums.StatusKurir;

public class Kurir implements Serializable {
    private static final long serialVersionUID = 1L;
    private String idKurir;
    private String nama;
    private KategoriKurir kategori;
    private StatusKurir statusKetersediaan;

    private LinkedList<Paket> daftarPaket;

    public Kurir(String idKurir, String nama, String wilayah,
            KategoriKurir kategori) {
        this.idKurir = idKurir;
        this.nama = nama;
        this.kategori = kategori;
        this.statusKetersediaan = StatusKurir.TERSEDIA;
        this.daftarPaket = new LinkedList<>();
    }

    public String getIdKurir() {
        return idKurir;
    }

    public String getNama() {
        return nama;
    }


    public KategoriKurir getKategori() {
        return kategori;
    }

    public StatusKurir getStatusKetersediaan() {
        return statusKetersediaan;
    }

    public LinkedList<Paket> getDaftarPaket() {
        return new LinkedList<>(daftarPaket);
    }

    public void setStatusKetersediaan(StatusKurir status) {
        this.statusKetersediaan = status;
    }
}