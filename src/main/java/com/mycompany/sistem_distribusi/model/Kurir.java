package com.mycompany.sistem_distribusi.model;

import com.mycompany.sistem_distribusi.model.enums.StatusKurir;
import com.mycompany.sistem_distribusi.model.enums.StatusPaket;
import com.mycompany.sistem_distribusi.strukturdata.NodePaket;
import com.mycompany.sistem_distribusi.strukturdata.SllPaket;
import java.io.Serializable;


public class Kurir implements Serializable {

    private static int nomorUrut = 1;
    private static final long serialVersionUID = 1L;
    private final String idKurir;
    private String nama;
    private String username;
    private String password;
    private StatusKurir status;
    private SllPaket daftarPaket;

    public Kurir(String nama, String username, String password) {
        this.idKurir = String.format("KRR%03d", nomorUrut++);
        this.nama = nama;
        this.username = username;
        this.password = password;
        this.status = StatusKurir.TERSEDIA;
        this.daftarPaket = new SllPaket();
    }

    public boolean login(String username, String password) {
        return this.username.equals(username)
                && this.password.equals(password);
    }

    public boolean terimaPaket(Paket paket) {
        if (paket == null
                || !idKurir.equals(paket.getIdKurir())
                || paket.getStatus() != StatusPaket.DIPROSES) {
            return false;
        }

        boolean berhasil = paket.terima();

        if (berhasil) {
            status = StatusKurir.MENGANTAR;
        }

        return berhasil;
    }

    public void perbaruiStatusPengiriman() {
        boolean masihMengantar = false;

        NodePaket bantu = daftarPaket.getHead();

        while (bantu != null) {
            if (bantu.getData().getStatus() == StatusPaket.DIANTAR) {
                masihMengantar = true;
                break;
            }

            bantu = bantu.getBerikut();
        }

        status = masihMengantar
                ? StatusKurir.MENGANTAR
                : StatusKurir.TERSEDIA;
    }

    public String getIdKurir() {
        return idKurir;
    }

    public String getNama() {
        return nama;
    }

    public String getUsername() {
        return username;
    }

    public StatusKurir getStatus() {
        return status;
    }

    public SllPaket getDaftarPaket() {
        return daftarPaket;
    }
    
    public static void setNomorUrut(int nomor) {
        nomorUrut = nomor;
    }
    
    @Override
    public String toString() {
        return idKurir + " - " + nama;
    }
}