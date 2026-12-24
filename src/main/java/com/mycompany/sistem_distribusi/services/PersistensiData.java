/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistem_distribusi.services;

import com.mycompany.sistem_distribusi.strukturdata.SllKurir;
import com.mycompany.sistem_distribusi.strukturdata.SllPaket;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;


/**
 *
 * @author attau
 */



public class PersistensiData implements Serializable {

    private static final long serialVersionUID = 1L;

    private static final String NAMA_FILE = "data_aplikasi.ser";

    private SllKurir daftarKurir;
    private SllPaket daftarPaket;

    public PersistensiData(SllKurir daftarKurir,
                           SllPaket daftarPaket) {
        this.daftarKurir = daftarKurir;
        this.daftarPaket = daftarPaket;
    }

    public SllKurir getDaftarKurir() {
        return daftarKurir;
    }

    public SllPaket getDaftarPaket() {
        return daftarPaket;
    }

    // Menyimpan data ke file
    public static void simpan(SllKurir daftarKurir,
                              SllPaket daftarPaket) {

        try (ObjectOutputStream output =
                new ObjectOutputStream(
                    new FileOutputStream(NAMA_FILE))) {

            PersistensiData data =
                    new PersistensiData(daftarKurir, daftarPaket);

            output.writeObject(data);

            System.out.println("Data berhasil disimpan.");

        } catch (Exception e) {
            System.out.println("Gagal menyimpan data: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Membaca data dari file
    public static PersistensiData muat() {

        File file = new File(NAMA_FILE);

        if (!file.exists()) {
            System.out.println("File data belum tersedia. Membuat data baru.");
            return null;
        }

        try (ObjectInputStream input =
                new ObjectInputStream(
                    new FileInputStream(file))) {

            PersistensiData data =
                    (PersistensiData) input.readObject();

            System.out.println("Data berhasil dimuat.");

            return data;

        } catch (Exception e) {
            System.out.println("Gagal memuat data: " + e.getMessage());
            e.printStackTrace();
            return null;
        }
    }
}

