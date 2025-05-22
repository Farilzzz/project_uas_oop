package class_and_view;

import java.sql.*;
import javax.swing.JOptionPane;
import koneksi.koneksi;

public class login_user extends javax.swing.JFrame {

    public login_user() {
        initComponents();
    }

    private void loginuser() {

        if (txt_username.getText().isEmpty() || txt_password.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Silakan isi username dan password terlebih dahulu.");
            return; // Menghentikan proses login jika ada yang belum terisi
        }
        try {
            Connection conn = koneksi.getConnection();
            Statement stm = conn.createStatement();
            String sql = "SELECT * FROM user where username = '" + txt_username.getText() + "' and password = '" + txt_password.getText() + "'";
            ResultSet rs = stm.executeQuery(sql);

            if (rs.next()) {
                if (rs.getString("role").equals("admin")) {
                    JOptionPane.showMessageDialog(null, "Anda masuk halaman Admin");
                    view_admin fa = new view_admin();
                    fa.show();
                    this.dispose();
                } else if (txt_username.getText().equals(rs.getString("username")) && txt_password.getText().equals(rs.getString("password"))) {
                    JOptionPane.showMessageDialog(null, "berhasil login , masuk ke kalkulator zakat");
                    view_user fa = new view_user();
                    fa.show();
                    this.dispose();
                } else {
                    JOptionPane.showMessageDialog(null, "Maaf password atau username anda salah");
                    txt_username.setText("");
                    txt_password.setText("");
                    txt_username.requestFocus();
                }
            } else {
                JOptionPane.showMessageDialog(null, "Username atau password salah!");
                txt_username.setText("");
                txt_password.setText("");
                txt_username.requestFocus();
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e);
        }

    }

    public void resetPassword() {
        JOptionPane.showMessageDialog(null, "Anda Masuk Halaman Reset Password");
        reset_password reset = new reset_password();
        reset.show();
        this.dispose();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        txt_username = new javax.swing.JTextField();
        txt_password = new javax.swing.JPasswordField();
        bt_login = new javax.swing.JPanel();
        bt_resetPassword = new javax.swing.JPanel();
        halaman_login = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txt_username.setBorder(null);
        jPanel1.add(txt_username, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 270, 410, 40));

        txt_password.setBorder(null);
        jPanel1.add(txt_password, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 430, 410, 40));

        bt_login.setOpaque(false);
        bt_login.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                bt_loginMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout bt_loginLayout = new javax.swing.GroupLayout(bt_login);
        bt_login.setLayout(bt_loginLayout);
        bt_loginLayout.setHorizontalGroup(
            bt_loginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 410, Short.MAX_VALUE)
        );
        bt_loginLayout.setVerticalGroup(
            bt_loginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 50, Short.MAX_VALUE)
        );

        jPanel1.add(bt_login, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 520, 410, 50));

        bt_resetPassword.setOpaque(false);
        bt_resetPassword.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                bt_resetPasswordMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout bt_resetPasswordLayout = new javax.swing.GroupLayout(bt_resetPassword);
        bt_resetPassword.setLayout(bt_resetPasswordLayout);
        bt_resetPasswordLayout.setHorizontalGroup(
            bt_resetPasswordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 180, Short.MAX_VALUE)
        );
        bt_resetPasswordLayout.setVerticalGroup(
            bt_resetPasswordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 30, Short.MAX_VALUE)
        );

        jPanel1.add(bt_resetPassword, new org.netbeans.lib.awtextra.AbsoluteConstraints(950, 590, 180, 30));

        halaman_login.setIcon(new javax.swing.ImageIcon(getClass().getResource("/aset_gambar/halaman_login.png"))); // NOI18N
        jPanel1.add(halaman_login, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void bt_loginMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_bt_loginMouseClicked
        // TODO add your handling code here:
        loginuser();
    }//GEN-LAST:event_bt_loginMouseClicked

    private void bt_resetPasswordMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_bt_resetPasswordMouseClicked
        // TODO add your handling code here:
        resetPassword();
    }//GEN-LAST:event_bt_resetPasswordMouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(login_user.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(login_user.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(login_user.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(login_user.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new login_user().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel bt_login;
    private javax.swing.JPanel bt_resetPassword;
    private javax.swing.JLabel halaman_login;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPasswordField txt_password;
    private javax.swing.JTextField txt_username;
    // End of variables declaration//GEN-END:variables
}
