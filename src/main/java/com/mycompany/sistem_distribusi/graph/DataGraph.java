/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistem_distribusi.graph;
import com.mycompany.sistem_distribusi.model.Vertex;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author attau
 */

public class DataGraph {
    private Graph graph;

    public DataGraph() {
        graph = new Graph(11);

        graph.tambahVertex(new Vertex(0, "Surabaya"));
        graph.tambahVertex(new Vertex(1, "Gresik"));
        graph.tambahVertex(new Vertex(2, "Sidoarjo"));
        graph.tambahVertex(new Vertex(3, "Bangkalan"));
        graph.tambahVertex(new Vertex(4, "Lamongan"));
        graph.tambahVertex(new Vertex(5, "Mojokerto"));
        graph.tambahVertex(new Vertex(6, "Pasuruan"));
        graph.tambahVertex(new Vertex(7, "Jombang"));
        graph.tambahVertex(new Vertex(8, "Malang"));
        graph.tambahVertex(new Vertex(9, "Probolinggo"));
        graph.tambahVertex(new Vertex(10, "Tuban"));

        graph.tambahEdge(0, 1, 18);
        graph.tambahEdge(0, 2, 23);
        graph.tambahEdge(0, 3, 28);
        graph.tambahEdge(0, 5, 49);
        graph.tambahEdge(1, 4, 27);
        graph.tambahEdge(0, 10, 58);
        graph.tambahEdge(4, 5, 57);
        graph.tambahEdge(5, 7, 30);
        graph.tambahEdge(5, 2, 72);
        graph.tambahEdge(2, 6, 37);
        graph.tambahEdge(2, 8, 66);
        graph.tambahEdge(6, 8, 55);
        graph.tambahEdge(6, 9, 39);
    }

    public Graph getGraph() {
        return graph;
    }
}