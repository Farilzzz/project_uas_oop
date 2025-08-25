package controller;

import java.sql.*;
import javax.swing.table.DefaultTableModel;
import koneksi.koneksi;
import model.Session;

public class historyZakatController {

    public DefaultTableModel gethistoryZakat() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Jenis Zakat");
        model.addColumn("Keterangan");
        model.addColumn("Jumlah Zakat");
        model.addColumn("Uang (Rp)");
        model.addColumn("Tanggal");
        model.addColumn("Status");
        model.addColumn("Aksi");

        koneksi konek = new koneksi();
        try (Connection conn = konek.getKoneksi()) {
            int userId = Session.getUserId();

            // Zakat Emas
            String sqlEmas = "SELECT jumlah_emas, jumlah_zakat, konversi_uang, tanggal_hitung, status FROM zakat_emas WHERE user_id = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sqlEmas)) {
                stmt.setInt(1, userId);
                ResultSet rs = stmt.executeQuery();
                while (rs.next()) {
                    String status = rs.getString("status");
                    model.addRow(new Object[]{
                        "Zakat Emas",
                        "Emas: " + rs.getDouble("jumlah_emas") + " gram",
                        rs.getDouble("jumlah_zakat") + " g",
                        String.format("Rp %, .2f", rs.getDouble("konversi_uang")),
                        rs.getString("tanggal_hitung"),
                        status,
                        status.equalsIgnoreCase("Belum Lunas") ? "Tunaikan" : ""
                    });
                }
            }

            // Zakat Perak
            String sqlPerak = "SELECT jumlah_perak, jumlah_zakat, konversi_uang, tanggal_hitung, status FROM zakat_perak WHERE user_id = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sqlPerak)) {
                stmt.setInt(1, userId);
                ResultSet rs = stmt.executeQuery();
                while (rs.next()) {
                    String status = rs.getString("status");
                    model.addRow(new Object[]{
                        "Zakat Perak",
                        "Perak: " + rs.getDouble("jumlah_perak") + " gram",
                        rs.getDouble("jumlah_zakat") + " g",
                        String.format("Rp %, .2f", rs.getDouble("konversi_uang")),
                        rs.getString("tanggal_hitung"),
                        status,
                        status.equalsIgnoreCase("Belum Lunas") ? "Tunaikan" : ""
                    });
                }
            }

            // Zakat Penghasilan
            String sqlGaji = "SELECT total_penghasilan_bulanan, jumlah_zakat, tanggal_hitung, status FROM zakat_penghasilan WHERE user_id = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sqlGaji)) {
                stmt.setInt(1, userId);
                ResultSet rs = stmt.executeQuery();
                while (rs.next()) {
                    String status = rs.getString("status");
                    model.addRow(new Object[]{
                        "Zakat Penghasilan",
                        "Penghasilan: Rp " + String.format("%,.2f", rs.getDouble("total_penghasilan_bulanan")),
                        String.format("Rp %, .2f", rs.getDouble("jumlah_zakat")),
                        String.format("Rp %, .2f", rs.getDouble("jumlah_zakat")),
                        rs.getString("tanggal_hitung"),
                        status,
                        status.equalsIgnoreCase("Belum Lunas") ? "Tunaikan" : ""
                    });
                }
            }

            // Zakat Fitrah
            String sqlFitrah = "SELECT jumlah_jiwa, jumlah_zakat, jumlah_uang, tanggal_hitung, status FROM zakat_fitrah WHERE user_id = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sqlFitrah)) {
                stmt.setInt(1, userId);
                ResultSet rs = stmt.executeQuery();
                while (rs.next()) {
                    String status = rs.getString("status");
                    model.addRow(new Object[]{
                        "Zakat Fitrah",
                        rs.getInt("jumlah_jiwa") + " jiwa",
                        rs.getDouble("jumlah_zakat") + " kg",
                        String.format("Rp %, .2f", rs.getDouble("jumlah_uang")),
                        rs.getString("tanggal_hitung"),
                        status,
                        status.equalsIgnoreCase("Belum Lunas") ? "Tunaikan" : ""
                    });
                }
            }

            // Zakat Gandum
            String sqlGandum = "SELECT jumlah_panen_kg, jumlah_zakat, konversi_uang, tanggal_hitung, status FROM zakat_gandum WHERE user_id = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sqlGandum)) {
                stmt.setInt(1, userId);
                ResultSet rs = stmt.executeQuery();
                while (rs.next()) {
                    String status = rs.getString("status");
                    model.addRow(new Object[]{
                        "Zakat Gandum",
                        "Panen: " + rs.getDouble("jumlah_panen_kg") + " kg",
                        rs.getDouble("jumlah_zakat") + " kg",
                        String.format("Rp %, .2f", rs.getDouble("konversi_uang")),
                        rs.getString("tanggal_hitung"),
                        status,
                        status.equalsIgnoreCase("Belum Lunas") ? "Tunaikan" : ""
                    });
                }
            }

            // Zakat Kurma
            String sqlKurma = "SELECT jumlah_panen_kg, jumlah_zakat, konversi_uang, tanggal_hitung, status FROM zakat_kurma WHERE user_id = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sqlKurma)) {
                stmt.setInt(1, userId);
                ResultSet rs = stmt.executeQuery();
                while (rs.next()) {
                    String status = rs.getString("status");
                    model.addRow(new Object[]{
                        "Zakat Kurma",
                        "Panen: " + rs.getDouble("jumlah_panen_kg") + " kg",
                        rs.getDouble("jumlah_zakat") + " kg",
                        String.format("Rp %, .2f", rs.getDouble("konversi_uang")),
                        rs.getString("tanggal_hitung"),
                        status,
                        status.equalsIgnoreCase("Belum Lunas") ? "Tunaikan" : ""
                    });
                }
            }

            // Zakat Anggur
            String sqlAnggur = "SELECT jumlah_panen_kg, jumlah_zakat, konversi_uang, tanggal_hitung, status FROM zakat_anggur WHERE user_id = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sqlAnggur)) {
                stmt.setInt(1, userId);
                ResultSet rs = stmt.executeQuery();
                while (rs.next()) {
                    String status = rs.getString("status");
                    model.addRow(new Object[]{
                        "Zakat Anggur",
                        "Panen: " + rs.getDouble("jumlah_panen_kg") + " kg",
                        rs.getDouble("jumlah_zakat") + " kg",
                        String.format("Rp %, .2f", rs.getDouble("konversi_uang")),
                        rs.getString("tanggal_hitung"),
                        status,
                        status.equalsIgnoreCase("Belum Lunas") ? "Tunaikan" : ""
                    });
                }
            }

            // Zakat Perdagangan
            String sqlDagang = "SELECT keuntungan, jumlah_zakat, tanggal_hitung, status FROM zakat_perdagangan WHERE user_id = ?";
            try (PreparedStatement stmt = conn.prepareStatement(sqlDagang)) {
                stmt.setInt(1, userId);
                ResultSet rs = stmt.executeQuery();
                while (rs.next()) {
                    String status = rs.getString("status");
                    model.addRow(new Object[]{
                        "Zakat Perdagangan",
                        "Keuntungan: Rp " + String.format("%,.2f", rs.getDouble("keuntungan")),
                        String.format("Rp %, .2f", rs.getDouble("jumlah_zakat")),
                        String.format("Rp %, .2f", rs.getDouble("jumlah_zakat")),
                        rs.getString("tanggal_hitung"),
                        status,
                        status.equalsIgnoreCase("Belum Lunas") ? "Tunaikan" : ""
                    });
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return model;
    }
}
