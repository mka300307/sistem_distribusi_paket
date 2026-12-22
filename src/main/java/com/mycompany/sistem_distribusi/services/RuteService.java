/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistem_distribusi.services;

import com.mycompany.sistem_distribusi.graph.Graph;
import com.mycompany.sistem_distribusi.model.Vertex;

/**
 *
 * @author attau
 */

public class RuteService {
    private Graph graph;
    private int vertexPerusahaan;

    public RuteService(Graph graph, int vertexPerusahaan) {
        this.graph = graph;
        this.vertexPerusahaan = vertexPerusahaan;
    }

    public double hitungJarak(Vertex tujuan) {
        return graph.cariJarak(
            vertexPerusahaan,
            tujuan.getId()
        );
    }

    public String cariRute(Vertex tujuan) {
        return graph.cariRute(
            vertexPerusahaan,
            tujuan.getId()
        );
    }
}
