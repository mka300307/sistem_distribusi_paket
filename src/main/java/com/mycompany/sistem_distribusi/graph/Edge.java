/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistem_distribusi.graph;

/**
 *
 * @author attau
 */

public class Edge {
    int vertexTujuan;
    double bobot;
    Edge berikut;

    public Edge(int vertexTujuan, double bobot) {
        this.vertexTujuan = vertexTujuan;
        this.bobot = bobot;
        this.berikut = null;
    }
}
