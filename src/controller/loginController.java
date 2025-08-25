
package controller;

import java.sql.*;
import model.userModel;
import model.Session;
import view.home_user;
import viewAdmin.home_admin;
import javax.swing.*;

public class loginController {

    public static void loginUser(String username, String password, JFrame frame) {
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Silakan isi username dan password terlebih dahulu.");
            return;
        }

        try {
            userModel userModel = new userModel();
            ResultSet rs = userModel.loginUser(username, password);

            if (rs.next()) {
                int userId = rs.getInt("id");
                String uname = rs.getString("username");
                String role = rs.getString("role");

                userModel.updateLoginTimestamp(userId);
                Session.setUser(userId, uname);

                if (role.equals("admin")) {
                    JOptionPane.showMessageDialog(null, "Anda masuk halaman Admin");
                    new home_admin().setVisible(true);
                } else {
                    JOptionPane.showMessageDialog(null, "Berhasil login, masuk ke zakatun helper");
                    new home_user().setVisible(true);
                }

                frame.dispose(); // menutup login
            } else {
                JOptionPane.showMessageDialog(null, "Username atau password salah!");
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Terjadi kesalahan: " + e.getMessage());
        }
    }
}
