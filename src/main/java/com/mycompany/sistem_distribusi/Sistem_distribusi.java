/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sistem_distribusi;

import com.mycompany.sistem_distribusi.graph.DataGraph;
import com.mycompany.sistem_distribusi.graph.Graph;
import com.mycompany.sistem_distribusi.model.Kurir;
import com.mycompany.sistem_distribusi.services.KurirService;
import com.mycompany.sistem_distribusi.strukturdata.SllKurir;
import com.mycompany.sistem_distribusi.strukturdata.SllPaket;
import com.mycompany.sistem_distribusi.view.DashboardPaketUI;
import javax.swing.SwingUtilities;

/**
 *
 * @author attau
 */

public class Sistem_distribusi {
    public static void main(String[] args) {
        SllPaket daftarPaket = new SllPaket();
        SllKurir daftarKurir = new SllKurir();
        KurirService service = new KurirService(daftarKurir);

        // Membuat struktur data
        
        Kurir kurir = service.tambahKurir(
                                "Ahmad", "ahmad", "123456789");


        // Membuat graph lokasi
        DataGraph dataGraph = new DataGraph();
        Graph graph = dataGraph.getGraph();

        // Membuka dashboard
        SwingUtilities.invokeLater(() -> {
            DashboardPaketUI dashboard = new DashboardPaketUI(
                daftarPaket,
                daftarKurir,
                graph
            );

            dashboard.setVisible(true);
            dashboard.setLocationRelativeTo(null);

        });
    }
}
