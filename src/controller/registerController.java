
package controller;

import model.userModel;
import javax.swing.*;

public class registerController {

    public static void register(String username, String password, JFrame frame) {
        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(frame, "Username dan password tidak boleh kosong");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(frame, "Yakin daftar?", "Konfirmasi", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            try {
                userModel model = new userModel();
                model.registerUser(username, password);

                JOptionPane.showMessageDialog(frame, "Berhasil register, sekarang login ke akun Anda");
                new view.login_user().setVisible(true);
                frame.dispose();

            } catch (Exception e) {
                JOptionPane.showMessageDialog(frame, "Error: " + e.getMessage());
            }
        }
    }
}
