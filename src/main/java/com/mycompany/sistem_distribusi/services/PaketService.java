/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistem_distribusi.services;

import com.mycompany.sistem_distribusi.model.KategoriPengantaran;
import com.mycompany.sistem_distribusi.model.Kurir;
import com.mycompany.sistem_distribusi.model.Paket;
import com.mycompany.sistem_distribusi.model.Vertex;
import com.mycompany.sistem_distribusi.model.enums.StatusPaket;
import com.mycompany.sistem_distribusi.strukturdata.NodeKurir;
import com.mycompany.sistem_distribusi.strukturdata.NodePaket;
import com.mycompany.sistem_distribusi.strukturdata.SllKurir;
import com.mycompany.sistem_distribusi.strukturdata.SllPaket;

/**
 *
 * @author attau
 */

public class PaketService {

    private SllPaket daftarPaket;
    private SllKurir daftarKurir;
    private KurirService kurirService;

    public PaketService(SllPaket daftarPaket, SllKurir daftarKurir) {
        this.daftarPaket = daftarPaket;
        this.daftarKurir = daftarKurir;
        this.kurirService = new KurirService(daftarKurir);
    }

    public Paket buatPaket(
            String namaPenerima,
            double jarak,
            double berat,
            Vertex tujuan,
            KategoriPengantaran kategori,
            String idKurir) {

        Kurir kurir = daftarKurir.search(idKurir);

        if (kurir == null || jarak <= 0 || berat <= 0
                || tujuan == null || kategori == null) {
            return null;
        }

        Paket paket = new Paket(
                namaPenerima,
                jarak,
                berat,
                tujuan,
                kategori);

        paket.tugaskanKeKurir(idKurir);

        daftarPaket.insertLast(paket);
        kurir.getDaftarPaket().insertLast(paket);

        return paket;
    }

    public boolean terimaPaket(String idKurir, String idPaket) {
        Kurir kurir = kurirService.cariKurir(idKurir);
        Paket paket = daftarPaket.search(idPaket);

        if (kurir == null || paket == null) {
            return false;
        }

        if (!idKurir.equals(paket.getIdKurir())) {
            return false;
        }

        if (paket.getStatus() != StatusPaket.DIPROSES) {
            return false;
        }

        return kurir.terimaPaket(paket);
    }

    public boolean tolakPaket(String idKurir, String idPaket) {
        Kurir kurir = kurirService.cariKurir(idKurir);
        Paket paket = daftarPaket.search(idPaket);

        if (kurir == null || paket == null) {
            return false;
        }

        if (!idKurir.equals(paket.getIdKurir())) {
            return false;
        }

        if (paket.getStatus() != StatusPaket.DIPROSES) {
            return false;
        }

        // Lepaskan penugasan kurir.
        paket.lepasDariKurir();

        // Hapus paket dari daftar milik kurir.
        return kurir.getDaftarPaket().remove(idPaket);
    }

    public Paket cekResi(String idPaket) {
        Paket paket = daftarPaket.search(idPaket);

        if (paket != null) {
            paket.periksaStatusOtomatis();
        }

        return paket;
    }

    public void tampilkanSemuaPaket() {
        daftarPaket.printAll();
    }

    public void tampilkanPaketKurir(String idKurir) {
        Kurir kurir = daftarKurir.search(idKurir);

        if (kurir == null) {
            System.out.println("Kurir tidak ditemukan.");
            return;
        }

        kurir.getDaftarPaket().printAll();
    }

    public void periksaSemuaPaket() {
        NodePaket bantuPaket = daftarPaket.getHead();

        while (bantuPaket != null) {
            bantuPaket.getData().periksaStatusOtomatis();
            bantuPaket = bantuPaket.getBerikut();
        }

        NodeKurir bantuKurir = daftarKurir.getHead();

        while (bantuKurir != null) {
            bantuKurir.getData().perbaruiStatusPengiriman();
            bantuKurir = bantuKurir.getBerikut();
        }
    }
    
    
    public boolean tugaskanUlangPaket(String idPaket, String idKurirBaru) {

        Paket paket = daftarPaket.search(idPaket);
        Kurir kurirBaru = daftarKurir.search(idKurirBaru);

        // Validasi paket dan kurir
        if (paket == null || kurirBaru == null) {
            return false;
        }

        // Paket hanya boleh ditugaskan ulang jika masih diproses
        if (paket.getStatus() != StatusPaket.DIPROSES) {
            return false;
        }

        // Pastikan paket belum ditugaskan ke kurir lain
        if (paket.getIdKurir() != null) {
            return false;
        }

        // Periksa apakah kurir baru sudah memiliki paket ini
        if (kurirBaru.getDaftarPaket().search(idPaket) != null) {
            return false;
        }

        // Tetapkan kurir baru
        paket.tugaskanKeKurir(idKurirBaru);

        // Masukkan paket ke daftar paket kurir baru
        kurirBaru.getDaftarPaket().insertLast(paket);

        return true;
    }

}

