package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
import koneksi.koneksi;

public class dataZakatEmasPerakModel {

    private Connection conn;

    public Connection getConnection() {
        return this.conn;
    }

    public dataZakatEmasPerakModel() throws SQLException {
        this.conn = new koneksi().getKoneksi();
    }

    public DefaultTableModel getZakatEmasPerakTableModel() {
        DefaultTableModel model = new DefaultTableModel();

        try (Connection conn = new koneksi().getKoneksi()) {
            String sqlEmas = "SELECT *, 'Zakat Emas' AS jenis FROM zakat_emas";
            PreparedStatement stmtEmas = conn.prepareStatement(sqlEmas);
            ResultSet rsEmas = stmtEmas.executeQuery();
            ResultSetMetaData metaEmas = rsEmas.getMetaData();
            int columnCount = metaEmas.getColumnCount();

            for (int i = 1; i <= columnCount; i++) {
                model.addColumn(metaEmas.getColumnName(i));
            }

            while (rsEmas.next()) {
                Object[] rowData = new Object[columnCount];
                for (int i = 1; i <= columnCount; i++) {
                    rowData[i - 1] = rsEmas.getObject(i);
                }
                model.addRow(rowData);
            }

            rsEmas.close();
            stmtEmas.close();

            String sqlPerak = "SELECT *, 'Zakat Perak' AS jenis FROM zakat_perak";
            PreparedStatement stmtPerak = conn.prepareStatement(sqlPerak);
            ResultSet rsPerak = stmtPerak.executeQuery();

            while (rsPerak.next()) {
                Object[] rowData = new Object[columnCount];
                for (int i = 1; i <= columnCount; i++) {
                    rowData[i - 1] = rsPerak.getObject(i);
                }
                model.addRow(rowData);
            }

            rsPerak.close();
            stmtPerak.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return model;
    }

}
