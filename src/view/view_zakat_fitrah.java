package view;

import controller.zakatFitrahController;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class view_zakat_fitrah extends javax.swing.JPanel {

    public view_zakat_fitrah() {
        initComponents();
        hideButton();
        txt_hargaBeras.setText("47000");
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        txt_jumlahJiwa = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        rb_beras = new javax.swing.JRadioButton();
        rb_uang = new javax.swing.JRadioButton();
        bt_hitung = new javax.swing.JButton();
        bt_reset = new javax.swing.JButton();
        bt_tunaikan = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txt_hasil = new javax.swing.JTextArea();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txt_hargaBeras = new javax.swing.JTextField();

        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setText("Jumlah Jiwa : ");
        add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(2, 127, -1, -1));
        add(txt_jumlahJiwa, new org.netbeans.lib.awtextra.AbsoluteConstraints(79, 127, 199, -1));

        jLabel2.setText("Jenis Zakat : ");
        add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 169, -1, -1));

        rb_beras.setText("Beras 2,5 kg / jiwa");
        rb_beras.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rb_berasActionPerformed(evt);
            }
        });
        add(rb_beras, new org.netbeans.lib.awtextra.AbsoluteConstraints(82, 165, -1, -1));

        rb_uang.setText("Uang (Konversi biaya beras) ");
        rb_uang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rb_uangActionPerformed(evt);
            }
        });
        add(rb_uang, new org.netbeans.lib.awtextra.AbsoluteConstraints(82, 188, -1, -1));

        bt_hitung.setText("Hitung");
        bt_hitung.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_hitungActionPerformed(evt);
            }
        });
        add(bt_hitung, new org.netbeans.lib.awtextra.AbsoluteConstraints(82, 283, -1, -1));

        bt_reset.setText("Reset");
        bt_reset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_resetActionPerformed(evt);
            }
        });
        add(bt_reset, new org.netbeans.lib.awtextra.AbsoluteConstraints(217, 283, -1, -1));

        bt_tunaikan.setText("Tunaikan");
        bt_tunaikan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                bt_tunaikanMouseClicked(evt);
            }
        });
        bt_tunaikan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_tunaikanActionPerformed(evt);
            }
        });
        add(bt_tunaikan, new org.netbeans.lib.awtextra.AbsoluteConstraints(145, 324, -1, -1));

        jLabel3.setText("Output : ");
        add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 120, -1, -1));

        txt_hasil.setColumns(20);
        txt_hasil.setRows(5);
        jScrollPane1.setViewportView(txt_hasil);

        add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 150, 360, 200));

        jLabel4.setText("Zakat Fitrah");
        add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(326, 11, -1, -1));

        jLabel5.setText("Harga Beras : ");
        add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 38, -1, -1));

        txt_hargaBeras.setEnabled(false);
        add(txt_hargaBeras, new org.netbeans.lib.awtextra.AbsoluteConstraints(79, 35, 157, -1));
    }// </editor-fold>//GEN-END:initComponents

    private void hideButton() {
        bt_hitung.setVisible(false);
        bt_reset.setVisible(false);
        bt_tunaikan.setVisible(false);
    }
    private void rb_berasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rb_berasActionPerformed
        // TODO add your handling code here:
        if (rb_beras.isSelected()) {
            // Jika dipilih, tampilkan JTextField
            bt_hitung.setVisible(true);
            bt_reset.setVisible(true);
        } else {

        }
        // Re-layout panel untuk menyesuaikan tampilan
        bt_hitung.getParent().revalidate();
        bt_hitung.getParent().repaint();
        bt_reset.getParent().revalidate();
        bt_reset.getParent().repaint();
    }//GEN-LAST:event_rb_berasActionPerformed

    private void rb_uangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rb_uangActionPerformed
        // TODO add your handling code here:
        if (rb_uang.isSelected()) {
            // Jika dipilih, tampilkan JTextField
            bt_tunaikan.setVisible(true);
        } else {
            // Jika tidak dipilih, sembunyikan JTextField
            bt_tunaikan.setVisible(false);
        }
        // Re-layout panel untuk menyesuaikan tampilan
        bt_tunaikan.getParent().revalidate();
        bt_tunaikan.getParent().repaint();
    }//GEN-LAST:event_rb_uangActionPerformed

    private void clear() {
        txt_jumlahJiwa.setText("");
        txt_hasil.setText("");
        rb_beras.setSelected(false);
        rb_uang.setSelected(false);
    }
    private void bt_hitungActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_hitungActionPerformed
        // TODO add your handling code here:
        zakatFitrahController controller = new zakatFitrahController();

        try {
            int jumlahJiwa = Integer.parseInt(txt_jumlahJiwa.getText().trim());
            double hargaBeras = Double.parseDouble(txt_hargaBeras.getText().trim());

            try {
                controller.setData(jumlahJiwa, hargaBeras);
            } catch (SQLException e) {
                txt_hasil.setText("Kesalahan saat menyiapkan data zakat: " + e.getMessage());
                return;
            }

            if (!controller.isValid()) {
                txt_hasil.setText("Jumlah jiwa tidak boleh 0 atau negatif.");
                return;
            }

            double totalKg = controller.getTotalZakatKg();
            double totalRp = controller.getTotalZakatRp();

            String hasil = "Zakat Fitrah untuk " + jumlahJiwa + " orang:\n"
                    + "- " + String.format("%.2f", totalKg) + " kg beras\n"
                    + "- Rp " + String.format("%,.0f", totalRp);

            txt_hasil.setText(hasil);

        } catch (NumberFormatException e) {
            txt_hasil.setText("Masukkan angka yang valid untuk jumlah jiwa dan harga beras.");
        }


    }//GEN-LAST:event_bt_hitungActionPerformed

    private void bt_resetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_resetActionPerformed
        // TODO add your handling code here:
        clear();
    }//GEN-LAST:event_bt_resetActionPerformed

    private void bt_tunaikanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_bt_tunaikanMouseClicked
        try {
            int jumlahJiwa = Integer.parseInt(txt_jumlahJiwa.getText().trim());
            double hargaBeras = Double.parseDouble(txt_hargaBeras.getText().trim()); // pastikan field ini ada

            zakatFitrahController controller = new zakatFitrahController();
            try {
                controller.setData(jumlahJiwa, hargaBeras);

                if (controller.simpanZakatFitrah(controller.getZakatFitrah())) {
                    txt_hasil.setText("Zakat fitrah berhasil disimpan.");
                    JOptionPane.showMessageDialog(null, "Sekarang menuju ke menu pembayaran");
                    bayar_zakat bayar = new bayar_zakat("fitrah");
                    bayar.show();
                } else {
                    txt_hasil.setText("Gagal menyimpan data zakat.");
                }

            } catch (NumberFormatException e) {
                txt_hasil.setText("Masukkan angka yang valid pada jumlah jiwa dan harga beras.");
            }
        } catch (SQLException e) {
            txt_hasil.setText("Kesalahan saat menyiapkan data zakat: " + e.getMessage());
        }
    }//GEN-LAST:event_bt_tunaikanMouseClicked

    private void bt_tunaikanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_tunaikanActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_bt_tunaikanActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bt_hitung;
    private javax.swing.JButton bt_reset;
    private javax.swing.JButton bt_tunaikan;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JRadioButton rb_beras;
    private javax.swing.JRadioButton rb_uang;
    private javax.swing.JTextField txt_hargaBeras;
    private javax.swing.JTextArea txt_hasil;
    private javax.swing.JTextField txt_jumlahJiwa;
    // End of variables declaration//GEN-END:variables
}
