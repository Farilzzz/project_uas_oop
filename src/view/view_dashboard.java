package view;

import controller.dashboardController;

public class view_dashboard extends javax.swing.JPanel {

    public view_dashboard() {
        initComponents();
        tampilkanNama();
    }

    private void tampilkanNama() {
        dashboardController dashboard = new dashboardController();
        String nama = dashboard.getNamaPengguna();
        if (!nama.isEmpty()) {
            label_hallo.setText("Selamat Datang " + nama);
        } else {
            label_hallo.setText("Gagal memuat nama pengguna.");
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        label_hallo = new javax.swing.JLabel();

        label_hallo.setFont(new java.awt.Font("Tahoma", 0, 100)); // NOI18N
        label_hallo.setText("Haloo...");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addComponent(label_hallo)
                .addContainerGap(962, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(162, 162, 162)
                .addComponent(label_hallo)
                .addContainerGap(329, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel label_hallo;
    // End of variables declaration//GEN-END:variables
}
