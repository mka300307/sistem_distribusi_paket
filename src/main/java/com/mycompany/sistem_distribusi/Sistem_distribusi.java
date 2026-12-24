/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sistem_distribusi;

import com.mycompany.sistem_distribusi.graph.DataGraph;
import com.mycompany.sistem_distribusi.graph.Graph;
import com.mycompany.sistem_distribusi.model.KategoriPengantaran;
import com.mycompany.sistem_distribusi.model.Kurir;
import com.mycompany.sistem_distribusi.model.Paket;
import com.mycompany.sistem_distribusi.services.KurirService;
import com.mycompany.sistem_distribusi.services.PersistensiData;
import com.mycompany.sistem_distribusi.strukturdata.SllKurir;
import com.mycompany.sistem_distribusi.strukturdata.SllPaket;
import com.mycompany.sistem_distribusi.view.Login;
import javax.swing.SwingUtilities;

/**
 *
 * @author attau
 */

public class Sistem_distribusi {

    public static void main(String[] args) {

        // Memuat data sebelumnya
        PersistensiData data = PersistensiData.muat();

        SllPaket daftarPaket;
        SllKurir daftarKurir;

        if (data != null) {
            daftarPaket = data.getDaftarPaket();
            daftarKurir = data.getDaftarKurir();
        } else {
            daftarPaket = new SllPaket();
            daftarKurir = new SllKurir();
        }

        // Memulihkan nomor urut ID kurir
        int nomorKurir = 1;

        for (Kurir kurir : daftarKurir.toArrayList()) {
            try {
                int nomor = Integer.parseInt(
                    kurir.getIdKurir().substring(3)
                );

                nomorKurir = Math.max(nomorKurir, nomor + 1);

            } catch (NumberFormatException e) {
                // Abaikan ID yang tidak sesuai format
            }
        }

        Kurir.setNomorUrut(nomorKurir);

        // Memulihkan nomor urut ID paket
        int nomorPaket = 1;

        for (Paket paket : daftarPaket.toArrayList()) {
            try {
                int nomor = Integer.parseInt(
                    paket.getIdPaket().substring(3)
                );

                nomorPaket = Math.max(nomorPaket, nomor + 1);

            } catch (NumberFormatException e) {
                // Abaikan ID yang tidak sesuai format
            }
        }

        Paket.setNomorUrut(nomorPaket);

        // Membuat akun awal hanya jika belum ada kurir
        KurirService service = new KurirService(daftarKurir);

        if (daftarKurir.isEmpty()) {
            service.tambahKurir("Ahmad", "ahmad", "123456789");
        }

        // Graph tetap dibuat seperti sebelumnya
        DataGraph dataGraph = new DataGraph();
        Graph graph = dataGraph.getGraph();

        // Menyimpan data saat aplikasi benar-benar ditutup
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            PersistensiData.simpan(daftarKurir, daftarPaket);
        }));

        // Membuka halaman login
        SwingUtilities.invokeLater(() -> {

            Login dashboard = new Login(
                daftarKurir,
                daftarPaket,
                graph
            );

            dashboard.setVisible(true);
            dashboard.setLocationRelativeTo(null);

        });
    }
}
