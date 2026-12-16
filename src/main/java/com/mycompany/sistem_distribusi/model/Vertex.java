package com.mycompany.sistem_distribusi.model;

import java.io.Serializable;


public class Vertex implements Serializable {
    private static final long serialVersionUID = 1L;
    private String idVertex;
    private String namaLokasi;
    private String wilayah;

    public Vertex(String idVertex, String namaLokasi, String wilayah) {
        this.idVertex = idVertex;
        this.namaLokasi = namaLokasi;
        this.wilayah = wilayah;
    }

    public String getIdVertex() {
        return idVertex;
    }

    public String getNamaLokasi() {
        return namaLokasi;
    }

    public String getWilayah() {
        return wilayah;
    }
}
