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
        SllPaket daftarPaket = new SllPaket();
        SllKurir daftarKurir = new SllKurir();
        KurirService service = new KurirService(daftarKurir);
        PaketService paketService = new PaketService(daftarPaket, daftarKurir);
        DataGraph dataGraph = new DataGraph();
        Graph graph = dataGraph.getGraph();
        RuteService ruteService = new RuteService(graph, 0);


        // Membuat struktur data
        double jarak = ruteService.hitungJarak(graph.getVertex(10));

        
        Kurir kurir = service.tambahKurir("Ahmad", "ahmad", "123456789");
        Paket paket = paketService.buatPaket(
                "test",
                jarak,
                10,
                graph.getVertex(10),
                KategoriPengantaran.BANTER,
                "KRR001"
            );


        // Membuat graph lokasi
        

        // Membuka dashboard
        SwingUtilities.invokeLater(() -> {
            CekResiUI dashboard = new CekResiUI(daftarPaket, daftarKurir);

            dashboard.setVisible(true);
            dashboard.setLocationRelativeTo(null);

        });
    }
}
