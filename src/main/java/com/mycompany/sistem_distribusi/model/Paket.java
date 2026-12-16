package com.mycompany.sistem_distribusi.model;
import java.io.Serializable;
import java.time.LocalDateTime;

import com.mycompany.sistem_distribusi.model.enums.StatusPaket;



public class Paket implements Serializable {
    private static final long serialVersionUID = 1L;
    private String nomorResi;
    private Penerima penerima;
    private Vertex vertexTujuan;

    private double berat;
    private double jarakPengiriman;
    private double ongkir;

    private StatusPaket status;
    private Kurir kurir;
    private Penugasan penugasan;

    private LocalDateTime waktuKeberangkatan;
    private LocalDateTime estimasiWaktuTiba;

    public Paket(String nomorResi, Penerima penerima,
                 Vertex vertexTujuan, double berat) {
        this.nomorResi = nomorResi;
        this.penerima = penerima;
        this.vertexTujuan = vertexTujuan;
        this.berat = berat;
        this.status = StatusPaket.DIPROSES;
    }

    public String getNomorResi() {
        return nomorResi;
    }

    public Penerima getPenerima() {
        return penerima;
    }

    public Vertex getVertexTujuan() {
        return vertexTujuan;
    }

    public double getBerat() {
        return berat;
    }

    public double getJarakPengiriman() {
        return jarakPengiriman;
    }

    public double getOngkir() {
        return ongkir;
    }

    public StatusPaket getStatus() {
        return status;
    }

    public Kurir getKurir() {
        return kurir;
    }

    public Penugasan getPenugasan() {
        return penugasan;
    }

    public LocalDateTime getWaktuKeberangkatan() {
        return waktuKeberangkatan;
    }

    public LocalDateTime getEstimasiWaktuTiba() {
        return estimasiWaktuTiba;
    }

    public void setStatus(StatusPaket status) {
        this.status = status;
    }

    public void setKurir(Kurir kurir) {
        this.kurir = kurir;
    }

    public void setPenugasan(Penugasan penugasan) {
        this.penugasan = penugasan;
    }

    public void setJarakPengiriman(double jarak) {
        this.jarakPengiriman = jarak;
    }

    public void setOngkir(double ongkir) {
        this.ongkir = ongkir;
    }

    public void setWaktuKeberangkatan(LocalDateTime waktu) {
        this.waktuKeberangkatan = waktu;
    }

    public void setEstimasiWaktuTiba(LocalDateTime waktu) {
        this.estimasiWaktuTiba = waktu;
    }
}