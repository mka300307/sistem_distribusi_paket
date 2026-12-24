/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistem_distribusi.strukturdata;

import com.mycompany.sistem_distribusi.model.Kurir;
import java.io.Serializable;

/**
 *
 * @author attau
 */
public class SllKurir implements Serializable {
    private static final long serialVersionUID = 1L;
    private NodeKurir head;

    public SllKurir() {
        head = null;
    }

    public void insertLast(Kurir kurir) {
        NodeKurir baru = new NodeKurir(kurir);

        if (head == null) {
            head = baru;
            return;
        }

        NodeKurir bantu = head;

        while (bantu.berikut != null) {
            bantu = bantu.berikut;
        }

        bantu.berikut = baru;
    }

    public Kurir search(String idKurir) {
        NodeKurir bantu = head;

        while (bantu != null) {
            if (bantu.data.getIdKurir().equals(idKurir)) {
                return bantu.data;
            }

            bantu = bantu.berikut;
        }

        return null;
    }

    public Kurir searchUsername(String username) {
        NodeKurir bantu = head;

        while (bantu != null) {
            if (bantu.data.getUsername().equals(username)) {
                return bantu.data;
            }

            bantu = bantu.berikut;
        }

        return null;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public void printAll() {
        NodeKurir bantu = head;

        if (bantu == null) {
            System.out.println("Belum ada kurir.");
            return;
        }

        while (bantu != null) {
            System.out.println(
                    bantu.data.getIdKurir() + " | "
                            + bantu.data.getNama() + " | "
                            + bantu.data.getStatus());

            bantu = bantu.berikut;
        }
    }

    public NodeKurir getHead() {
        return head;
    }
    
    public java.util.ArrayList<Kurir> toArrayList() {
        java.util.ArrayList<Kurir> hasil = new java.util.ArrayList<>();

        NodeKurir bantu = head;

        while (bantu != null) {
            hasil.add(bantu.getData());
            bantu = bantu.getBerikut();
        }

        return hasil;
    }
}
