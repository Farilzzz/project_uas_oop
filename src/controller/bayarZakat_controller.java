package controller;

import java.sql.*;
import koneksi.koneksi;
import model.Session;

public class bayarZakat_controller {
koneksi konek = new koneksi();

    public boolean lunasiZakatTerbaru(String jenisZakat) {
        try (Connection conn = konek.getKoneksi()) {
            String table = "zakat_" + jenisZakat;
            String idField = "id_" + table;

            String sql = "UPDATE " + table + " SET status = 'Lunas' "
                    + "WHERE user_id = ? AND status = 'Belum Lunas' "
                    + "ORDER BY " + idField + " DESC LIMIT 1";

            try (PreparedStatement stmt = conn.prepareStatement(sql)) {
                stmt.setInt(1, Session.getUserId());
                int result = stmt.executeUpdate();
                return result > 0;
            }
        } catch (SQLException e) {
            System.out.println("Error update status zakat: " + e.getMessage());
            return false;
        }
    }
}
