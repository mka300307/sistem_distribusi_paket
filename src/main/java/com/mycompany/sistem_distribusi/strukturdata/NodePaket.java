/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistem_distribusi.strukturdata;

import com.mycompany.sistem_distribusi.model.Paket;
import java.io.Serializable;

/**
 *
 * @author attau
 */
public class NodePaket implements Serializable {
    private static final long serialVersionUID = 1L;
    Paket data;
    NodePaket berikut;

    public NodePaket(Paket data) {
        this.data = data;
        this.berikut = null;
    }

    public Paket getData() {
        return data;
    }

    public NodePaket getBerikut() {
        return berikut;
    }
}
