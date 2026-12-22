/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistem_distribusi.graph;

/**
 *
 * @author attau
 */

public class PriorityQueue {
    private Entri head;

    public PriorityQueue() {
        head = null;
    }

    public void enqueue(int vertex, double jarak) {
        Entri baru = new Entri(vertex, jarak);

        if (head == null || jarak < head.jarak) {
            baru.berikut = head;
            head = baru;
            return;
        }

        Entri bantu = head;

        while (bantu.berikut != null
                && bantu.berikut.jarak <= jarak) {
            bantu = bantu.berikut;
        }

        baru.berikut = bantu.berikut;
        bantu.berikut = baru;
    }

    public Entri dequeue() {
        if (head == null) {
            return null;
        }

        Entri hasil = head;
        head = head.berikut;
        hasil.berikut = null;

        return hasil;
    }

    public boolean isEmpty() {
        return head == null;
    }
}