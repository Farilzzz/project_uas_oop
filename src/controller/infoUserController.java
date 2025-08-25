package controller;

import model.userModel;
import java.sql.*;
import java.time.format.DateTimeFormatter;
import javax.swing.*;
import koneksi.koneksi;

public class infoUserController {

    public static void loadUserInfo(int userId, JTextField txtUsername, JTextField txtPassword, JTextField txtTanggalRegister, JTextField txtWaktuLogin) {
        String sql = "SELECT username, password, tanggal_register, tanggal_login_terakhir FROM user WHERE id = ?";

        try (
                Connection conn = new koneksi().getKoneksi(); // koneksi otomatis ditutup
                PreparedStatement stmt = conn.prepareStatement(sql);) {
            stmt.setInt(1, userId);

            try (ResultSet rs = stmt.executeQuery()) { // ResultSet juga otomatis ditutup
                if (rs.next()) {
                    txtUsername.setText(rs.getString("username"));
                    txtPassword.setText(rs.getString("password"));

                    String format = "yyyy-MM-dd HH:mm:ss";
                    Timestamp tglReg = rs.getTimestamp("tanggal_register");
                    if (tglReg != null) {
                        txtTanggalRegister.setText(tglReg.toLocalDateTime().format(DateTimeFormatter.ofPattern(format)));
                    }

                    Timestamp loginTerakhir = rs.getTimestamp("tanggal_login_terakhir");
                    if (loginTerakhir != null) {
                        txtWaktuLogin.setText(loginTerakhir.toLocalDateTime().format(DateTimeFormatter.ofPattern(format)));
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Data user tidak ditemukan.");
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Gagal load info user: " + e.getMessage());
        }
    }
}
