package class_and_view;

import java.sql.*;
import javax.swing.JOptionPane;
import koneksi.koneksi;

public class reset_password extends javax.swing.JFrame {

    private String Strusername;
    private String Strpassword;
    private String confirmPassword;

    public reset_password() {
        initComponents();
    }

    public void reset_password() {

    }

    // Setter
    public void setUsername(String Strusername) {
        this.Strusername = Strusername;
    }

    public void setPassword(String Strpassword) {
        this.Strpassword = Strpassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }

    // Getter
    public String getUsername() {
        return Strusername;
    }

    public String getPassword() {
        return Strpassword;
    }

    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void resetPassword() {
        setUsername(txt_username.getText());
        setPassword(String.valueOf(txt_password.getPassword()));
        setConfirmPassword(String.valueOf(txt_confirm.getPassword()));

        if (!Strpassword.equals(confirmPassword)) {
            JOptionPane.showMessageDialog(this, "Password dan konfirmasi tidak cocok!");
            return;
        }

        try {
            Connection conn = koneksi.getConnection();
            PreparedStatement checkStmt = conn.prepareStatement("SELECT * FROM user WHERE username = ?");
            checkStmt.setString(1, Strusername);
            ResultSet rs = checkStmt.executeQuery();

            if (rs.next()) {
                PreparedStatement updateStmt = conn.prepareStatement("UPDATE user SET password = ? WHERE username = ?");
                updateStmt.setString(1, Strpassword);
                updateStmt.setString(2, Strusername);
                updateStmt.executeUpdate();

                JOptionPane.showMessageDialog(this, "Password berhasil diubah!");
            } else {
                JOptionPane.showMessageDialog(this, "Username tidak ditemukan!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Terjadi kesalahan saat mengubah password.");
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        txt_username = new javax.swing.JTextField();
        txt_password = new javax.swing.JPasswordField();
        txt_confirm = new javax.swing.JPasswordField();
        bt_reset_password = new javax.swing.JPanel();
        bt_login = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txt_username.setBorder(null);
        jPanel1.add(txt_username, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 190, 410, 50));

        txt_password.setBorder(null);
        jPanel1.add(txt_password, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 340, 410, 40));

        txt_confirm.setBorder(null);
        jPanel1.add(txt_confirm, new org.netbeans.lib.awtextra.AbsoluteConstraints(840, 490, 410, 40));

        bt_reset_password.setOpaque(false);
        bt_reset_password.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                bt_reset_passwordMouseClicked(evt);
            }
        });

        javax.swing.GroupLayout bt_reset_passwordLayout = new javax.swing.GroupLayout(bt_reset_password);
        bt_reset_password.setLayout(bt_reset_passwordLayout);
        bt_reset_passwordLayout.setHorizontalGroup(
            bt_reset_passwordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 410, Short.MAX_VALUE)
        );
        bt_reset_passwordLayout.setVerticalGroup(
            bt_reset_passwordLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 40, Short.MAX_VALUE)
        );

        jPanel1.add(bt_reset_password, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 580, 410, 40));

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
            .addGap(0, 170, Short.MAX_VALUE)
        );
        bt_loginLayout.setVerticalGroup(
            bt_loginLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 20, Short.MAX_VALUE)
        );

        jPanel1.add(bt_login, new org.netbeans.lib.awtextra.AbsoluteConstraints(950, 640, 170, 20));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/aset_gambar/Welcome (2).png"))); // NOI18N
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, -1, -1));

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

    private void bt_reset_passwordMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_bt_reset_passwordMouseClicked
        // TODO add your handling code here:
        resetPassword();
    }//GEN-LAST:event_bt_reset_passwordMouseClicked

    private void bt_loginMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_bt_loginMouseClicked
        // TODO add your handling code here:
        JOptionPane.showMessageDialog(null, "Anda Masuk Halaman Login");
        login_user login = new login_user();
        login.show();
        this.dispose();
    }//GEN-LAST:event_bt_loginMouseClicked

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
            java.util.logging.Logger.getLogger(reset_password.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(reset_password.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(reset_password.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(reset_password.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new reset_password().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel bt_login;
    private javax.swing.JPanel bt_reset_password;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPasswordField txt_confirm;
    private javax.swing.JPasswordField txt_password;
    private javax.swing.JTextField txt_username;
    // End of variables declaration//GEN-END:variables
}
