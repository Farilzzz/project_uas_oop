package view;

import controller.zakatPertanianController;
import model.Session;
import model.BerdasarkanNisabPertanian;
import java.sql.Connection;
import java.sql.*;
import javax.swing.JOptionPane;
import koneksi.koneksi;

public class view_zakat_kurma_anggur extends javax.swing.JPanel {

    public view_zakat_kurma_anggur() {
        initComponents();
        hideAttribute();
    }

    private void hideAttribute() {
        label_hasilPanenKurma.setVisible(false);
        txt_hasilPanenKurma.setVisible(false);
        label_hargaJual.setVisible(false);
        txt_hargaJualKurma.setVisible(false);
        label_hasilPanenAnggur.setVisible(false);
        txt_hasilPanenAnggur.setVisible(false);
        label_hargaJualKomoditas.setVisible(false);
        txt_hargaJualAnggur.setVisible(false);

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        rb_kurma = new javax.swing.JRadioButton();
        rb_anggur = new javax.swing.JRadioButton();
        label_hasilPanenKurma = new javax.swing.JLabel();
        txt_hasilPanenKurma = new javax.swing.JTextField();
        label_hargaJual = new javax.swing.JLabel();
        txt_hargaJualKurma = new javax.swing.JTextField();
        label_hasilPanenAnggur = new javax.swing.JLabel();
        txt_hasilPanenAnggur = new javax.swing.JTextField();
        label_hargaJualKomoditas = new javax.swing.JLabel();
        txt_hargaJualAnggur = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        irigasi_choose = new javax.swing.JComboBox<>();
        jLabel12 = new javax.swing.JLabel();
        txt_biaya_lain = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        output = new javax.swing.JTextArea();
        jLabel3 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();

        rb_kurma.setFont(new java.awt.Font("Perpetua Titling MT", 1, 14)); // NOI18N
        rb_kurma.setText("Kurma");
        rb_kurma.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rb_kurmaActionPerformed(evt);
            }
        });

        rb_anggur.setFont(new java.awt.Font("Perpetua Titling MT", 1, 14)); // NOI18N
        rb_anggur.setText("anggur");
        rb_anggur.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rb_anggurActionPerformed(evt);
            }
        });

        label_hasilPanenKurma.setText("Jumlah hasil panen kurma (kg) : ");

        label_hargaJual.setText("Harga jual komoditas (kg) : ");

        label_hasilPanenAnggur.setText("Jumlah hasil panen Anggur (kg) : ");

        label_hargaJualKomoditas.setText("Harga jual komoditas (kg) : ");

        jLabel1.setText("Zakat Kurma dan Anggur");

        jLabel2.setText("Jenis Pengairan ");

        irigasi_choose.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Air Hujan", "Buatan" }));

        jLabel12.setText("Biaya Lainnya untuk produksi");

        output.setColumns(20);
        output.setRows(5);
        jScrollPane1.setViewportView(output);

        jLabel3.setText("Hasil : ");

        jButton1.setText("Hitung");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setText("Tunaikan");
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

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(rb_kurma)
                        .addGap(18, 18, 18)
                        .addComponent(rb_anggur))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(label_hargaJualKomoditas)
                        .addComponent(label_hasilPanenAnggur)
                        .addComponent(label_hasilPanenKurma)
                        .addComponent(txt_hasilPanenKurma)
                        .addComponent(label_hargaJual)
                        .addComponent(txt_hargaJualKurma)
                        .addComponent(txt_hasilPanenAnggur)
                        .addComponent(txt_hargaJualAnggur, javax.swing.GroupLayout.PREFERRED_SIZE, 242, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel2)
                    .addComponent(irigasi_choose, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 195, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txt_biaya_lain, javax.swing.GroupLayout.PREFERRED_SIZE, 186, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jButton1)
                        .addGap(18, 18, 18)
                        .addComponent(jButton2)
                        .addGap(18, 18, 18)
                        .addComponent(jButton3)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 59, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jLabel1))
                        .addGap(243, 243, 243))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 374, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 45, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(irigasi_choose, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(22, 22, 22)
                        .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 14, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(5, 5, 5)
                        .addComponent(txt_biaya_lain, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(rb_kurma)
                            .addComponent(rb_anggur))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(label_hasilPanenKurma)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txt_hasilPanenKurma, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(label_hargaJual)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txt_hargaJualKurma, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(label_hasilPanenAnggur)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txt_hasilPanenAnggur, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(label_hargaJualKomoditas)
                        .addGap(8, 8, 8)
                        .addComponent(txt_hargaJualAnggur, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jButton1)
                            .addComponent(jButton2)
                            .addComponent(jButton3)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 326, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(64, 64, 64))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void rb_kurmaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rb_kurmaActionPerformed
        // TODO add your handling code here:
        if (rb_kurma.isSelected()) {
            // Jika dipilih, tampilkan JTextField
            label_hasilPanenKurma.setVisible(true);
            txt_hasilPanenKurma.setVisible(true);
            label_hargaJual.setVisible(true);
            txt_hargaJualKurma.setVisible(true);
        } else {
            // Jika tidak dipilih, sembunyikan JTextField
            label_hasilPanenKurma.setVisible(false);
            txt_hasilPanenKurma.setVisible(false);
            label_hargaJual.setVisible(false);
            txt_hargaJualKurma.setVisible(false);
        }
        // Re-layout panel untuk menyesuaikan tampilan
        label_hasilPanenKurma.getParent().revalidate();
        label_hasilPanenKurma.getParent().repaint();

        txt_hasilPanenKurma.getParent().revalidate();
        txt_hasilPanenKurma.getParent().repaint();

        label_hargaJual.getParent().revalidate();
        label_hargaJual.getParent().repaint();

        txt_hargaJualKurma.getParent().revalidate();
        txt_hargaJualKurma.getParent().repaint();

    }//GEN-LAST:event_rb_kurmaActionPerformed

    private void rb_anggurActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rb_anggurActionPerformed
        // TODO add your handling code here:
        if (rb_anggur.isSelected()) {
            // Jika dipilih, tampilkan JTextField
            label_hasilPanenAnggur.setVisible(true);
            txt_hasilPanenAnggur.setVisible(true);
            label_hargaJualKomoditas.setVisible(true);
            txt_hargaJualAnggur.setVisible(true);
        } else {
            // Jika tidak dipilih, sembunyikan JTextField
            label_hasilPanenAnggur.setVisible(false);
            txt_hasilPanenAnggur.setVisible(false);
            label_hargaJualKomoditas.setVisible(false);
            txt_hargaJualAnggur.setVisible(false);
        }
        // Re-layout panel untuk menyesuaikan tampilan
        label_hasilPanenAnggur.getParent().revalidate();
        label_hasilPanenAnggur.getParent().repaint();

        txt_hasilPanenAnggur.getParent().revalidate();
        txt_hasilPanenAnggur.getParent().repaint();

        label_hargaJualKomoditas.getParent().revalidate();
        label_hargaJualKomoditas.getParent().repaint();

        txt_hargaJualAnggur.getParent().revalidate();
        txt_hargaJualAnggur.getParent().repaint();

    }//GEN-LAST:event_rb_anggurActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
        try {
            boolean adaKurma = !txt_hasilPanenKurma.getText().isEmpty();
            boolean adaAnggur = !txt_hasilPanenAnggur.getText().isEmpty();

            // Cegah input dua sekaligus
            if (adaKurma && adaAnggur) {
                JOptionPane.showMessageDialog(null, "Isi hanya salah satu: Kurma atau Anggur, bukan keduanya.");
                return;
            }

            if (!adaKurma && !adaAnggur) {
                JOptionPane.showMessageDialog(null, "Silakan isi salah satu jenis panen: Kurma atau Anggur.");
                return;
            }

            String irigasi = irigasi_choose.getSelectedItem().toString();
            double biayaProduksi = txt_biaya_lain.getText().trim().isEmpty() ? 0 : Double.parseDouble(txt_biaya_lain.getText().trim());

            zakatPertanianController controller = new zakatPertanianController();
            StringBuilder hasil = new StringBuilder("Hasil Perhitungan Zakat:\n");

            if (adaKurma) {
                double panenKurma = Double.parseDouble(txt_hasilPanenKurma.getText());
                double hargaKurma = Double.parseDouble(txt_hargaJualKurma.getText());

                boolean sukses = controller.simpanZakatBuah("kurma", panenKurma, hargaKurma, biayaProduksi, irigasi);

                if (sukses) {
                    hasil.append("\nZakat Kurma berhasil disimpan.");
                    JOptionPane.showMessageDialog(null, "Sekarang menuju ke menu pembayaran");
                    new bayar_zakat("kurma").setVisible(true);
                } else {
                    hasil.append("\nZakat Kurma tidak wajib (kurang dari nisab).");
                    JOptionPane.showMessageDialog(null, "Kurma tidak wajib zakat. Tidak bisa melanjutkan ke pembayaran.");
                }
            }

            if (adaAnggur) {
                double panenAnggur = Double.parseDouble(txt_hasilPanenAnggur.getText());
                double hargaAnggur = Double.parseDouble(txt_hargaJualAnggur.getText());

                boolean sukses = controller.simpanZakatBuah("anggur", panenAnggur, hargaAnggur, biayaProduksi, irigasi);

                if (sukses) {
                    hasil.append("\nZakat Anggur berhasil disimpan.");
                    JOptionPane.showMessageDialog(null, "Sekarang menuju ke menu pembayaran");
                    new bayar_zakat("anggur").setVisible(true);
                } else {
                    hasil.append("\nZakat Anggur tidak wajib (kurang dari nisab).");
                    JOptionPane.showMessageDialog(null, "Anggur tidak wajib zakat. Tidak bisa melanjutkan ke pembayaran.");
                }
            }

            output.setText(hasil.toString());

            // Reset input
            txt_hasilPanenKurma.setText("");
            txt_hasilPanenAnggur.setText("");
            txt_hargaJualKurma.setText("");
            txt_hargaJualAnggur.setText("");
            txt_biaya_lain.setText("");

        } catch (NumberFormatException e) {
            output.setText("Masukkan angka yang valid untuk panen/harga.");
        } catch (Exception e) {
            output.setText("Terjadi kesalahan: " + e.getMessage());
        }


    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        try {
            String irigasi = irigasi_choose.getSelectedItem().toString();
            double biayaProduksi = Double.parseDouble(txt_biaya_lain.getText().trim());

            String hasil = "=== HASIL PERHITUNGAN ZAKAT KURMA & ANGGUR ===\n";

            boolean isInput = false;

            // Kurma
            if (!txt_hasilPanenKurma.getText().trim().isEmpty() && !txt_hargaJualKurma.getText().trim().isEmpty()) {
                double panenKurma = Double.parseDouble(txt_hasilPanenKurma.getText().trim());
                double hargaKurma = Double.parseDouble(txt_hargaJualKurma.getText().trim());

                zakatPertanianController controllerKurma = new zakatPertanianController();
                controllerKurma.setData(panenKurma, hargaKurma, biayaProduksi, irigasi);
                controllerKurma.setJenisTanaman("Kurma");

                hasil += "\n--- KURMA ---\n";
                hasil += controllerKurma.getInfoZakat() + "\n";

                isInput = true;
            }

            // Anggur
            if (!txt_hasilPanenAnggur.getText().trim().isEmpty() && !txt_hargaJualAnggur.getText().trim().isEmpty()) {
                double panenAnggur = Double.parseDouble(txt_hasilPanenAnggur.getText().trim());
                double hargaAnggur = Double.parseDouble(txt_hargaJualAnggur.getText().trim());

                zakatPertanianController controllerAnggur = new zakatPertanianController();
                controllerAnggur.setData(panenAnggur, hargaAnggur, biayaProduksi, irigasi);
                controllerAnggur.setJenisTanaman("Anggur");

                hasil += "\n--- ANGGUR ---\n";
                hasil += controllerAnggur.getInfoZakat() + "\n";

                isInput = true;
            }

            if (!isInput) {
                output.setText("Silakan isi salah satu panen Kurma atau Anggur.");
            } else {
                output.setText(hasil);
            }

        } catch (NumberFormatException e) {
            output.setText("Masukkan angka yang valid pada semua kolom input.");
        }


    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
        txt_hasilPanenKurma.setText("");
        txt_hasilPanenAnggur.setText("");
        txt_hargaJualKurma.setText("");
        txt_hargaJualAnggur.setText("");
        txt_biaya_lain.setText("");
    }//GEN-LAST:event_jButton3ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> irigasi_choose;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel label_hargaJual;
    private javax.swing.JLabel label_hargaJualKomoditas;
    private javax.swing.JLabel label_hasilPanenAnggur;
    private javax.swing.JLabel label_hasilPanenKurma;
    private javax.swing.JTextArea output;
    private javax.swing.JRadioButton rb_anggur;
    private javax.swing.JRadioButton rb_kurma;
    private javax.swing.JTextField txt_biaya_lain;
    private javax.swing.JTextField txt_hargaJualAnggur;
    private javax.swing.JTextField txt_hargaJualKurma;
    private javax.swing.JTextField txt_hasilPanenAnggur;
    private javax.swing.JTextField txt_hasilPanenKurma;
    // End of variables declaration//GEN-END:variables
}
