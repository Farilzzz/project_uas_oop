/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package controller;

import javax.swing.JFrame;
import javax.swing.JOptionPane;
import model.userModel;

/**
 *
 * @author ASUS
 */
public class resetPasswordController {
    public static void reset(String username, String newPassword, JFrame frame) {
        if (username.isEmpty() || newPassword.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Username dan password baru tidak boleh kosong");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(frame, "Reset password untuk " + username + "?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                userModel model = new userModel();
                model.resetPassword(username, newPassword);
                JOptionPane.showMessageDialog(frame, "Password berhasil direset!");

                // Balik ke login
                new view.login_user().setVisible(true);
                frame.dispose();

            } catch (Exception e) {
                JOptionPane.showMessageDialog(frame, "Gagal reset password: " + e.getMessage());
            }
        }
    }
}
