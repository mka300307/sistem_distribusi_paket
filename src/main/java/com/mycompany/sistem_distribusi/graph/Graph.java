/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistem_distribusi.graph;

import com.mycompany.sistem_distribusi.model.Vertex;

/**
 *
 * @author attau
 */

public class Graph {
    private Vertex[] vertices;
    private Edge[] adjacency;
    private int jumlahVertex;

    public Graph(int kapasitas) {
        vertices = new Vertex[kapasitas];
        adjacency = new Edge[kapasitas];
        jumlahVertex = 0;
    }

    public void tambahVertex(Vertex vertex) {
        if (jumlahVertex >= vertices.length) {
            throw new IllegalStateException("Kapasitas vertex penuh.");
        }

        vertices[jumlahVertex++] = vertex;
    }

    public void tambahEdge(int asal, int tujuan, double bobot) {
        if (!validVertex(asal) || !validVertex(tujuan)) {
            throw new IllegalArgumentException("Vertex tidak valid.");
        }

        Edge baru = new Edge(tujuan, bobot);
        baru.berikut = adjacency[asal];
        adjacency[asal] = baru;

        Edge balik = new Edge(asal, bobot);
        balik.berikut = adjacency[tujuan];
        adjacency[tujuan] = balik;
    }

    private boolean validVertex(int id) {
        return id >= 0 && id < jumlahVertex;
    }

    public Vertex getVertex(int id) {
        if (!validVertex(id)) {
            return null;
        }

        return vertices[id];
    }

    public int getJumlahVertex() {
        return jumlahVertex;
    }

    public double cariJarak(int asal, int tujuan) {
        double[] jarak = new double[jumlahVertex];
        boolean[] dikunjungi = new boolean[jumlahVertex];

        for (int i = 0; i < jumlahVertex; i++) {
            jarak[i] = Double.POSITIVE_INFINITY;
        }

        PriorityQueue queue = new PriorityQueue();
        jarak[asal] = 0;
        queue.enqueue(asal, 0);

        while (!queue.isEmpty()) {
            Entri sekarang = queue.dequeue();
            int u = sekarang.vertex;

            if (dikunjungi[u]) {
                continue;
            }

            dikunjungi[u] = true;

            if (u == tujuan) {
                return jarak[u];
            }

            Edge bantu = adjacency[u];

            while (bantu != null) {
                int v = bantu.vertexTujuan;
                double jarakBaru = jarak[u] + bantu.bobot;

                if (!dikunjungi[v] && jarakBaru < jarak[v]) {
                    jarak[v] = jarakBaru;
                    queue.enqueue(v, jarakBaru);
                }

                bantu = bantu.berikut;
            }
        }

        return Double.POSITIVE_INFINITY;
    }

    public String cariRute(int asal, int tujuan) {
        double[] jarak = new double[jumlahVertex];
        int[] sebelumnya = new int[jumlahVertex];
        boolean[] dikunjungi = new boolean[jumlahVertex];

        for (int i = 0; i < jumlahVertex; i++) {
            jarak[i] = Double.POSITIVE_INFINITY;
            sebelumnya[i] = -1;
        }

        PriorityQueue queue = new PriorityQueue();
        jarak[asal] = 0;
        queue.enqueue(asal, 0);

        while (!queue.isEmpty()) {
            Entri sekarang = queue.dequeue();
            int u = sekarang.vertex;

            if (dikunjungi[u]) {
                continue;
            }

            dikunjungi[u] = true;

            if (u == tujuan) {
                break;
            }

            Edge bantu = adjacency[u];

            while (bantu != null) {
                int v = bantu.vertexTujuan;
                double jarakBaru = jarak[u] + bantu.bobot;

                if (!dikunjungi[v] && jarakBaru < jarak[v]) {
                    jarak[v] = jarakBaru;
                    sebelumnya[v] = u;
                    queue.enqueue(v, jarakBaru);
                }

                bantu = bantu.berikut;
            }
        }

        if (jarak[tujuan] == Double.POSITIVE_INFINITY) {
            return "Rute tidak ditemukan.";
        }

        int[] rute = new int[jumlahVertex];
        int jumlah = 0;
        int sekarang = tujuan;

        while (sekarang != -1) {
            rute[jumlah++] = sekarang;
            sekarang = sebelumnya[sekarang];
        }

        StringBuilder hasil = new StringBuilder();

        for (int i = jumlah - 1; i >= 0; i--) {
            hasil.append(vertices[rute[i]].getNama());

            if (i > 0) {
                hasil.append(" -> ");
            }
        }

        hasil.append(" | Jarak: ").append(jarak[tujuan]).append(" km");

        return hasil.toString();
    }
}
