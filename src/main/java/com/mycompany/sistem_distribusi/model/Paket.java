package com.mycompany.sistem_distribusi.model;
import com.mycompany.sistem_distribusi.model.enums.StatusPaket;
import java.time.LocalDateTime;
import java.io.Serializable;



public class Paket implements Serializable {
    private static final long serialVersionUID = 1L;
    private static int nomorUrut = 1;

    private final String idPaket;
    private final String namaPenerima;
    private String idKurir;

    private double jarak;
    private double berat;
    private Vertex tujuan;

    private KategoriPengantaran kategori;
    private long harga;

    private StatusPaket status;

    private LocalDateTime waktuMulai;
    private LocalDateTime estimasiTiba;

    public Paket(String namaPenerima, double jarak,
            double berat, Vertex tujuan,
            KategoriPengantaran kategori) {

        this.idPaket = String.format("PKT%03d", nomorUrut++);
        this.namaPenerima = namaPenerima;
        this.jarak = jarak;
        this.berat = berat;
        this.tujuan = tujuan;
        this.kategori = kategori;

        this.harga = kategori.hitungHarga(jarak);
        this.status = StatusPaket.DIPROSES;
    }

    public void tugaskanKeKurir(String idKurir) {
        this.idKurir = idKurir;
    }

    public boolean terima() {
        if (status != StatusPaket.DIPROSES || idKurir == null) {
            return false;
        }

        waktuMulai = LocalDateTime.now();

        long menit = Math.round(
                (jarak / kategori.getKecepatan()) * 60);

        estimasiTiba = waktuMulai.plusMinutes(menit);
        status = StatusPaket.DIANTAR;

        return true;
    }

    public void periksaStatusOtomatis() {
        if (status == StatusPaket.DIANTAR
                && estimasiTiba != null
                && !LocalDateTime.now().isBefore(estimasiTiba)) {
            status = StatusPaket.DITERIMA;
        }
    }

    public String getIdPaket() {
        return idPaket;
    }

    public String getNamaPenerima() {
        return namaPenerima;
    }

    public String getIdKurir() {
        return idKurir;
    }

    public double getJarak() {
        return jarak;
    }

    public double getBerat() {
        return berat;
    }

    public Vertex getTujuan() {
        return tujuan;
    }

    public void lepasDariKurir() {
        this.idKurir = null;
    }

    public KategoriPengantaran getKategori() {
        return kategori;
    }

    public long getHarga() {
        return harga;
    }

    public StatusPaket getStatus() {
        periksaStatusOtomatis();
        return status;
    }

    public LocalDateTime getWaktuMulai() {
        return waktuMulai;
    }

    public LocalDateTime getEstimasiTiba() {
        return estimasiTiba;
    }
    
    public static void setNomorUrut(int nomor) {
        nomorUrut = nomor;
    }

    @Override
    public String toString() {
        return "ID Paket       : " + idPaket
                + "\nPenerima       : " + namaPenerima
                + "\nID Kurir       : " + idKurir
                + "\nTujuan         : " + tujuan.getNama()
                + "\nJarak          : " + jarak + " km"
                + "\nBerat          : " + berat + " kg"
                + "\nKategori       : " + kategori
                + "\nHarga          : Rp" + harga
                + "\nStatus         : " + getStatus()
                + "\nWaktu Mulai    : " + formatWaktu(waktuMulai)
                + "\nEstimasi Tiba  : " + formatWaktu(estimasiTiba);
    }

    private String formatWaktu(LocalDateTime waktu) {
        if (waktu == null) {
            return "-";
        }

        return waktu.format(
                java.time.format.DateTimeFormatter.ofPattern(
                        "dd-MM-yyyy HH:mm:ss"));
    }
}