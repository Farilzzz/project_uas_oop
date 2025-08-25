package view;

import controller.zakatPertanianController;
import model.Session;
import model.BerdasarkanNisabPertanian;
import java.sql.*;
import javax.swing.*;
import koneksi.koneksi;

public class view_zakat_gandum extends javax.swing.JPanel {

    public view_zakat_gandum() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        irigasi_choose = new javax.swing.JComboBox<>();
        jLabel12 = new javax.swing.JLabel();
        lb = new javax.swing.JLabel();
        hlb = new javax.swing.JLabel();
        txt_hasil_panen = new javax.swing.JTextField();
        txt_harga_jual = new javax.swing.JTextField();
        txt_biaya_lain = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        txt_hasil = new javax.swing.JTextArea();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();

        jLabel1.setText("ZAKAT GANDUM");

        jLabel2.setText("Jenis Pengairan ");

        irigasi_choose.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Air Hujan", "Buatan" }));

        jLabel12.setText("Biaya Lainnya untuk produksi");

        lb.setText("Jumlah Hasil Panen GANDUM (kg)");

        hlb.setText("Harga jual komoditas (per Kg)");

        txt_hasil.setColumns(20);
        txt_hasil.setRows(5);
        jScrollPane1.setViewportView(txt_hasil);

        jButton1.setText("hitung");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setText("tunaikan");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setText("clear");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jLabel3.setText("Hasil : ");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(hlb)
                            .addComponent(lb)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(txt_hasil_panen, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 186, Short.MAX_VALUE)
                                .addComponent(txt_harga_jual, javax.swing.GroupLayout.Alignment.LEADING))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(jButton1)
                                .addGap(18, 18, 18)
                                .addComponent(jButton2)
                                .addGap(18, 18, 18)
                                .addComponent(jButton3))
                            .addComponent(jLabel2)
                            .addComponent(irigasi_choose, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txt_biaya_lain, javax.swing.GroupLayout.PREFERRED_SIZE, 186, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(97, 97, 97)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 294, Short.MAX_VALUE)
                            .addComponent(jLabel3))
                        .addGap(59, 59, 59))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jLabel1)
                        .addGap(280, 280, 280))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 28, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 253, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lb)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txt_hasil_panen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(15, 15, 15)
                        .addComponent(hlb)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txt_harga_jual, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(irigasi_choose, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(22, 22, 22)
                        .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 14, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(5, 5, 5)
                        .addComponent(txt_biaya_lain, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton1)
                            .addComponent(jButton2)
                            .addComponent(jButton3))))
                .addGap(172, 172, 172))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed

        try {

            double hasilPanen = Double.parseDouble(txt_hasil_panen.getText().trim());
            double hargaPerKg = Double.parseDouble(txt_harga_jual.getText().trim());
            double biayaProduksi = Double.parseDouble(txt_biaya_lain.getText().trim());
            String jenisIrigasi = irigasi_choose.getSelectedItem().toString();

            if (txt_hasil_panen.getText().trim().isEmpty()
                    || txt_harga_jual.getText().trim().isEmpty()
                    || txt_biaya_lain.getText().trim().isEmpty()) {
                txt_hasil.setText("Semua kolom harus diisi.");
                return;
            }

            zakatPertanianController controller = new zakatPertanianController();
            controller.setData(hasilPanen, hargaPerKg, biayaProduksi, jenisIrigasi);
            controller.setJenisTanaman("Gandum");

            txt_hasil.setText(controller.getInfoZakat());

        } catch (NumberFormatException ex) {
            txt_hasil.setText("Masukkan angka yang valid pada semua kolom input.");
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        try {
            double hasilPanenKg = Double.parseDouble(txt_hasil_panen.getText().trim());
            double hargaPerKg = Double.parseDouble(txt_harga_jual.getText().trim());
            String biayaStr = txt_biaya_lain.getText().trim();
            double biayaProduksi = biayaStr.isEmpty() ? 0 : Double.parseDouble(biayaStr);
            String jenisIrigasi = irigasi_choose.getSelectedItem().toString();

            zakatPertanianController controller = new zakatPertanianController();
            controller.setData(hasilPanenKg, hargaPerKg, biayaProduksi, jenisIrigasi);

            if (!controller.kenaNisab()) {
                txt_hasil.setText("Tidak wajib zakat karena hasil panen < " + controller.getNisabKg() + " kg.");
                JOptionPane.showMessageDialog(null, "Anda tidak wajib zakat. Tidak bisa melanjutkan ke pembayaran.");
                return;
            }

            boolean berhasil = controller.simpanKeDatabase();
            if (berhasil) {
                txt_hasil.setText("Zakat gandum berhasil disimpan.\n"
                        + "Zakat: " + controller.getZakatKg() + " kg\n"
                        + "Setara: Rp " + String.format("%,.2f", controller.getZakatUang()));

                // Kosongin field
                txt_hasil_panen.setText("");
                txt_harga_jual.setText("");
                txt_biaya_lain.setText("");

                JOptionPane.showMessageDialog(null, "Sekarang menuju ke menu pembayaran");
                bayar_zakat bayar = new bayar_zakat("gandum");
                bayar.show();
            } else {
                txt_hasil.setText("❌ Gagal menyimpan data zakat.");
            }

        } catch (NumberFormatException e) {
            txt_hasil.setText("Masukkan angka yang valid di semua kolom input.");
        }

    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
        txt_hasil_panen.setText("");
        txt_harga_jual.setText("");
        txt_biaya_lain.setText("");
        txt_hasil.setText("");
    }//GEN-LAST:event_jButton3ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel hlb;
    private javax.swing.JComboBox<String> irigasi_choose;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lb;
    private javax.swing.JTextField txt_biaya_lain;
    private javax.swing.JTextField txt_harga_jual;
    private javax.swing.JTextArea txt_hasil;
    private javax.swing.JTextField txt_hasil_panen;
    // End of variables declaration//GEN-END:variables
}
