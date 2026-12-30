/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.sistem_distribusi.view;

import com.mycompany.sistem_distribusi.graph.DataGraph;
import com.mycompany.sistem_distribusi.graph.Graph;
import com.mycompany.sistem_distribusi.model.KategoriPengantaran;
import com.mycompany.sistem_distribusi.model.Kurir;
import com.mycompany.sistem_distribusi.model.Paket;
import com.mycompany.sistem_distribusi.model.Vertex;
import com.mycompany.sistem_distribusi.model.enums.StatusKurir;
import com.mycompany.sistem_distribusi.services.PaketService;
import com.mycompany.sistem_distribusi.services.RuteService;
import com.mycompany.sistem_distribusi.strukturdata.SllKurir;
import com.mycompany.sistem_distribusi.strukturdata.SllPaket;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import com.mycompany.sistem_distribusi.strukturdata.NodeKurir;
import javax.swing.SwingUtilities;

/**
 *
 * @author Ray Wishnu
 */
public class ManagePaketUI extends javax.swing.JFrame {
    
    private PaketService paketService;
    private SllKurir daftarKurir;
    private Graph graph;
    private RuteService ruteService;
    private SllPaket daftarPaket;
    private String idPaketDipilih = null;
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ManagePaketUI.class.getName());

    /**
     * Creates new form ManagePaketFrame
     * @param daftarPaket
     * @param daftarKurir
     * @param graph
     */
    public ManagePaketUI(
            SllPaket daftarPaket,
            SllKurir daftarKurir,
            Graph graph) {

        initComponents();
        setLocationRelativeTo(null);


        this.daftarPaket = daftarPaket;
        this.daftarKurir = daftarKurir;
        this.graph = graph;

        this.paketService = new PaketService(
                this.daftarPaket,
                this.daftarKurir
        );

        this.ruteService = new RuteService(graph, 0);

        inisialisasiComboBox();
        inisialisasiTabel();
        tampilkanPaket();
    }
    
    private void inisialisasiComboBox() {

        cbLokasiTujuan.removeAllItems();

        for (int i = 1; i < graph.getJumlahVertex(); i++) {
            cbLokasiTujuan.addItem(graph.getVertex(i).toString());
        }

        cbKategori.removeAllItems();

        for (KategoriPengantaran kategori :
                KategoriPengantaran.values()) {
            cbKategori.addItem(kategori.toString());
        }

        // Memperbarui status kurir
        paketService.periksaSemuaPaket();

        // Hanya menampilkan kurir yang tersedia
        cbKurir.removeAllItems();

        NodeKurir bantu = daftarKurir.getHead();

        while (bantu != null) {

            Kurir kurir = bantu.getData();

            if (kurir.getStatus() == StatusKurir.TERSEDIA) {
                cbKurir.addItem(kurir.getNama());
            }

            bantu = bantu.getBerikut();
        }
    }
    
    private DefaultTableModel modelTabel;

    private void inisialisasiTabel() {

        modelTabel = new DefaultTableModel(
            new Object[][]{},
            new String[]{
                "No. Resi",
                "Penerima",
                "ID Kurir",
                "Tujuan",
                "Jarak (Km)",
                "Berat (Kg)",
                "Kategori",
                "Harga",
                "Status"
            }
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tblPaket.setModel(modelTabel);
    }
    
    private void tampilkanPaket() {

        modelTabel.setRowCount(0);

        paketService.periksaSemuaPaket();

        // Mengambil seluruh paket
        for (Paket paket : getDaftarPaket()) {

            modelTabel.addRow(new Object[]{
                paket.getIdPaket(),
                paket.getNamaPenerima(),
                paket.getIdKurir(),
                paket.getTujuan().getNama(),
                paket.getJarak(),
                paket.getBerat(),
                paket.getKategori(),
                paket.getHarga(),
                paket.getStatus()
            });
        }
        
        tblPaket.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int baris = tblPaket.getSelectedRow();

                if (baris == -1) {
                    return;
                }

                String status = tblPaket.getValueAt(baris, 8).toString();

                if (!status.equals("DIPROSES")) {
                    idPaketDipilih = null;

                    JOptionPane.showMessageDialog(
                        ManagePaketUI.this,
                        "Hanya paket dengan status DIPROSES yang bisa diperbarui."
                    );
                    return;
                }

                idPaketDipilih = tblPaket.getValueAt(baris, 0).toString();

                // Masukkan data tabel ke form
                tfPenerima.setText(tblPaket.getValueAt(baris, 1).toString());
                tfBeratPaket.setText(tblPaket.getValueAt(baris, 5).toString());

                cbLokasiTujuan.setSelectedItem(
                    tblPaket.getValueAt(baris, 3).toString()
                );

                cbKategori.setSelectedItem(
                    tblPaket.getValueAt(baris, 6).toString()
                );

                // Pilih kurir berdasarkan ID kurir
                String idKurir = tblPaket.getValueAt(baris, 2).toString();
                NodeKurir bantu = daftarKurir.getHead();

                while (bantu != null) {
                    if (bantu.getData().getIdKurir().equals(idKurir)) {
                        cbKurir.setSelectedItem(bantu.getData().getNama());
                        break;
                    }
                    bantu = bantu.getBerikut();
                }
            }
        });
    }
    
    private java.util.ArrayList<Paket> getDaftarPaket() {
        return daftarPaket.toArrayList();
    }
    
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tblPaket = new javax.swing.JTable();
        btnAddPaket = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        tfPenerima = new javax.swing.JTextField();
        tfBeratPaket = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        filler1 = new javax.swing.Box.Filler(new java.awt.Dimension(0, 0), new java.awt.Dimension(0, 0), new java.awt.Dimension(32767, 0));
        btnBackManagePaket = new javax.swing.JButton();
        cbLokasiTujuan = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        cbKategori = new javax.swing.JComboBox<>();
        cbKurir = new javax.swing.JComboBox<>();
        btnUpdate = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tblPaket.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null, null, null}
            },
            new String [] {
                "No. Resi", "Penerima", "ID Kurir", "Tujuan", "Jarak", "Berat (Kg)", "Kategori", "Harga", "Status", "Ongkir"
            }
        ));
        jScrollPane1.setViewportView(tblPaket);

        btnAddPaket.setText("Add Paket");
        btnAddPaket.addActionListener(this::btnAddPaketActionPerformed);

        jLabel2.setText("Penerima :");

        jLabel3.setText("Lokasi Tujuan :");

        jLabel4.setText("Berat (Kg) :");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("Manajemen Paket");

        btnBackManagePaket.setText("Back");
        btnBackManagePaket.addActionListener(this::btnBackManagePaketActionPerformed);

        cbLokasiTujuan.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jLabel6.setText("Kategori :");

        jLabel7.setText("Kurir :");

        cbKategori.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        cbKurir.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        btnUpdate.setText("Update Paket");
        btnUpdate.addActionListener(this::btnUpdateActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jLabel2)
                            .addComponent(jLabel3)
                            .addComponent(jLabel4)
                            .addComponent(jLabel6))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(tfPenerima, javax.swing.GroupLayout.PREFERRED_SIZE, 127, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(cbLokasiTujuan, 0, 127, Short.MAX_VALUE)
                                    .addComponent(tfBeratPaket, javax.swing.GroupLayout.DEFAULT_SIZE, 127, Short.MAX_VALUE)
                                    .addComponent(cbKategori, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(0, 0, Short.MAX_VALUE))))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(layout.createSequentialGroup()
                                    .addGap(0, 0, Short.MAX_VALUE)
                                    .addComponent(filler1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(layout.createSequentialGroup()
                                    .addGap(49, 49, 49)
                                    .addComponent(jLabel7)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(cbKurir, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(btnUpdate)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(btnAddPaket)))
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 573, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap(29, Short.MAX_VALUE))))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnBackManagePaket, javax.swing.GroupLayout.PREFERRED_SIZE, 60, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addComponent(btnBackManagePaket)
                .addGap(5, 5, 5)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel5)
                    .addComponent(filler1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 26, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(tfPenerima, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel3)
                    .addComponent(cbLokasiTujuan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(tfBeratPaket, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6)
                    .addComponent(cbKategori, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(cbKurir, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAddPaket)
                    .addComponent(btnUpdate))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 175, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(17, 17, 17))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnBackManagePaketActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBackManagePaketActionPerformed
        DashboardPaketUI dashboard = new DashboardPaketUI(
            daftarPaket,
            daftarKurir,
            graph
        );

        dashboard.setVisible(true);
        
        this.dispose();
    }//GEN-LAST:event_btnBackManagePaketActionPerformed

    private void btnAddPaketActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddPaketActionPerformed
        try {
            String penerima = tfPenerima.getText().trim();
            String inputBerat = tfBeratPaket.getText().trim();

            // Validasi nama penerima
            if (penerima.isEmpty()) {
                JOptionPane.showMessageDialog(
                    this,
                    "Nama penerima harus diisi!"
                );
                tfPenerima.requestFocus();
                return;
            }

            // Validasi berat paket
            if (inputBerat.isEmpty()) {
                JOptionPane.showMessageDialog(
                    this,
                    "Berat paket harus diisi!"
                );
                tfBeratPaket.requestFocus();
                return;
            }

            double berat = Double.parseDouble(inputBerat);

            if (berat <= 0) {
                JOptionPane.showMessageDialog(
                    this,
                    "Berat paket harus lebih dari 0!"
                );
                tfBeratPaket.requestFocus();
                return;
            }

            // Validasi lokasi tujuan
            if (cbLokasiTujuan.getSelectedItem() == null
                    || cbLokasiTujuan.getSelectedItem().toString().trim().isEmpty()) {
                JOptionPane.showMessageDialog(
                    this,
                    "Lokasi tujuan harus dipilih!"
                );
                cbLokasiTujuan.requestFocus();
                return;
            }

            // Validasi kategori
            if (cbKategori.getSelectedItem() == null
                    || cbKategori.getSelectedItem().toString().trim().isEmpty()) {
                JOptionPane.showMessageDialog(
                    this,
                    "Kategori pengantaran harus dipilih!"
                );
                cbKategori.requestFocus();
                return;
            }

            // Validasi kurir
            if (cbKurir.getSelectedItem() == null
                    || cbKurir.getSelectedItem().toString().trim().isEmpty()) {
                JOptionPane.showMessageDialog(
                    this,
                    "Kurir harus dipilih!"
                );
                cbKurir.requestFocus();
                return;
            }

            // Ambil data berdasarkan pilihan ComboBox
            String namaTujuan = cbLokasiTujuan.getSelectedItem().toString();
            Vertex tujuan = null;

            for (int i = 1; i < graph.getJumlahVertex(); i++) {
                if (graph.getVertex(i).getNama().equals(namaTujuan)) {
                    tujuan = graph.getVertex(i);
                    break;
                }
            }

            String namaKategori = cbKategori.getSelectedItem().toString();
            KategoriPengantaran kategori =
                    KategoriPengantaran.valueOf(namaKategori);

            String namaKurir = cbKurir.getSelectedItem().toString();
            Kurir kurir = null;

            NodeKurir bantu = daftarKurir.getHead();

            while (bantu != null) {
                if (bantu.getData().getNama().equals(namaKurir)) {
                    kurir = bantu.getData();
                    break;
                }
                bantu = bantu.getBerikut();
            }

            if (tujuan == null || kategori == null || kurir == null) {
                JOptionPane.showMessageDialog(
                    this,
                    "Data lokasi, kategori, atau kurir tidak valid!"
                );
                return;
            }

            // Menghitung jarak menggunakan Dijkstra
            double jarak = ruteService.hitungJarak(tujuan);

            if (Double.isInfinite(jarak) || jarak <= 0) {
                JOptionPane.showMessageDialog(
                    this,
                    "Rute menuju lokasi tidak ditemukan!"
                );
                return;
            }

            // Membuat paket melalui service
            Paket paket = paketService.buatPaket(
                penerima,
                jarak,
                berat,
                tujuan,
                kategori,
                kurir.getIdKurir()
            );

            if (paket == null) {
                JOptionPane.showMessageDialog(
                    this,
                    "Gagal membuat paket!"
                );
                return;
            }

            JOptionPane.showMessageDialog(
                this,
                "Paket berhasil ditambahkan!\n"
                + "No. Resi: " + paket.getIdPaket()
                + "\nJarak: " + jarak + " km"
                + "\nHarga: Rp" + paket.getHarga()
            );

            tampilkanPaket();

            // Bersihkan input
            tfPenerima.setText("");
            tfBeratPaket.setText("");

            cbLokasiTujuan.setSelectedIndex(-1);
            cbKategori.setSelectedIndex(-1);
            cbKurir.setSelectedIndex(-1);

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                this,
                "Berat paket harus berupa angka yang valid!"
            );

        }
    }//GEN-LAST:event_btnAddPaketActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        if (idPaketDipilih == null) {
            JOptionPane.showMessageDialog(this,
                "Pilih paket yang masih DIPROSES terlebih dahulu.");
            return;
        }

        String namaKurir = cbKurir.getSelectedItem() == null
                ? null : cbKurir.getSelectedItem().toString();

        if (namaKurir == null) {
            JOptionPane.showMessageDialog(this,
                "Pilih kurir pengganti terlebih dahulu.");
            return;
        }

        String idKurirBaru = null;
        NodeKurir bantu = daftarKurir.getHead();

        while (bantu != null) {
            if (bantu.getData().getNama().equals(namaKurir)) {
                idKurirBaru = bantu.getData().getIdKurir();
                break;
            }
            bantu = bantu.getBerikut();
        }

        if (idKurirBaru == null) {
            JOptionPane.showMessageDialog(this,
                "Kurir tidak ditemukan.");
            return;
        }

        boolean berhasil = paketService.tugaskanUlangPaket(
            idPaketDipilih, idKurirBaru
        );

        if (berhasil) {
            JOptionPane.showMessageDialog(this,
                "Kurir paket berhasil diperbarui.");

            idPaketDipilih = null;
            tampilkanPaket();
            inisialisasiComboBox();
        } else {
            JOptionPane.showMessageDialog(this,
                "Paket gagal diperbarui. Pastikan paket belum memiliki kurir dan kurir tersedia.");
        }
    }//GEN-LAST:event_btnUpdateActionPerformed

    /**
     * @param args the command line arguments
     */

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddPaket;
    private javax.swing.JButton btnBackManagePaket;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JComboBox<String> cbKategori;
    private javax.swing.JComboBox<String> cbKurir;
    private javax.swing.JComboBox<String> cbLokasiTujuan;
    private javax.swing.Box.Filler filler1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblPaket;
    private javax.swing.JTextField tfBeratPaket;
    private javax.swing.JTextField tfPenerima;
    // End of variables declaration//GEN-END:variables
}
