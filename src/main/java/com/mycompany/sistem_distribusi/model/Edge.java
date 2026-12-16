package com.mycompany.sistem_distribusi.model;

import java.io.Serializable;


public class Edge implements Serializable {
    private static final long serialVersionUID = 1L;
    private Vertex vertexAwal;
    private Vertex vertexTujuan;
    private double jarak;

    public Edge(Vertex vertexAwal, Vertex vertexTujuan,
                double jarak) {
        this.vertexAwal = vertexAwal;
        this.vertexTujuan = vertexTujuan;
        this.jarak = jarak;
    }

    public Vertex getVertexAwal() {
        return vertexAwal;
    }

    public Vertex getVertexTujuan() {
        return vertexTujuan;
    }

    public double getJarak() {
        return jarak;
    }
}
