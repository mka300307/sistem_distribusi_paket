/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistem_distribusi;

import com.mycompany.sistem_distribusi.graph.DataGraph;
import com.mycompany.sistem_distribusi.graph.Graph;
import com.mycompany.sistem_distribusi.model.KategoriPengantaran;
import com.mycompany.sistem_distribusi.model.Kurir;
import com.mycompany.sistem_distribusi.model.Paket;
import com.mycompany.sistem_distribusi.services.KurirService;
import com.mycompany.sistem_distribusi.services.PaketService;
import com.mycompany.sistem_distribusi.services.PersistensiData;
import com.mycompany.sistem_distribusi.services.RuteService;
import com.mycompany.sistem_distribusi.strukturdata.SllKurir;
import com.mycompany.sistem_distribusi.strukturdata.SllPaket;
import com.mycompany.sistem_distribusi.view.CekResiUI;
import com.mycompany.sistem_distribusi.view.Login;
import javax.swing.SwingUtilities;

/**
 *
 * @author attau
 */
public class CheckResi {
    public static void main(String[] args) {

        // Memuat data tersimpan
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

        DataGraph dataGraph = new DataGraph();
        Graph graph = dataGraph.getGraph();

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            PersistensiData.simpan(daftarKurir, daftarPaket);
        }));

        SwingUtilities.invokeLater(() -> {
            CekResiUI dashboard = new CekResiUI(
                daftarPaket,
                daftarKurir              
            );

            dashboard.setVisible(true);
            dashboard.setLocationRelativeTo(null);
        });
    }
}
