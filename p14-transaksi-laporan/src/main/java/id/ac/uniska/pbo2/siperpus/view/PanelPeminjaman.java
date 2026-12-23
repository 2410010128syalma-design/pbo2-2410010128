/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.Anggota;
import id.ac.uniska.pbo2.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.siperpus.model.Buku;
import java.awt.Component;
import java.time.LocalDate;
import java.util.List;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.ListSelectionModel;
/**
 *
 * @author ASUS
 */
public class PanelPeminjaman extends javax.swing.JPanel {

    // Dibuat sebelum initComponents() karena dipakai sebagai model JTable
    private final BarisLaporanTableModel model = new BarisLaporanTableModel();
    /**
     * Creates new form PanelPeminjaman
     */
    public PanelPeminjaman() {
        initComponents();
        
        // Kode tambahan yang tidak tersedia di jendela Properties
        peminjamanBaruLabel.putClientProperty("FlatLaf.styleClass", "h4");
        belumKembaliLabel.putClientProperty("FlatLaf.styleClass", "h4");
        anggotaCombo.setRenderer(new PenampilPilihan());
        bukuCombo.setRenderer(new PenampilPilihan());
        tanggalPinjamField.putClientProperty("JTextField.placeholderText", "dd/mm/yyyy");
        tanggalKembaliField.putClientProperty("JTextField.placeholderText", "dd/mm/yyyy");
        
        peminjamanTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        peminjamanTable.setDefaultRenderer(Long.class, new RupiahRenderer());
        peminjamanTable.getColumnModel().getColumn(0).setPreferredWidth(40);
        peminjamanTable.getColumnModel().getColumn(4).setPreferredWidth(220);
        
        // Tombol Kembalikan hanya aktif jika ada baris yang dipilih
        peminjamanTable.getSelectionModel().addListSelectionListener(
                e -> kembalikanButton.setEnabled(peminjamanTable.getSelectedRow() >= 0));
    }
    
    public void setTanggal(String tanggal) {
        tanggalPinjamField.setText(tanggal);
        tanggalKembaliField.setText(tanggal);
    }

    public JButton getPinjamButton() {
        return pinjamButton;
    }

    public JButton getKembalikanButton() {
        return kembalikanButton;
    }

    public void tampilkanPilihan(List<Anggota> daftarAnggota, List<Buku> daftarBuku) {
        DefaultComboBoxModel<Anggota> modelAnggota = new DefaultComboBoxModel<>();
        daftarAnggota.forEach(modelAnggota::addElement);
        anggotaCombo.setModel(modelAnggota);

        DefaultComboBoxModel<Buku> modelBuku = new DefaultComboBoxModel<>();
        daftarBuku.forEach(modelBuku::addElement);
        bukuCombo.setModel(modelBuku);
    }

    public void tampilkanPeminjamanAktif(List<BarisLaporan> daftar, LocalDate acuan) {
        model.setData(daftar, acuan);
        kembalikanButton.setEnabled(false);
        statusLabel.setText(daftar.size() + " buku belum dikembalikan.");
    }

    public Anggota getAnggotaTerpilih() {
        return (Anggota) anggotaCombo.getSelectedItem();
    }

    public Buku getBukuTerpilih() {
        return (Buku) bukuCombo.getSelectedItem();
    }

    public String getTanggalPinjam() {
        return tanggalPinjamField.getText();
    }

    public BarisLaporan getPeminjamanTerpilih() {
        int baris = peminjamanTable.getSelectedRow();
        return baris < 0 ? null : model.getBaris(baris);
    }

    public String getTanggalKembali() {
        return tanggalKembaliField.getText();
    }

    public void tampilkanInfo(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Informasi", JOptionPane.INFORMATION_MESSAGE);
    }

    public void tampilkanPeringatan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Peringatan", JOptionPane.WARNING_MESSAGE);
    }

    public void tampilkanKesalahan(String pesan) {
        JOptionPane.showMessageDialog(this, pesan, "Kesalahan", JOptionPane.ERROR_MESSAGE);
    }

    public boolean konfirmasi(String pesan) {
        return JOptionPane.showConfirmDialog(this, pesan, "Konfirmasi",
                JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION;
    }

    // Menampilkan teks ringkas untuk Anggota dan Buku pada ComboBox. */
    private static class PenampilPilihan extends DefaultListCellRenderer {
        @Override
        public Component getListCellRendererComponent(JList<?> list, Object value,
                int index, boolean isSelected, boolean cellHasFocus) {
            super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
            if (value instanceof Anggota a) {
                setText(a.npm() + "  " + a.nama());
            } else if (value instanceof Buku b) {
                setText(b.kode() + "  " + b.judul() + " (stok " + b.stok() + ")");
            }
            return this;
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        atasPanel = new javax.swing.JPanel();
        peminjamanBaruLabel = new javax.swing.JLabel();
        formPanel = new javax.swing.JPanel();
        anggotaLabel = new javax.swing.JLabel();
        anggotaCombo = new javax.swing.JComboBox<>();
        tanggalPinjamLabel = new javax.swing.JLabel();
        tanggalPinjamField = new javax.swing.JTextField();
        bukuLabel = new javax.swing.JLabel();
        bukuCombo = new javax.swing.JComboBox<>();
        pinjamButton = new javax.swing.JButton();
        tengahPanel = new javax.swing.JPanel();
        belumKembaliLabel = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        peminjamanTable = new javax.swing.JTable();
        bawahPanel = new javax.swing.JPanel();
        kembaliPanel = new javax.swing.JPanel();
        tanggalKembaliLabel = new javax.swing.JLabel();
        tanggalKembaliField = new javax.swing.JTextField();
        kembalikanButton = new javax.swing.JButton();
        statusLabel = new javax.swing.JLabel();

        setBorder(javax.swing.BorderFactory.createEmptyBorder(12, 12, 12, 12));
        setLayout(new java.awt.BorderLayout(0, 16));

        atasPanel.setLayout(new java.awt.BorderLayout(0, 6));

        peminjamanBaruLabel.setText("Peminjaman baru");
        atasPanel.add(peminjamanBaruLabel, java.awt.BorderLayout.NORTH);

        formPanel.setLayout(new java.awt.GridBagLayout());

        anggotaLabel.setText("Anggota");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        formPanel.add(anggotaLabel, gridBagConstraints);

        anggotaCombo.setModel(new javax.swing.DefaultComboBoxModel<>());
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 4, 4, 4);
        formPanel.add(anggotaCombo, gridBagConstraints);

        tanggalPinjamLabel.setText("Tanggal Pinjam");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 2;
        gridBagConstraints.gridy = 0;
        formPanel.add(tanggalPinjamLabel, gridBagConstraints);

        tanggalPinjamField.setColumns(10);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.insets = new java.awt.Insets(4, 4, 4, 4);
        formPanel.add(tanggalPinjamField, gridBagConstraints);

        bukuLabel.setText("Buku");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        formPanel.add(bukuLabel, gridBagConstraints);

        bukuCombo.setModel(new javax.swing.DefaultComboBoxModel<>());
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.insets = new java.awt.Insets(4, 4, 4, 4);
        formPanel.add(bukuCombo, gridBagConstraints);

        pinjamButton.setText("Pinjam");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 3;
        gridBagConstraints.gridy = 1;
        formPanel.add(pinjamButton, gridBagConstraints);

        atasPanel.add(formPanel, java.awt.BorderLayout.CENTER);

        add(atasPanel, java.awt.BorderLayout.NORTH);

        tengahPanel.setLayout(new java.awt.BorderLayout(0, 6));

        belumKembaliLabel.setText("Buku yang belum dikembalikan");
        tengahPanel.add(belumKembaliLabel, java.awt.BorderLayout.NORTH);

        peminjamanTable.setModel(model);
        jScrollPane1.setViewportView(peminjamanTable);

        tengahPanel.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        bawahPanel.setLayout(new java.awt.BorderLayout(0, 8));

        kembaliPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));

        tanggalKembaliLabel.setText("Tanggal kembali");
        kembaliPanel.add(tanggalKembaliLabel);

        tanggalKembaliField.setColumns(10);
        kembaliPanel.add(tanggalKembaliField);

        kembalikanButton.setText("Kembalikan");
        kembalikanButton.setEnabled(false);
        kembaliPanel.add(kembalikanButton);

        bawahPanel.add(kembaliPanel, java.awt.BorderLayout.NORTH);
        bawahPanel.add(statusLabel, java.awt.BorderLayout.CENTER);

        tengahPanel.add(bawahPanel, java.awt.BorderLayout.SOUTH);

        add(tengahPanel, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<Anggota> anggotaCombo;
    private javax.swing.JLabel anggotaLabel;
    private javax.swing.JPanel atasPanel;
    private javax.swing.JPanel bawahPanel;
    private javax.swing.JLabel belumKembaliLabel;
    private javax.swing.JComboBox<Buku> bukuCombo;
    private javax.swing.JLabel bukuLabel;
    private javax.swing.JPanel formPanel;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JPanel kembaliPanel;
    private javax.swing.JButton kembalikanButton;
    private javax.swing.JLabel peminjamanBaruLabel;
    private javax.swing.JTable peminjamanTable;
    private javax.swing.JButton pinjamButton;
    private javax.swing.JLabel statusLabel;
    private javax.swing.JTextField tanggalKembaliField;
    private javax.swing.JLabel tanggalKembaliLabel;
    private javax.swing.JTextField tanggalPinjamField;
    private javax.swing.JLabel tanggalPinjamLabel;
    private javax.swing.JPanel tengahPanel;
    // End of variables declaration//GEN-END:variables
}

