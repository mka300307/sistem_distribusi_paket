package com.mycompany.sistem_distribusi.model;


import java.time.LocalDateTime;

public class Penilaian {
    private String idPenilaian;
    private String nomorResi;
    private Kurir kurir;
    private int rating;
    private boolean adaKeluhan;
    private String komentar;
    private LocalDateTime waktuPenilaian;

    public Penilaian(String idPenilaian, String nomorResi,
                     Kurir kurir, int rating,
                     boolean adaKeluhan, String komentar) {
        this.idPenilaian = idPenilaian;
        this.nomorResi = nomorResi;
        this.kurir = kurir;
        this.rating = rating;
        this.adaKeluhan = adaKeluhan;
        this.komentar = komentar;
        this.waktuPenilaian = LocalDateTime.now();
    }

    public String getIdPenilaian() {
        return idPenilaian;
    }

    public String getNomorResi() {
        return nomorResi;
    }

    public Kurir getKurir() {
        return kurir;
    }

    public int getRating() {
        return rating;
    }

    public boolean isAdaKeluhan() {
        return adaKeluhan;
    }

    public String getKomentar() {
        return komentar;
    }

    public LocalDateTime getWaktuPenilaian() {
        return waktuPenilaian;
    }
}
