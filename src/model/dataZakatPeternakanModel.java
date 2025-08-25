package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
import koneksi.koneksi;

public class dataZakatPeternakanModel {

    private Connection conn;

    public Connection getConnection() {
        return this.conn;
    }

    public dataZakatPeternakanModel() throws SQLException {
        this.conn = new koneksi().getKoneksi();
    }

    public DefaultTableModel getZakatPeternakanTabelModel() {
        DefaultTableModel model = new DefaultTableModel();

        try (Connection conn = new koneksi().getKoneksi()) {
            String sqlKambing = "SELECT *, 'Zakat Kambing' AS jenis FROM zakat_ternak_kambing";
            PreparedStatement stmtKambing = conn.prepareStatement(sqlKambing);
            ResultSet rsKambing = stmtKambing.executeQuery();
            ResultSetMetaData metaKambing = rsKambing.getMetaData();
            int columnCount = metaKambing.getColumnCount();

            for (int i = 1; i <= columnCount; i++) {
                model.addColumn(metaKambing.getColumnName(i));
            }

            while (rsKambing.next()) {
                Object[] rowData = new Object[columnCount];
                for (int i = 1; i <= columnCount; i++) {
                    rowData[i - 1] = rsKambing.getObject(i);
                }
                model.addRow(rowData);
            }

            rsKambing.close();
            stmtKambing.close();

            String sqlSapi = "SELECT *, 'Zakat Sapi' AS jenis FROM zakat_ternak_sapi";
            PreparedStatement stmtSapi = conn.prepareStatement(sqlSapi);
            ResultSet rsSapi = stmtSapi.executeQuery();

            while (rsSapi.next()) {
                Object[] rowData = new Object[columnCount];
                for (int i = 1; i <= columnCount; i++) {
                    rowData[i - 1] = rsSapi.getObject(i);
                }
                model.addRow(rowData);
            }

            rsSapi.close();
            stmtSapi.close();

            String sqlUnta = "SELECT *, 'Zakat Unta' AS jenis FROM zakat_ternak_unta";
            PreparedStatement stmtUnta = conn.prepareStatement(sqlUnta);
            ResultSet rsUnta = stmtUnta.executeQuery();

            while (rsUnta.next()) {
                Object[] rowData = new Object[columnCount];
                for (int i = 1; i <= columnCount; i++) {
                    rowData[i - 1] = rsUnta.getObject(i);
                }
                model.addRow(rowData);
            }

            rsUnta.close();
            stmtUnta.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return model;
    }

}
