package controller;

import java.sql.*;
import koneksi.koneksi;
import model.Session;

public class dashboardController {
    koneksi konek = new koneksi();

    public String getNamaPengguna() {
        String nama = "";
        try (Connection conn = konek.getKoneksi()) {
            String sql = "SELECT username FROM user WHERE id = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, Session.getUserId());
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                nama = rs.getString("username");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return nama;
    }
}
