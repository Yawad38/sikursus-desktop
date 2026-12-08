package view;

import dao.PembayaranDAO;
import config.Database;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableRowSorter;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PembayaranView extends JFrame {

    private JTable tablePembayaran;
    private DefaultTableModel tableModel;
    private TableRowSorter<DefaultTableModel> sorter;

    public PembayaranView() {
        setTitle("Transaksi Pembayaran");
        setSize(850, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        initComponents();
        loadData();
    }

    private void initComponents() {
        setLayout(new BorderLayout(10, 10));

        // 1. Inisialisasi Tabel & Model
        String[] columns = {
            "ID Pembayaran", "Pendaftaran", "Peserta", "Kelas", "Tanggal", "Nominal", "Metode", "Status"
        };
        tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Tabel read-only
            }

            @Override
            public Class<?> getColumnClass(int columnIndex) {
                // Konversi tipe data kolom ID dan Nominal agar sorting angka bekerja presisi
                if (columnIndex == 0) return Integer.class;
                if (columnIndex == 5) return Double.class;
                return String.class;
            }
        };

        tablePembayaran = new JTable(tableModel);
        
        // Memasang fitur Sorting pada JTable
        sorter = new TableRowSorter<>(tableModel);
        tablePembayaran.setRowSorter(sorter);

        JScrollPane scrollPane = new JScrollPane(tablePembayaran);
        add(scrollPane, BorderLayout.CENTER);

        // 2. Panel Tombol Aksi
        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 10));

        JButton btnCetak = new JButton("Cetak Kuitansi");
        JButton btnRefresh = new JButton("Refresh");
        JButton btnTutup = new JButton("Tutup");

        // Styling Tombol
        btnCetak.setBackground(new Color(40, 167, 69));
        btnCetak.setForeground(Color.WHITE);
        btnRefresh.setBackground(new Color(23, 162, 184));
        btnRefresh.setForeground(Color.WHITE);
        btnTutup.setBackground(new Color(220, 53, 69));
        btnTutup.setForeground(Color.WHITE);

        panelTombol.add(btnCetak);
        panelTombol.add(btnRefresh);
        panelTombol.add(btnTutup);

        add(panelTombol, BorderLayout.SOUTH);

        // 3. Event Handling
        btnCetak.addActionListener((ActionEvent e) -> cetakKuitansi());
        btnRefresh.addActionListener((ActionEvent e) -> loadData());
        btnTutup.addActionListener((ActionEvent e) -> dispose());
    }

    private void loadData() {
        tableModel.setRowCount(0); // Clear tabel

        String sql = "SELECT p.id_pembayaran, p.id_pendaftaran, pes.nama AS peserta, kls.nama_kelas AS kelas, "
                   + "p.tanggal_bayar, p.nominal, p.metode, p.status "
                   + "FROM pembayaran p "
                   + "INNER JOIN pendaftaran reg ON p.id_pendaftaran = reg.id_pendaftaran "
                   + "INNER JOIN peserta pes ON reg.id_peserta = pes.id_peserta "
                   + "INNER JOIN kelas kls ON reg.id_kelas = kls.id_kelas "
                   + "ORDER BY p.id_pembayaran DESC";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                tableModel.addRow(new Object[]{
                    rs.getInt("id_pembayaran"),
                    rs.getInt("id_pendaftaran"),
                    rs.getString("peserta"),
                    rs.getString("kelas"),
                    rs.getString("tanggal_bayar"),
                    rs.getDouble("nominal"),
                    rs.getString("metode"),
                    rs.getString("status")
                });
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Gagal memuat data: " + e.getMessage(),
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void cetakKuitansi() {
        int selectedRow = tablePembayaran.getSelectedRow();

        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Pilih salah satu transaksi pembayaran pada tabel terlebih dahulu!",
                    "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // Konversi index baris jika tabel sedang di-sort
        int modelRow = tablePembayaran.convertRowIndexToModel(selectedRow);
        int idPembayaran = (int) tableModel.getValueAt(modelRow, 0);

        // Panggil metode DAO
        PembayaranDAO dao = new PembayaranDAO();
        dao.cetakKuitansi(idPembayaran);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new PembayaranView().setVisible(true);
        });
    }
}