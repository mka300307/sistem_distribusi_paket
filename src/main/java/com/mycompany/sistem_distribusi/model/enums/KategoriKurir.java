package com.mycompany.sistem_distribusi.model.enums;
    

public enum KategoriKurir {
    REGULER(70, 500),
    CARGO(50, 250),
    BANTER(100, 1000);

    private final double kecepatan;
    private final double tarifPerKm;

    KategoriKurir(double kecepatan, double tarifPerKm) {
        this.kecepatan = kecepatan;
        this.tarifPerKm = tarifPerKm;
    }

    public double getKecepatan() {
        return kecepatan;
    }

    public double getTarifPerKm() {
        return tarifPerKm;
    }
}
