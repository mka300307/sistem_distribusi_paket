package com.mycompany.sistem_distribusi.model;


import java.io.Serializable;
import java.time.LocalDateTime;

import com.mycompany.sistem_distribusi.model.enums.StatusPenugasan;

public class Penugasan implements Serializable {
    private static final long serialVersionUID = 1L;
    private String idPenugasan;
    private Kurir kurir;

    private double totalJarak;

    private LocalDateTime waktuPenugasan;
    private LocalDateTime waktuKeberangkatan;
    private LocalDateTime estimasiWaktuKembali;

    private StatusPenugasan status;

    public Penugasan(String idPenugasan, Kurir kurir) {
        this.idPenugasan = idPenugasan;
        this.kurir = kurir;
        this.totalJarak = 0;
        this.waktuPenugasan = LocalDateTime.now();
        this.status = StatusPenugasan.MENUNGGU_KONFIRMASI;
    }

    public String getIdPenugasan() {
        return idPenugasan;
    }

    public Kurir getKurir() {
        return kurir;
    }

    public double getTotalJarak() {
        return totalJarak;
    }

    public LocalDateTime getWaktuPenugasan() {
        return waktuPenugasan;
    }

    public LocalDateTime getWaktuKeberangkatan() {
        return waktuKeberangkatan;
    }

    public LocalDateTime getEstimasiWaktuKembali() {
        return estimasiWaktuKembali;
    }

    public StatusPenugasan getStatus() {
        return status;
    }

    public void setTotalJarak(double totalJarak) {
        this.totalJarak = totalJarak;
    }

    public void setStatus(StatusPenugasan status) {
        this.status = status;
    }

    public void setWaktuKeberangkatan(LocalDateTime waktu) {
        this.waktuKeberangkatan = waktu;
    }

    public void setEstimasiWaktuKembali(LocalDateTime waktu) {
        this.estimasiWaktuKembali = waktu;
    }
}
