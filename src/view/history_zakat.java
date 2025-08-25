package view;

import controller.historyZakatController;
import model.Session;
import java.awt.*;
import java.sql.*;
import javax.swing.*;
import javax.swing.table.*;
import koneksi.koneksi;

public class history_zakat extends javax.swing.JPanel {

    public history_zakat() {
        initComponents();
        loadHistory();
    }

    class ButtonRenderer extends JButton implements TableCellRenderer {

        public ButtonRenderer() {
            setOpaque(true);
        }

        @Override
        public Component getTableCellRendererComponent(JTable table, Object value,
                boolean isSelected, boolean hasFocus, int row, int column) {
            if (value != null && value.toString().equals("Tunaikan")) {
                setText("Tunaikan");
                setEnabled(true);
            } else {
                setText("");
                setEnabled(false);
            }
            return this;
        }
    }

    public class ButtonEditor extends DefaultCellEditor {

        private JButton button;
        private String label;
        private boolean isPushed;

        public ButtonEditor(JCheckBox checkBox) {
            super(checkBox);
            button = new JButton();
            button.setOpaque(true);
            button.addActionListener(e -> fireEditingStopped());
        }

        @Override
        public Component getTableCellEditorComponent(JTable table, Object value,
                boolean isSelected, int row, int column) {
            label = (value != null) ? value.toString() : "";
            button.setText(label);
            isPushed = true;
            return button;
        }

        @Override
        public Object getCellEditorValue() {
            if (isPushed && label.equals("Tunaikan")) {
                int selectedRow = tabel_history.getSelectedRow();
                String jenisZakat = tabel_history.getValueAt(selectedRow, 0).toString();

                //tampilkan view bayar_zakat berdasarkan jenis
                switch (jenisZakat) {
                    case "Zakat Emas":
                        new bayar_zakat("emas").setVisible(true);
                        break;
                    case "Zakat Perak":
                        new bayar_zakat("perak").setVisible(true);
                        break;
                    case "Zakat Penghasilan":
                        new bayar_zakat("penghasilan").setVisible(true);
                        break;
                    case "Zakat Fitrah":
                        new bayar_zakat("fitrah").setVisible(true);
                        break;
                    case "Zakat Gandum":
                        new bayar_zakat("gandum").setVisible(true);
                        break;
                    case "Zakat Kurma":
                        new bayar_zakat("kurma").setVisible(true);
                        break;
                    case "Zakat Anggur":
                        new bayar_zakat("anggur").setVisible(true);
                        break;
                    case "Zakat Perdagangan":
                        new bayar_zakat("perdagangan").setVisible(true);
                        break;
                    default:
                        JOptionPane.showMessageDialog(button, "Jenis zakat tidak dikenal.");
                        break;
                }
            }

            isPushed = false;
            return label;
        }

        @Override
        public boolean stopCellEditing() {
            isPushed = false;
            return super.stopCellEditing();
        }

        @Override
        protected void fireEditingStopped() {
            super.fireEditingStopped();
        }
    }

    private void loadHistory() {
        historyZakatController controller = new historyZakatController();
        tabel_history.setModel(controller.gethistoryZakat());

        // Tetapkan tombol "Tunaikan" seperti biasa
        TableColumn aksiKolom = tabel_history.getColumnModel().getColumn(6);
        aksiKolom.setCellRenderer(new ButtonRenderer());
        aksiKolom.setCellEditor(new ButtonEditor(new JCheckBox()));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        tabel_history = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();

        tabel_history.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tabel_history);

        jLabel1.setText("HISTORY ZAKAT");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 669, Short.MAX_VALUE)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(jLabel1)
                        .addGap(321, 321, 321))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(142, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tabel_history;
    // End of variables declaration//GEN-END:variables
}
