package com.mycompany.sistem_distribusi.model;


public class Penerima {
    private String idPenerima;
    private String nama;
    private String nomorTelepon;
    private Vertex lokasi;

    public Penerima(String idPenerima, String nama,
                    String nomorTelepon, Vertex lokasi) {
        this.idPenerima = idPenerima;
        this.nama = nama;
        this.nomorTelepon = nomorTelepon;
        this.lokasi = lokasi;
    }

    public String getIdPenerima() {
        return idPenerima;
    }

    public String getNama() {
        return nama;
    }

    public String getNomorTelepon() {
        return nomorTelepon;
    }

    public Vertex getLokasi() {
        return lokasi;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setNomorTelepon(String nomorTelepon) {
        this.nomorTelepon = nomorTelepon;
    }

    public void setLokasi(Vertex lokasi) {
        this.lokasi = lokasi;
    }
}
