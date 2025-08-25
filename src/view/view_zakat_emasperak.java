package view;

import controller.zakatEmasPerakController;
import model.Session;
import model.BerdasarkanNisabEmas;
import java.sql.*;
import javax.swing.*;
import koneksi.koneksi;

public class view_zakat_emasperak extends javax.swing.JPanel {

    public view_zakat_emasperak() {
        initComponents();
        hideAtribute();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        rb_emas = new javax.swing.JRadioButton();
        rb_perak = new javax.swing.JRadioButton();
        harga_emas = new javax.swing.JTextField();
        nisab_emas = new javax.swing.JTextField();
        harga_perak = new javax.swing.JTextField();
        nisab_perak = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txt_hasil = new javax.swing.JTextArea();
        label_jumlah_emas = new javax.swing.JLabel();
        txt_jumlahEmas = new javax.swing.JTextField();
        label_jumlah_perak = new javax.swing.JLabel();
        txt_jumlahPerak = new javax.swing.JTextField();
        bt_hitung = new javax.swing.JButton();
        bt_tunaikan = new javax.swing.JButton();

        rb_emas.setFont(new java.awt.Font("Perpetua Titling MT", 1, 14)); // NOI18N
        rb_emas.setText("Emas ?");
        rb_emas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rb_emasActionPerformed(evt);
            }
        });

        rb_perak.setFont(new java.awt.Font("Perpetua Titling MT", 1, 14)); // NOI18N
        rb_perak.setText("Perak ?");
        rb_perak.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rb_perakActionPerformed(evt);
            }
        });

        harga_emas.setBackground(new java.awt.Color(213, 171, 85));
        harga_emas.setFont(new java.awt.Font("Perpetua Titling MT", 1, 15)); // NOI18N
        harga_emas.setText("1.754.620,90");
        harga_emas.setBorder(null);
        harga_emas.setEnabled(false);

        nisab_emas.setBackground(new java.awt.Color(213, 171, 85));
        nisab_emas.setFont(new java.awt.Font("Perpetua Titling MT", 1, 15)); // NOI18N
        nisab_emas.setText("82.450.000");
        nisab_emas.setBorder(null);
        nisab_emas.setEnabled(false);

        harga_perak.setBackground(new java.awt.Color(213, 171, 85));
        harga_perak.setFont(new java.awt.Font("Perpetua Titling MT", 1, 15)); // NOI18N
        harga_perak.setText("13.600");
        harga_perak.setBorder(null);
        harga_perak.setEnabled(false);

        nisab_perak.setBackground(new java.awt.Color(213, 171, 85));
        nisab_perak.setFont(new java.awt.Font("Perpetua Titling MT", 1, 15)); // NOI18N
        nisab_perak.setText("RP. 10.115.000");
        nisab_perak.setBorder(null);
        nisab_perak.setEnabled(false);

        jLabel3.setFont(new java.awt.Font("Perpetua Titling MT", 1, 14)); // NOI18N
        jLabel3.setText("Harga Perak PER GRAM");

        jLabel4.setFont(new java.awt.Font("Perpetua Titling MT", 1, 14)); // NOI18N
        jLabel4.setText("Harga Emas PER GRAM");

        jLabel5.setFont(new java.awt.Font("Perpetua Titling MT", 1, 14)); // NOI18N
        jLabel5.setText("nisab zakat perak");

        jLabel6.setFont(new java.awt.Font("Perpetua Titling MT", 1, 14)); // NOI18N
        jLabel6.setText("NISAB ZAKAT EMAS");

        txt_hasil.setColumns(20);
        txt_hasil.setFont(new java.awt.Font("Monospaced", 1, 12)); // NOI18N
        txt_hasil.setRows(5);
        txt_hasil.setEnabled(false);
        jScrollPane1.setViewportView(txt_hasil);

        label_jumlah_emas.setText("berapa gram emas yang dimiliki ? (nisab 85 gram)");

        label_jumlah_perak.setText("berapa gram perak yang dimiliki ? (nisab 595 gram)");

        bt_hitung.setText("HITUNG");
        bt_hitung.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_hitungActionPerformed(evt);
            }
        });

        bt_tunaikan.setText("TUNAIKAN");
        bt_tunaikan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_tunaikanActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4)
                            .addComponent(harga_emas, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(30, 30, 30)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(nisab_emas, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 65, Short.MAX_VALUE)
                                .addComponent(harga_perak, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jLabel6)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel3)))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(nisab_perak, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel5)))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(rb_emas)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 124, Short.MAX_VALUE)
                                .addComponent(rb_perak))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(9, 9, 9)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(bt_hitung)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 121, Short.MAX_VALUE)
                                        .addComponent(bt_tunaikan))
                                    .addComponent(label_jumlah_perak)
                                    .addComponent(label_jumlah_emas)
                                    .addComponent(txt_jumlahEmas)
                                    .addComponent(txt_jumlahPerak))))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 135, Short.MAX_VALUE)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 398, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(57, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4)
                    .addComponent(jLabel6)
                    .addComponent(jLabel5)
                    .addComponent(jLabel3))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(nisab_perak, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(harga_emas, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(nisab_emas, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(harga_perak, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(104, 104, 104)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 276, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(40, 40, 40)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(rb_emas)
                            .addComponent(rb_perak))
                        .addGap(29, 29, 29)
                        .addComponent(label_jumlah_emas)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txt_jumlahEmas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(label_jumlah_perak)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txt_jumlahPerak, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(56, 56, 56)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(bt_hitung)
                            .addComponent(bt_tunaikan))))
                .addContainerGap(117, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void hideAtribute() {
        label_jumlah_emas.setVisible(false);
        txt_jumlahEmas.setVisible(false);
        label_jumlah_perak.setVisible(false);
        txt_jumlahPerak.setVisible(false);

    }

    private void rb_emasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rb_emasActionPerformed
        // TODO add your handling code here:
        if (rb_emas.isSelected()) {
            // Jika dipilih, tampilkan JTextField
            label_jumlah_emas.setVisible(true);
            txt_jumlahEmas.setVisible(true);

        } else {
            // Jika tidak dipilih, sembunyikan JTextField
            label_jumlah_emas.setVisible(false);
            txt_jumlahEmas.setVisible(false);

        }
        // Re-layout panel untuk menyesuaikan tampilan
        label_jumlah_emas.getParent().revalidate();
        label_jumlah_emas.getParent().repaint();

        txt_jumlahEmas.getParent().revalidate();
        txt_jumlahEmas.getParent().repaint();

    }//GEN-LAST:event_rb_emasActionPerformed

    private void rb_perakActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rb_perakActionPerformed
        // TODO add your handling code here:
        if (rb_perak.isSelected()) {
            // Jika dipilih, tampilkan JTextField
            label_jumlah_perak.setVisible(true);
            txt_jumlahPerak.setVisible(true);
        } else {
            // Jika tidak dipilih, sembunyikan JTextField
            label_jumlah_perak.setVisible(false);
            txt_jumlahPerak.setVisible(false);
        }
        // Re-layout panel untuk menyesuaikan tampilan
        label_jumlah_perak.getParent().revalidate();
        label_jumlah_perak.getParent().repaint();

        txt_jumlahPerak.getParent().revalidate();
        txt_jumlahPerak.getParent().repaint();

    }//GEN-LAST:event_rb_perakActionPerformed

    private void bt_hitungActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_hitungActionPerformed
        // TODO add your handling code here:
        zakatEmasPerakController controller = new zakatEmasPerakController();

        try {
            double jumlahEmas = 0.0;
            double jumlahPerak = 0.0;

            if (!txt_jumlahEmas.getText().trim().isEmpty()) {
                jumlahEmas = Double.parseDouble(txt_jumlahEmas.getText().trim());
            }

            if (!txt_jumlahPerak.getText().trim().isEmpty()) {
                jumlahPerak = Double.parseDouble(txt_jumlahPerak.getText().trim());
            }

            // Cek kalau dua-duanya kosong
            if (jumlahEmas == 0.0 && jumlahPerak == 0.0) {
                txt_hasil.setText("Masukkan minimal salah satu: jumlah emas atau jumlah perak.");
                return;
            }

            controller.setData(jumlahEmas, jumlahPerak);

            String info = controller.getInfo();
            txt_hasil.setText(info);

        } catch (NumberFormatException e) {
            txt_hasil.setText("Input tidak valid. Masukkan angka yang benar.");
        }
    }//GEN-LAST:event_bt_hitungActionPerformed

    private void bt_tunaikanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_tunaikanActionPerformed
        zakatEmasPerakController controller = new zakatEmasPerakController();

        try {
            String inputEmas = txt_jumlahEmas.getText().trim();
            String inputPerak = txt_jumlahPerak.getText().trim();

            // Validasi: tidak boleh isi keduanya sekaligus
            if (!inputEmas.isEmpty() && !inputPerak.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Silakan isi hanya salah satu: emas ATAU perak.");
                return;
            }

            if (!inputEmas.isEmpty()) {
                try {
                    double jumlahEmas = Double.parseDouble(inputEmas);
                    controller.setData(jumlahEmas, 0); // hanya emas

                    if (controller.kenaNisabEmas()) {
                        if (controller.simpanZakatEmas(jumlahEmas)) {
                            JOptionPane.showMessageDialog(this, "Zakat emas berhasil disimpan. Menuju pembayaran.");
                            new bayar_zakat("emas").setVisible(true);
                        }
                    } else {
                        JOptionPane.showMessageDialog(this, "Jumlah emas belum mencapai nisab. Tidak wajib zakat.");
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(this, "Masukkan angka valid untuk jumlah emas.");
                }
            } else if (!inputPerak.isEmpty()) {
                try {
                    double jumlahPerak = Double.parseDouble(inputPerak);
                    controller.setData(0, jumlahPerak); // hanya perak

                    if (controller.kenaNisabPerak()) {
                        if (controller.simpanZakatPerak(jumlahPerak)) {
                            JOptionPane.showMessageDialog(this, "Zakat perak berhasil disimpan. Menuju pembayaran.");
                            new bayar_zakat("perak").setVisible(true);
                        }
                    } else {
                        JOptionPane.showMessageDialog(this, "Jumlah perak belum mencapai nisab. Tidak wajib zakat.");
                    }
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(this, "Masukkan angka valid untuk jumlah perak.");
                }
            } else {
                JOptionPane.showMessageDialog(this, "Silakan isi jumlah emas atau perak terlebih dahulu.");
            }

            // Reset input dan hasil
            txt_hasil.setText("Silakan isi data baru jika ingin menghitung ulang.");
            txt_jumlahEmas.setText("");
            txt_jumlahPerak.setText("");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Terjadi kesalahan: " + e.getMessage());
        }


    }//GEN-LAST:event_bt_tunaikanActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bt_hitung;
    private javax.swing.JButton bt_tunaikan;
    private javax.swing.JTextField harga_emas;
    private javax.swing.JTextField harga_perak;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel label_jumlah_emas;
    private javax.swing.JLabel label_jumlah_perak;
    private javax.swing.JTextField nisab_emas;
    private javax.swing.JTextField nisab_perak;
    private javax.swing.JRadioButton rb_emas;
    private javax.swing.JRadioButton rb_perak;
    private javax.swing.JTextArea txt_hasil;
    private javax.swing.JTextField txt_jumlahEmas;
    private javax.swing.JTextField txt_jumlahPerak;
    // End of variables declaration//GEN-END:variables
}
