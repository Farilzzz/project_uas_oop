package view;

import controller.zakatPeternakanController;
import javax.swing.JOptionPane;

public class view_zakat_peternakan extends javax.swing.JPanel {

    public view_zakat_peternakan() {
        initComponents();
        hideButton();
    }

    private void hideButton() {
        //kambing
        label_jumlah_kambing.setVisible(false);
        txt_jumlah_kambing.setVisible(false);

        //sapi
        label_jumlah_sapi.setVisible(false);
        txt_jumlah_sapi.setVisible(false);

        //unta
        label_jumlah_unta.setVisible(false);
        txt_jumlah_unta.setVisible(false);

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        rb_kambing = new javax.swing.JRadioButton();
        rb_sapi = new javax.swing.JRadioButton();
        rb_unta = new javax.swing.JRadioButton();
        label_jumlah_kambing = new javax.swing.JLabel();
        txt_jumlah_kambing = new javax.swing.JTextField();
        label_jumlah_sapi = new javax.swing.JLabel();
        txt_jumlah_sapi = new javax.swing.JTextField();
        label_jumlah_unta = new javax.swing.JLabel();
        txt_jumlah_unta = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        output = new javax.swing.JTextArea();
        jLabel3 = new javax.swing.JLabel();
        bt_hitung = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();

        jLabel1.setFont(new java.awt.Font("Perpetua Titling MT", 1, 12)); // NOI18N
        jLabel1.setText("Pilih Jenis Hewan yang Anda Miliki :");

        rb_kambing.setFont(new java.awt.Font("Perpetua Titling MT", 1, 12)); // NOI18N
        rb_kambing.setText("Kambing");
        rb_kambing.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rb_kambingActionPerformed(evt);
            }
        });

        rb_sapi.setFont(new java.awt.Font("Perpetua Titling MT", 1, 12)); // NOI18N
        rb_sapi.setText("Sapi");
        rb_sapi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rb_sapiActionPerformed(evt);
            }
        });

        rb_unta.setFont(new java.awt.Font("Perpetua Titling MT", 1, 12)); // NOI18N
        rb_unta.setText("Unta");
        rb_unta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                rb_untaActionPerformed(evt);
            }
        });

        label_jumlah_kambing.setFont(new java.awt.Font("Perpetua Titling MT", 1, 12)); // NOI18N
        label_jumlah_kambing.setText("Jumlah Kambing Anda :");

        label_jumlah_sapi.setFont(new java.awt.Font("Perpetua Titling MT", 1, 12)); // NOI18N
        label_jumlah_sapi.setText("Jumlah Sapi Anda :");

        label_jumlah_unta.setFont(new java.awt.Font("Perpetua Titling MT", 1, 12)); // NOI18N
        label_jumlah_unta.setText("Jumlah Unta Anda :");

        jLabel2.setText("ZAKAT PETERNAKAN");

        output.setColumns(20);
        output.setRows(5);
        jScrollPane1.setViewportView(output);

        jLabel3.setText("HASIL : ");

        bt_hitung.setText("hitung");
        bt_hitung.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                bt_hitungActionPerformed(evt);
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
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(450, 450, 450)
                        .addComponent(jLabel2))
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(rb_kambing)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(rb_sapi)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(rb_unta))
                            .addComponent(jLabel1)
                            .addComponent(label_jumlah_kambing)
                            .addComponent(txt_jumlah_kambing, javax.swing.GroupLayout.PREFERRED_SIZE, 290, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(bt_hitung)
                                .addGap(109, 109, 109)
                                .addComponent(jButton3)))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel3)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 416, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txt_jumlah_unta, javax.swing.GroupLayout.PREFERRED_SIZE, 290, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(label_jumlah_unta))
                                .addGap(18, 18, 18)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(label_jumlah_sapi)
                                    .addComponent(txt_jumlah_sapi, javax.swing.GroupLayout.PREFERRED_SIZE, 290, javax.swing.GroupLayout.PREFERRED_SIZE))))))
                .addContainerGap(220, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(jLabel2)
                        .addGap(60, 60, 60)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(rb_kambing)
                            .addComponent(rb_sapi)
                            .addComponent(rb_unta))
                        .addGap(18, 18, 18)
                        .addComponent(label_jumlah_kambing)
                        .addGap(1, 1, 1))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(label_jumlah_unta)
                            .addComponent(label_jumlah_sapi))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)))
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(txt_jumlah_sapi, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)
                    .addComponent(txt_jumlah_unta, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txt_jumlah_kambing, javax.swing.GroupLayout.Alignment.LEADING))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(bt_hitung)
                        .addComponent(jButton3)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void rb_kambingActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rb_kambingActionPerformed
        // TODO add your handling code here:
        if (rb_kambing.isSelected()) {
            // Jika dipilih, tampilkan JTextField
            label_jumlah_kambing.setVisible(true);
            txt_jumlah_kambing.setVisible(true);

        } else {
            // Jika tidak dipilih, sembunyikan JTextField
            label_jumlah_kambing.setVisible(false);
            txt_jumlah_kambing.setVisible(false);

        }
        // Re-layout panel untuk menyesuaikan tampilan
        label_jumlah_kambing.getParent().revalidate();
        txt_jumlah_kambing.getParent().repaint();

    }//GEN-LAST:event_rb_kambingActionPerformed

    private void rb_sapiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rb_sapiActionPerformed
        // TODO add your handling code here:
        if (rb_sapi.isSelected()) {
            // Jika dipilih, tampilkan JTextField
            label_jumlah_sapi.setVisible(true);
            txt_jumlah_sapi.setVisible(true);

        } else {
            // Jika tidak dipilih, sembunyikan JTextField
            label_jumlah_sapi.setVisible(false);
            txt_jumlah_sapi.setVisible(false);

        }
        // Re-layout panel untuk menyesuaikan tampilan
        label_jumlah_sapi.getParent().revalidate();
        txt_jumlah_sapi.getParent().repaint();
    }//GEN-LAST:event_rb_sapiActionPerformed

    private void rb_untaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_rb_untaActionPerformed
        // TODO add your handling code here:
        if (rb_unta.isSelected()) {
            // Jika dipilih, tampilkan JTextField
            label_jumlah_unta.setVisible(true);
            txt_jumlah_unta.setVisible(true);
        } else {
            // Jika tidak dipilih, sembunyikan JTextField
            label_jumlah_unta.setVisible(false);
            txt_jumlah_unta.setVisible(false);
        }
        // Re-layout panel untuk menyesuaikan tampilan
        label_jumlah_unta.getParent().revalidate();
        txt_jumlah_unta.getParent().repaint();
    }//GEN-LAST:event_rb_untaActionPerformed

    private void bt_hitungActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_bt_hitungActionPerformed
        // TODO add your handling code here:
   try {
        int kambing = 0, sapi = 0, unta = 0;

        if (!txt_jumlah_kambing.getText().trim().isEmpty()) {
            kambing = Integer.parseInt(txt_jumlah_kambing.getText().trim());
        }

        if (!txt_jumlah_sapi.getText().trim().isEmpty()) {
            sapi = Integer.parseInt(txt_jumlah_sapi.getText().trim());
        }

        if (!txt_jumlah_unta.getText().trim().isEmpty()) {
            unta = Integer.parseInt(txt_jumlah_unta.getText().trim());
        }

        zakatPeternakanController controller = new zakatPeternakanController();
        String hasil = controller.prosesZakat(kambing, sapi, unta);

        // Tampilkan semua hasil log di output
        output.setText(hasil);

    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "Masukkan jumlah hewan dengan benar (angka saja).");
    }

    }//GEN-LAST:event_bt_hitungActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
        txt_jumlah_kambing.setText(null);
        txt_jumlah_sapi.setText(null);
        txt_jumlah_unta.setText(null);
        output.setText(null);
    }//GEN-LAST:event_jButton3ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton bt_hitung;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel label_jumlah_kambing;
    private javax.swing.JLabel label_jumlah_sapi;
    private javax.swing.JLabel label_jumlah_unta;
    private javax.swing.JTextArea output;
    private javax.swing.JRadioButton rb_kambing;
    private javax.swing.JRadioButton rb_sapi;
    private javax.swing.JRadioButton rb_unta;
    private javax.swing.JTextField txt_jumlah_kambing;
    private javax.swing.JTextField txt_jumlah_sapi;
    private javax.swing.JTextField txt_jumlah_unta;
    // End of variables declaration//GEN-END:variables
}
