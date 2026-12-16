package com.mycompany.sistem_distribusi.model;


import java.io.Serializable;
import java.time.LocalDateTime;

import com.mycompany.sistem_distribusi.model.enums.StatusPaket;

public class RiwayatStatus implements Serializable {
    private static final long serialVersionUID = 1L;
    private String idRiwayat;
    private String nomorResi;
    private StatusPaket statusSebelumnya;
    private StatusPaket statusBaru;
    private LocalDateTime waktuPerubahan;
    private String keterangan;

    public RiwayatStatus(String idRiwayat, String nomorResi,
                         StatusPaket statusSebelumnya,
                         StatusPaket statusBaru,
                         String keterangan) {
        this.idRiwayat = idRiwayat;
        this.nomorResi = nomorResi;
        this.statusSebelumnya = statusSebelumnya;
        this.statusBaru = statusBaru;
        this.keterangan = keterangan;
        this.waktuPerubahan = LocalDateTime.now();
    }

    public String getIdRiwayat() {
        return idRiwayat;
    }

    public String getNomorResi() {
        return nomorResi;
    }

    public StatusPaket getStatusSebelumnya() {
        return statusSebelumnya;
    }

    public StatusPaket getStatusBaru() {
        return statusBaru;
    }

    public LocalDateTime getWaktuPerubahan() {
        return waktuPerubahan;
    }

    public String getKeterangan() {
        return keterangan;
    }
}
