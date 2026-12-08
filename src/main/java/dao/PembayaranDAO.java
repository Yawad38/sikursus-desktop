package dao;

import config.Database;
import java.io.InputStream;
import java.sql.Connection;
import java.util.HashMap;
import java.util.Map;
import javax.swing.JOptionPane;
import net.sf.jasperreports.engine.JasperFillManager;
import net.sf.jasperreports.engine.JasperPrint;
import net.sf.jasperreports.view.JasperViewer;

public class PembayaranDAO {

    public void cetakKuitansi(int idPembayaran) {
        try {
            Connection conn = Database.getConnection();
            
            // Mengambil file .jasper dari package report
            InputStream reportStream = getClass().getResourceAsStream("/report/kuitansi_pembayaran.jasper");
            
            if (reportStream == null) {
                JOptionPane.showMessageDialog(null, "File report/kuitansi_pembayaran.jasper tidak ditemukan!");
                return;
            }

            // Memasukkan parameter P_ID_PEMBAYARAN
            Map<String, Object> parameters = new HashMap<>();
            parameters.put("P_ID_PEMBAYARAN", idPembayaran);

            // Mengisi data ke report
            JasperPrint jasperPrint = JasperFillManager.fillReport(reportStream, parameters, conn);

            // Menampilkan kuitansi pada window viewer
            JasperViewer viewer = new JasperViewer(jasperPrint, false);
            viewer.setTitle("Kuitansi Pembayaran ID: " + idPembayaran);
            viewer.setVisible(true);

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Gagal mencetak kuitansi: " + e.getMessage());
        }
    }
}