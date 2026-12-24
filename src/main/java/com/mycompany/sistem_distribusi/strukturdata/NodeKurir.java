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
public class NodeKurir implements Serializable {
    private static final long serialVersionUID = 1L;
    Kurir data;
    NodeKurir berikut;

    public NodeKurir(Kurir data) {
        this.data = data;
        this.berikut = null;
    }

    public Kurir getData() {
        return data;
    }

    public NodeKurir getBerikut() {
        return berikut;
    }
}
