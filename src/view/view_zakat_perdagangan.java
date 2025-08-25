package view;

import controller.zakatPerdaganganController;
import model.Session;
import model.BerdasarkanNisabEmas;
import java.sql.*;
import javax.swing.*;
import koneksi.koneksi;

public class view_zakat_perdagangan extends javax.swing.JPanel {

    public view_zakat_perdagangan() {
        initComponents();
        hideButton();
    }

    private void hideButton() {
        txt_keuntungan.setVisible(false);
        txt_piutang.setVisible(false);
        txt_hutang.setVisible(false);
        txt_kerugian.setVisible(false);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        txt_modal = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        txt_hasil = new javax.swing.JTextArea();
        jLabel3 = new javax.swing.JLabel();
        bt_hitung = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        rb_keuntungan = new javax.swing.JRadioButton();
        txt_keuntungan = new javax.swing.JTextField();
        piutang = new javax.swing.JLabel();
        rb_piutang = new javax.swing.JRadioButton();
        txt_piutang = new javax.swing.JTextField();
        rb_hutang = new javax.swing.JRadioButton();
        txt_hutang = new javax.swing.JTextField();
        rb_kerugian = new javax.swing.JRadioButton();
        txt_kerugian = new javax.swing.JTextField();

        jLabel1.setText("Zakat Perdagangan");

        jLabel2.setText("Harta Modal yang diputar : ");

        txt_hasil.setColumns(20);
        txt_hasil.setRows(5);
        jScrollPane1.setViewportView(txt_hasil);

        jLabel3.setText("Hasil : ");

        bt_hitung.setText("Hitung");
        bt_hitung.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_hitungActionPerformed(evt);
            }
        });

        jButton2.setText("Tunaikan");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setText("Clear");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        rb_keuntungan.setText("KEUNTUNGAN :");
        rb_keuntungan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rb_keuntunganActionPerformed(evt);
            }
        });

        piutang.setFont(new java.awt.Font("Perpetua Titling MT", 1, 13)); // NOI18N

        rb_piutang.setText("MEMILIKI PIUTANG ? ");
        rb_piutang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rb_piutangActionPerformed(evt);
            }
        });

        rb_hutang.setText("MEMILIKI HUTANG ?");
        rb_hutang.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rb_hutangActionPerformed(evt);
            }
        });

        rb_kerugian.setText("MEMILIKI KERUGIAN ?");
        rb_kerugian.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rb_kerugianActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(32, 32, 32)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel2)
                            .addComponent(txt_modal, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txt_keuntungan, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txt_piutang, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txt_hutang, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txt_kerugian, javax.swing.GroupLayout.PREFERRED_SIZE, 400, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(8, 8, 8)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(bt_hitung)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(jButton2)
                                        .addGap(18, 18, 18)
                                        .addComponent(jButton3))
                                    .addComponent(rb_keuntungan)
                                    .addComponent(piutang)
                                    .addComponent(rb_piutang)
                                    .addComponent(rb_hutang)
                                    .addComponent(rb_kerugian)))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(393, 393, 393)
                        .addComponent(jLabel1)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 349, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3)))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 73, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 249, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(13, 13, 13)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(bt_hitung)
                            .addComponent(jButton2)
                            .addComponent(jButton3)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(txt_modal, javax.swing.GroupLayout.PREFERRED_SIZE, 25, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(rb_keuntungan)
                        .addGap(0, 0, 0)
                        .addComponent(txt_keuntungan, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(piutang)
                            .addComponent(rb_piutang))
                        .addComponent(txt_piutang, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(rb_hutang)
                        .addGap(0, 0, 0)
                        .addComponent(txt_hutang, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, 0)
                        .addComponent(rb_kerugian)
                        .addGap(0, 0, 0)
                        .addComponent(txt_kerugian, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(121, 121, 121))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void rb_keuntunganActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rb_keuntunganActionPerformed
        // TODO add your handling code here:
        if (rb_keuntungan.isSelected()) {
            // Jika dipilih, tampilkan JTextField
            txt_keuntungan.setVisible(true);
        } else {
            // Jika tidak dipilih, sembunyikan JTextField
            txt_keuntungan.setVisible(false);
        }
        // Re-layout panel untuk menyesuaikan tampilan
        txt_keuntungan.getParent().revalidate();
        txt_keuntungan.getParent().repaint();
    }//GEN-LAST:event_rb_keuntunganActionPerformed

    private void rb_piutangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rb_piutangActionPerformed
        // TODO add your handling code here:
        if (rb_piutang.isSelected()) {
            // Jika dipilih, tampilkan JTextField
            txt_piutang.setVisible(true);
        } else {
            // Jika tidak dipilih, sembunyikan JTextField
            txt_piutang.setVisible(false);
        }
        // Re-layout panel untuk menyesuaikan tampilan
        txt_piutang.getParent().revalidate();
        txt_piutang.getParent().repaint();
    }//GEN-LAST:event_rb_piutangActionPerformed

    private void rb_hutangActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rb_hutangActionPerformed
        // TODO add your handling code here:
        if (rb_hutang.isSelected()) {
            // Jika dipilih, tampilkan JTextField
            txt_hutang.setVisible(true);
        } else {
            // Jika tidak dipilih, sembunyikan JTextField
            txt_hutang.setVisible(false);
        }
        // Re-layout panel untuk menyesuaikan tampilan
        txt_hutang.getParent().revalidate();
        txt_hutang.getParent().repaint();
    }//GEN-LAST:event_rb_hutangActionPerformed

    private void rb_kerugianActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rb_kerugianActionPerformed
        // TODO add your handling code here:
        if (rb_kerugian.isSelected()) {
            // Jika dipilih, tampilkan JTextField
            txt_kerugian.setVisible(true);
        } else {
            // Jika tidak dipilih, sembunyikan JTextField
            txt_kerugian.setVisible(false);
        }
        // Re-layout panel untuk menyesuaikan tampilan
        txt_kerugian.getParent().revalidate();
        txt_kerugian.getParent().repaint();
    }//GEN-LAST:event_rb_kerugianActionPerformed

    private void bt_hitungActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_hitungActionPerformed
        // TODO add your handling code here:
        zakatPerdaganganController controller = new zakatPerdaganganController();

        try {
            double modal = Double.parseDouble(txt_modal.getText());
            double untung = Double.parseDouble(txt_keuntungan.getText());
            double piutang = Double.parseDouble(txt_piutang.getText());
            double hutang = Double.parseDouble(txt_hutang.getText());
            double rugi = Double.parseDouble(txt_kerugian.getText());

            controller.setInput(modal, untung, piutang, hutang, rugi);

            double total = controller.getTotalHarta();
            double nisab = controller.getNisab();

            if (controller.kenaNisab()) {
                double zakat = controller.hitungZakat();
                txt_hasil.setText(
                        "Status: Kena Nisab (≥ Rp " + String.format("%,.0f", nisab) + ")\n"
                        + "Total Harta: Rp " + String.format("%,.0f", total) + "\n"
                        + "Zakat (2.5%): Rp " + String.format("%,.0f", zakat)
                );
            } else {
                txt_hasil.setText(
                        "Status: Tidak Kena Nisab (< Rp " + String.format("%,.0f", nisab) + ")\n"
                        + "Total Harta: Rp " + String.format("%,.0f", total) + "\n"
                        + "Zakat tidak wajib dibayarkan."
                );
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Masukkan semua input dengan angka yang valid!");
        }

    }//GEN-LAST:event_bt_hitungActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
        try {
            zakatPerdaganganController controller = new zakatPerdaganganController();

            double modal = Double.parseDouble(txt_modal.getText().trim());
            double keuntungan = Double.parseDouble(txt_keuntungan.getText().trim());
            double piutang = Double.parseDouble(txt_piutang.getText().trim());
            double hutang = Double.parseDouble(txt_hutang.getText().trim());
            double kerugian = txt_kerugian.getText().trim().isEmpty() ? 0 : Double.parseDouble(txt_kerugian.getText().trim());

            controller.setInput(modal, keuntungan, piutang, hutang, kerugian);

            if (!controller.kenaNisab()) {
                JOptionPane.showMessageDialog(null, "Anda tidak wajib zakat. Tidak bisa melanjutkan ke pembayaran.");
                return;
            }

            boolean sukses = controller.simpanZakat();

            if (sukses) {
                txt_hasil.setText("Zakat perdagangan berhasil disimpan.");
                JOptionPane.showMessageDialog(null, "Sekarang menuju ke menu pembayaran");
                bayar_zakat bayar = new bayar_zakat("perdagangan");
                bayar.show();
            } else {
                txt_hasil.setText("Gagal menyimpan data zakat perdagangan.");
            }

            // Reset
            txt_modal.setText("");
            txt_keuntungan.setText("");
            txt_piutang.setText("");
            txt_hutang.setText("");
            txt_kerugian.setText("");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Pastikan semua input angka valid!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
        txt_modal.setText("");
        txt_keuntungan.setText("");
        txt_piutang.setText("");
        txt_hutang.setText("");
        txt_kerugian.setText("");

    }//GEN-LAST:event_jButton3ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bt_hitung;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel piutang;
    private javax.swing.JRadioButton rb_hutang;
    private javax.swing.JRadioButton rb_kerugian;
    private javax.swing.JRadioButton rb_keuntungan;
    private javax.swing.JRadioButton rb_piutang;
    private javax.swing.JTextArea txt_hasil;
    private javax.swing.JTextField txt_hutang;
    private javax.swing.JTextField txt_kerugian;
    private javax.swing.JTextField txt_keuntungan;
    private javax.swing.JTextField txt_modal;
    private javax.swing.JTextField txt_piutang;
    // End of variables declaration//GEN-END:variables
}
