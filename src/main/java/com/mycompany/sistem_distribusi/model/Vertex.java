package com.mycompany.sistem_distribusi.model;

import java.io.Serializable;


public class Vertex implements Serializable {
    private static final long serialVersionUID = 1L;
    private int id;
    private String nama;

    public Vertex(int id, String nama) {
        this.id = id;
        this.nama = nama;
    }

    public int getId() {
        return id;
    }

    public String getNama() {
        return nama;
    }

    @Override
    public String toString() {
        return nama;
    }
}
