package view;

import controller.zakatPenghasilanController;
import javax.swing.*;

public class view_zakat_penghasilan extends javax.swing.JPanel {

    public view_zakat_penghasilan() {
        initComponents();

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        txt_bulanan = new javax.swing.JTextField();
        label_bulanan = new javax.swing.JLabel();
        rb_bulanan = new javax.swing.JRadioButton();
        rb_tahunan = new javax.swing.JRadioButton();
        label_tahunan = new javax.swing.JLabel();
        txt_tahunan = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txt_penghasilan_lain = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txt_kebutuhan_lainnya = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        txt_hasil = new javax.swing.JTextArea();
        jLabel6 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();

        jLabel1.setText("ZAKAT PENGHASILAN");

        label_bulanan.setText("Penghasilan / gaji per bulan Rp : ");

        rb_bulanan.setText("Bulanan");
        rb_bulanan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rb_bulananActionPerformed(evt);
            }
        });

        rb_tahunan.setText("Tahunan");
        rb_tahunan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rb_tahunanActionPerformed(evt);
            }
        });

        label_tahunan.setText("Penghasilan / gaji per Tahun Rp : ");

        jLabel4.setText("Penghasilan lain : ");

        jLabel5.setText("Kebutuhan Lainnya :");

        txt_hasil.setColumns(20);
        txt_hasil.setRows(5);
        jScrollPane1.setViewportView(txt_hasil);

        jLabel6.setText("Hasil");

        jButton1.setText("Clear");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setText("Hitung");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setText("Tunaikan");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(420, 420, 420)
                .addComponent(jLabel1))
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(rb_bulanan)
                .addGap(17, 17, 17)
                .addComponent(rb_tahunan)
                .addGap(323, 323, 323)
                .addComponent(jLabel6))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(label_bulanan)
                            .addComponent(label_tahunan)
                            .addComponent(jLabel4)
                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(8, 8, 8)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(txt_bulanan, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txt_tahunan, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txt_penghasilan_lain, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txt_kebutuhan_lainnya, javax.swing.GroupLayout.PREFERRED_SIZE, 270, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jButton2)
                        .addGap(17, 17, 17)
                        .addComponent(jButton3)
                        .addGap(8, 8, 8)
                        .addComponent(jButton1)))
                .addGap(30, 30, 30)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 360, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(10, 10, 10)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(40, 40, 40)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(rb_bulanan)
                    .addComponent(rb_tahunan)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(20, 20, 20)
                        .addComponent(jLabel6)))
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(label_bulanan)
                                .addGap(16, 16, 16)
                                .addComponent(label_tahunan)
                                .addGap(26, 26, 26)
                                .addComponent(jLabel4)
                                .addGap(16, 16, 16)
                                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(txt_bulanan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(10, 10, 10)
                                .addComponent(txt_tahunan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(20, 20, 20)
                                .addComponent(txt_penghasilan_lain, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(10, 10, 10)
                                .addComponent(txt_kebutuhan_lainnya, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jButton2)
                            .addComponent(jButton3)
                            .addComponent(jButton1)))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 280, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void rb_tahunanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rb_tahunanActionPerformed
        // TODO add your handling code here:
        txt_tahunan.setEnabled(true);      // aktifin tahunan
        txt_bulanan.setEnabled(false);     // matiin bulanan
        txt_bulanan.setText("");
    }//GEN-LAST:event_rb_tahunanActionPerformed

    private void rb_bulananActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rb_bulananActionPerformed
        // TODO add your handling code here:
        txt_bulanan.setEnabled(true);      // aktifin bulanan
        txt_tahunan.setEnabled(false);     // matiin tahunan
        txt_tahunan.setText("");
    }//GEN-LAST:event_rb_bulananActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
        zakatPenghasilanController controller = new zakatPenghasilanController();

        try {
            double penghasilanLain = Double.parseDouble(txt_penghasilan_lain.getText());
            double kebutuhanLain = Double.parseDouble(txt_kebutuhan_lainnya.getText());

            if (rb_bulanan.isSelected()) {
                double gajiBulanan = Double.parseDouble(txt_bulanan.getText());
                controller.setInputBulanan(gajiBulanan, penghasilanLain, kebutuhanLain);
            } else if (rb_tahunan.isSelected()) {
                double gajiTahunan = Double.parseDouble(txt_tahunan.getText());
                controller.setInputTahunan(gajiTahunan, penghasilanLain, kebutuhanLain);
            } else {
                txt_hasil.setText("Pilih jenis penghasilan: bulanan atau tahunan");
                return;
            }

            String hasil = "Total Penghasilan Tahunan: Rp " + String.format("%,.0f", controller.getTotalPenghasilanTahunan()) + "\n";

            if (controller.kenaNisab()) {
                hasil += "Wajib Zakat\n";
                hasil += "Zakat Tahunan: Rp " + String.format("%,.0f", controller.hitungZakatTahunan()) + "\n";
                hasil += "Zakat Bulanan: Rp " + String.format("%,.0f", controller.hitungZakatBulanan());
            } else {
                hasil += "Tidak Wajib Zakat (Nisab: Rp " + String.format("%,.0f", controller.getNisab()) + ")";
            }

            txt_hasil.setText(hasil);

        } catch (NumberFormatException e) {
            txt_hasil.setText("Pastikan semua input angka valid!");
        }

    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
        try {
            zakatPenghasilanController controller = new zakatPenghasilanController();

            // Ambil input & validasi angka
            double penghasilanLain = txt_penghasilan_lain.getText().trim().isEmpty() ? 0 : Double.parseDouble(txt_penghasilan_lain.getText().trim());
            double kebutuhanLain = txt_kebutuhan_lainnya.getText().trim().isEmpty() ? 0 : Double.parseDouble(txt_kebutuhan_lainnya.getText().trim());

            if (rb_bulanan.isSelected()) {
                if (txt_bulanan.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Gaji bulanan tidak boleh kosong.");
                    return;
                }

                double gajiBulanan = Double.parseDouble(txt_bulanan.getText().trim());
                controller.setInputBulanan(gajiBulanan, penghasilanLain, kebutuhanLain);

            } else if (rb_tahunan.isSelected()) {
                if (txt_tahunan.getText().trim().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Gaji tahunan tidak boleh kosong.");
                    return;
                }

                double gajiTahunan = Double.parseDouble(txt_tahunan.getText().trim());
                controller.setInputTahunan(gajiTahunan, penghasilanLain, kebutuhanLain);

            } else {
                JOptionPane.showMessageDialog(null, "Pilih jenis penghasilan: Bulanan atau Tahunan");
                return;
            }

            // Simpan ke database (hanya kalau kena nisab)
            boolean sukses = controller.simpanZakat();

            if (sukses) {
                txt_hasil.setText("✅ Zakat penghasilan berhasil disimpan.");
                JOptionPane.showMessageDialog(null, "Sekarang menuju ke menu pembayaran");
                bayar_zakat bayar = new bayar_zakat("penghasilan");
                bayar.show();
            } else {
                JOptionPane.showMessageDialog(null, "❌ Anda tidak wajib zakat. Tidak bisa melanjutkan ke pembayaran.");
            }

            // Reset field
            txt_bulanan.setText("");
            txt_tahunan.setText("");
            txt_penghasilan_lain.setText("");
            txt_kebutuhan_lainnya.setText("");

        } catch (NumberFormatException e) {
            txt_hasil.setText("Masukkan angka yang valid di semua kolom input.");
        } catch (Exception e) {
            txt_hasil.setText("Terjadi kesalahan: " + e.getMessage());
        }


    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        txt_bulanan.setText("");
        txt_tahunan.setText("");
        txt_penghasilan_lain.setText("");
        txt_kebutuhan_lainnya.setText("");
    }//GEN-LAST:event_jButton1ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel label_bulanan;
    private javax.swing.JLabel label_tahunan;
    private javax.swing.JRadioButton rb_bulanan;
    private javax.swing.JRadioButton rb_tahunan;
    private javax.swing.JTextField txt_bulanan;
    private javax.swing.JTextArea txt_hasil;
    private javax.swing.JTextField txt_kebutuhan_lainnya;
    private javax.swing.JTextField txt_penghasilan_lain;
    private javax.swing.JTextField txt_tahunan;
    // End of variables declaration//GEN-END:variables
}
