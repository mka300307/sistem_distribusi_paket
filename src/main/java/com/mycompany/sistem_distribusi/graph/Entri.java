/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistem_distribusi.graph;

/**
 *
 * @author attau
 */

public class Entri {
    int vertex;
    double jarak;
    Entri berikut;

    public Entri(int vertex, double jarak) {
        this.vertex = vertex;
        this.jarak = jarak;
        this.berikut = null;
    }
}