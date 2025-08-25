/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package viewAdmin;

import java.sql.*;
import java.text.NumberFormat;
import java.util.Locale;
import javax.swing.*;
import koneksi.koneksi;

public class view_dashboard_admin extends javax.swing.JPanel {

    public view_dashboard_admin() {
        initComponents();
        tampilkanDataKeLabel();
    }

    private void tampilkanDataKeLabel() {
        controller.dashboardAdminController controller = new controller.dashboardAdminController();
        NumberFormat nf = NumberFormat.getInstance(new Locale("id", "ID"));

        jumlah_user.setText(nf.format(controller.getTotalUser()));
        jumlah_DataZakatFitrah.setText(nf.format(controller.getZakatFitrah()));
        jumlah_DataZakatEmasdanPerak.setText(nf.format(controller.getZakatEmasPerak()));
        jumlah_DataZakatPenghasilan.setText(nf.format(controller.getZakatPenghasilan()));
        jumlah_DataZakatPerdagangan.setText(nf.format(controller.getZakatPerdagangan()));
        jumlah_DataZakatPeternakan.setText(nf.format(controller.getZakatPeternakan()));
        jumlah_DataZakatGandum.setText(nf.format(controller.getZakatGandum()));
        jumlah_DataZakatKurmadanAnggur.setText(nf.format(controller.getZakatKurmaAnggur()));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panel_zakatKurmadanAnggur = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jumlah_DataZakatKurmadanAnggur = new javax.swing.JLabel();
        panel_zakatGandum = new javax.swing.JPanel();
        jLabel8 = new javax.swing.JLabel();
        jumlah_DataZakatGandum = new javax.swing.JLabel();
        panel_zakatPeternakan = new javax.swing.JPanel();
        jLabel7 = new javax.swing.JLabel();
        jumlah_DataZakatPeternakan = new javax.swing.JLabel();
        panel_zakatPerdagangan = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jumlah_DataZakatPerdagangan = new javax.swing.JLabel();
        panel_zakatPenghasilan = new javax.swing.JPanel();
        jLabel5 = new javax.swing.JLabel();
        jumlah_DataZakatPenghasilan = new javax.swing.JLabel();
        panel_zakatEmasdanPerak = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jumlah_DataZakatEmasdanPerak = new javax.swing.JLabel();
        panel_zakatFitrah = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jumlah_DataZakatFitrah = new javax.swing.JLabel();
        panel_user = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jumlah_user = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        panel_zakatKurmadanAnggur.setBackground(new java.awt.Color(250, 250, 250));
        panel_zakatKurmadanAnggur.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        panel_zakatKurmadanAnggur.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panel_zakatKurmadanAnggurMouseClicked(evt);
            }
        });

        jLabel9.setText("Zakat Kurma dan Anggur");

        jumlah_DataZakatKurmadanAnggur.setFont(new java.awt.Font("Tahoma", 0, 48)); // NOI18N

        javax.swing.GroupLayout panel_zakatKurmadanAnggurLayout = new javax.swing.GroupLayout(panel_zakatKurmadanAnggur);
        panel_zakatKurmadanAnggur.setLayout(panel_zakatKurmadanAnggurLayout);
        panel_zakatKurmadanAnggurLayout.setHorizontalGroup(
            panel_zakatKurmadanAnggurLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_zakatKurmadanAnggurLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel9)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel_zakatKurmadanAnggurLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jumlah_DataZakatKurmadanAnggur, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        panel_zakatKurmadanAnggurLayout.setVerticalGroup(
            panel_zakatKurmadanAnggurLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_zakatKurmadanAnggurLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel9)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 30, Short.MAX_VALUE)
                .addComponent(jumlah_DataZakatKurmadanAnggur, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        panel_zakatGandum.setBackground(new java.awt.Color(250, 250, 250));
        panel_zakatGandum.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        panel_zakatGandum.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panel_zakatGandumMouseClicked(evt);
            }
        });

        jLabel8.setText("Zakat Gandum");

        jumlah_DataZakatGandum.setFont(new java.awt.Font("Tahoma", 0, 48)); // NOI18N

        javax.swing.GroupLayout panel_zakatGandumLayout = new javax.swing.GroupLayout(panel_zakatGandum);
        panel_zakatGandum.setLayout(panel_zakatGandumLayout);
        panel_zakatGandumLayout.setHorizontalGroup(
            panel_zakatGandumLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_zakatGandumLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel8)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel_zakatGandumLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jumlah_DataZakatGandum, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        panel_zakatGandumLayout.setVerticalGroup(
            panel_zakatGandumLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_zakatGandumLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel8)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 29, Short.MAX_VALUE)
                .addComponent(jumlah_DataZakatGandum, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        panel_zakatPeternakan.setBackground(new java.awt.Color(250, 250, 250));
        panel_zakatPeternakan.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        panel_zakatPeternakan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panel_zakatPeternakanMouseClicked(evt);
            }
        });

        jLabel7.setText("Zakat Peternakan");

        jumlah_DataZakatPeternakan.setFont(new java.awt.Font("Tahoma", 0, 48)); // NOI18N

        javax.swing.GroupLayout panel_zakatPeternakanLayout = new javax.swing.GroupLayout(panel_zakatPeternakan);
        panel_zakatPeternakan.setLayout(panel_zakatPeternakanLayout);
        panel_zakatPeternakanLayout.setHorizontalGroup(
            panel_zakatPeternakanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_zakatPeternakanLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel7)
                .addContainerGap(117, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel_zakatPeternakanLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jumlah_DataZakatPeternakan, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        panel_zakatPeternakanLayout.setVerticalGroup(
            panel_zakatPeternakanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_zakatPeternakanLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel7)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 32, Short.MAX_VALUE)
                .addComponent(jumlah_DataZakatPeternakan, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        panel_zakatPerdagangan.setBackground(new java.awt.Color(250, 250, 250));
        panel_zakatPerdagangan.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        panel_zakatPerdagangan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panel_zakatPerdaganganMouseClicked(evt);
            }
        });

        jLabel6.setText("Zakat Perdagangan");

        jumlah_DataZakatPerdagangan.setFont(new java.awt.Font("Tahoma", 0, 48)); // NOI18N

        javax.swing.GroupLayout panel_zakatPerdaganganLayout = new javax.swing.GroupLayout(panel_zakatPerdagangan);
        panel_zakatPerdagangan.setLayout(panel_zakatPerdaganganLayout);
        panel_zakatPerdaganganLayout.setHorizontalGroup(
            panel_zakatPerdaganganLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_zakatPerdaganganLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel6)
                .addContainerGap(133, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel_zakatPerdaganganLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jumlah_DataZakatPerdagangan, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        panel_zakatPerdaganganLayout.setVerticalGroup(
            panel_zakatPerdaganganLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_zakatPerdaganganLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jumlah_DataZakatPerdagangan, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        panel_zakatPenghasilan.setBackground(new java.awt.Color(250, 250, 250));
        panel_zakatPenghasilan.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        panel_zakatPenghasilan.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panel_zakatPenghasilanMouseClicked(evt);
            }
        });

        jLabel5.setText("Zakat Penghasilan");

        jumlah_DataZakatPenghasilan.setFont(new java.awt.Font("Tahoma", 0, 48)); // NOI18N

        javax.swing.GroupLayout panel_zakatPenghasilanLayout = new javax.swing.GroupLayout(panel_zakatPenghasilan);
        panel_zakatPenghasilan.setLayout(panel_zakatPenghasilanLayout);
        panel_zakatPenghasilanLayout.setHorizontalGroup(
            panel_zakatPenghasilanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_zakatPenghasilanLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel5)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel_zakatPenghasilanLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jumlah_DataZakatPenghasilan, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        panel_zakatPenghasilanLayout.setVerticalGroup(
            panel_zakatPenghasilanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_zakatPenghasilanLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel5)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jumlah_DataZakatPenghasilan, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        panel_zakatEmasdanPerak.setBackground(new java.awt.Color(250, 250, 250));
        panel_zakatEmasdanPerak.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        panel_zakatEmasdanPerak.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panel_zakatEmasdanPerakMouseClicked(evt);
            }
        });

        jLabel4.setText("Zakat Emas dan Perak");

        jumlah_DataZakatEmasdanPerak.setFont(new java.awt.Font("Tahoma", 0, 48)); // NOI18N

        javax.swing.GroupLayout panel_zakatEmasdanPerakLayout = new javax.swing.GroupLayout(panel_zakatEmasdanPerak);
        panel_zakatEmasdanPerak.setLayout(panel_zakatEmasdanPerakLayout);
        panel_zakatEmasdanPerakLayout.setHorizontalGroup(
            panel_zakatEmasdanPerakLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_zakatEmasdanPerakLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel4)
                .addContainerGap(104, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel_zakatEmasdanPerakLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jumlah_DataZakatEmasdanPerak, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        panel_zakatEmasdanPerakLayout.setVerticalGroup(
            panel_zakatEmasdanPerakLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_zakatEmasdanPerakLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jumlah_DataZakatEmasdanPerak, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        panel_zakatFitrah.setBackground(new java.awt.Color(250, 250, 250));
        panel_zakatFitrah.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        panel_zakatFitrah.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panel_zakatFitrahMouseClicked(evt);
            }
        });

        jLabel3.setText("Zakat Fitrah");

        jumlah_DataZakatFitrah.setFont(new java.awt.Font("Tahoma", 0, 48)); // NOI18N

        javax.swing.GroupLayout panel_zakatFitrahLayout = new javax.swing.GroupLayout(panel_zakatFitrah);
        panel_zakatFitrah.setLayout(panel_zakatFitrahLayout);
        panel_zakatFitrahLayout.setHorizontalGroup(
            panel_zakatFitrahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_zakatFitrahLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel_zakatFitrahLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jumlah_DataZakatFitrah, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        panel_zakatFitrahLayout.setVerticalGroup(
            panel_zakatFitrahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_zakatFitrahLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 39, Short.MAX_VALUE)
                .addComponent(jumlah_DataZakatFitrah, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        panel_user.setBackground(new java.awt.Color(250, 250, 250));
        panel_user.setBorder(javax.swing.BorderFactory.createEtchedBorder());
        panel_user.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                panel_userMouseClicked(evt);
            }
        });

        jLabel2.setText("List User");

        jumlah_user.setFont(new java.awt.Font("Tahoma", 0, 48)); // NOI18N

        javax.swing.GroupLayout panel_userLayout = new javax.swing.GroupLayout(panel_user);
        panel_user.setLayout(panel_userLayout);
        panel_userLayout.setHorizontalGroup(
            panel_userLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_userLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panel_userLayout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jumlah_user, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        panel_userLayout.setVerticalGroup(
            panel_userLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panel_userLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jumlah_user, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 80)); // NOI18N
        jLabel1.setText("Dashboard Admin");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(107, 107, 107)
                .addComponent(jLabel1)
                .addContainerGap(196, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(panel_zakatPenghasilan, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panel_zakatPerdagangan, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panel_user, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panel_zakatKurmadanAnggur, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(panel_zakatPeternakan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(panel_zakatFitrah, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(panel_zakatGandum, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panel_zakatEmasdanPerak, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(301, 301, 301))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 73, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(panel_zakatFitrah, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panel_user, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panel_zakatEmasdanPerak, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panel_zakatGandum, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(panel_zakatPeternakan, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(panel_zakatPerdagangan, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(panel_zakatKurmadanAnggur, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panel_zakatPenghasilan, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void panel_userMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panel_userMouseClicked
        // TODO add your handling code here:
        try {
            JOptionPane.showMessageDialog(null, "Anda Masuk Data Zakat Fitrah");
            data_User user = new data_User(); // bisa throw SQLException
            user.show();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal membuka data zakat fitrah: " + e.getMessage());
        }
    }//GEN-LAST:event_panel_userMouseClicked

    private void panel_zakatFitrahMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panel_zakatFitrahMouseClicked
        // TODO add your handling code here:
         try {
        JOptionPane.showMessageDialog(null, "Anda Masuk Data Zakat Fitrah");
        data_zakatFitrah fitrah = new data_zakatFitrah();
        fitrah.show();
         } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal membuka data zakat fitrah: " + e.getMessage());
        }
    }//GEN-LAST:event_panel_zakatFitrahMouseClicked

    private void panel_zakatEmasdanPerakMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panel_zakatEmasdanPerakMouseClicked
        // TODO add your handling code here:
        try {
        JOptionPane.showMessageDialog(null, "Anda Masuk Data Zakat Emas dan Perak");
        data_zakatEmasPerak EmasPerak = new data_zakatEmasPerak();
        EmasPerak.show();
         } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal membuka data zakat emas dan perak: " + e.getMessage());
        }
    }//GEN-LAST:event_panel_zakatEmasdanPerakMouseClicked

    private void panel_zakatPenghasilanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panel_zakatPenghasilanMouseClicked
        // TODO add your handling code here:
        try{
        JOptionPane.showMessageDialog(null, "Anda Masuk Data Zakat Penghasilan");
        data_zakatPenghasilan penghasilan = new data_zakatPenghasilan();
        penghasilan.show();
         } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal membuka data zakat penghasilan: " + e.getMessage());
        }
    }//GEN-LAST:event_panel_zakatPenghasilanMouseClicked

    private void panel_zakatPerdaganganMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panel_zakatPerdaganganMouseClicked
        // TODO add your handling code here:
        try{
        JOptionPane.showMessageDialog(null, "Anda Masuk Data Zakat Perdagangan");
        data_zakatPerdagangan perdagangan = new data_zakatPerdagangan();
        perdagangan.show();
         } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal membuka data zakat perdagangan: " + e.getMessage());
        }
    }//GEN-LAST:event_panel_zakatPerdaganganMouseClicked

    private void panel_zakatPeternakanMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panel_zakatPeternakanMouseClicked
        // TODO add your handling code here:
        try{
        JOptionPane.showMessageDialog(null, "Anda Masuk Data Zakat Peternakan");
        data_zakatPeternakan peternakan = new data_zakatPeternakan();
        peternakan.show();
         } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal membuka data zakat peternakan: " + e.getMessage());
        }
    }//GEN-LAST:event_panel_zakatPeternakanMouseClicked

    private void panel_zakatGandumMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panel_zakatGandumMouseClicked
        // TODO add your handling code here:
        try{
        JOptionPane.showMessageDialog(null, "Anda Masuk Data Zakat Gandum");
        data_zakatGandum gandum = new data_zakatGandum();
        gandum.show();
         } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal membuka data zakat gandum: " + e.getMessage());
        }
    }//GEN-LAST:event_panel_zakatGandumMouseClicked

    private void panel_zakatKurmadanAnggurMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_panel_zakatKurmadanAnggurMouseClicked
        // TODO add your handling code here:
        try{
        JOptionPane.showMessageDialog(null, "Anda Masuk Data Zakat Kurma dan Anggur");
        data_zakatKurmaAnggur KurmaAnggur = new data_zakatKurmaAnggur();
        KurmaAnggur.show();
         } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Gagal membuka data zakat kurma dan anggur: " + e.getMessage());
        }
    }//GEN-LAST:event_panel_zakatKurmadanAnggurMouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLabel jumlah_DataZakatEmasdanPerak;
    private javax.swing.JLabel jumlah_DataZakatFitrah;
    private javax.swing.JLabel jumlah_DataZakatGandum;
    private javax.swing.JLabel jumlah_DataZakatKurmadanAnggur;
    private javax.swing.JLabel jumlah_DataZakatPenghasilan;
    private javax.swing.JLabel jumlah_DataZakatPerdagangan;
    private javax.swing.JLabel jumlah_DataZakatPeternakan;
    private javax.swing.JLabel jumlah_user;
    private javax.swing.JPanel panel_user;
    private javax.swing.JPanel panel_zakatEmasdanPerak;
    private javax.swing.JPanel panel_zakatFitrah;
    private javax.swing.JPanel panel_zakatGandum;
    private javax.swing.JPanel panel_zakatKurmadanAnggur;
    private javax.swing.JPanel panel_zakatPenghasilan;
    private javax.swing.JPanel panel_zakatPerdagangan;
    private javax.swing.JPanel panel_zakatPeternakan;
    // End of variables declaration//GEN-END:variables
}
