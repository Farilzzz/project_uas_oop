package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
import koneksi.koneksi;

public class dataZakatPenghasilanModel {

    private Connection conn;

    public Connection getConnection() {
        return this.conn;
    }

    public dataZakatPenghasilanModel() throws SQLException  {
        this.conn = new koneksi().getKoneksi();
    }

    public DefaultTableModel getZakatPenghasilanTableModel() {
        DefaultTableModel model = new DefaultTableModel();

        try {
            String sql = "SELECT * FROM zakat_penghasilan";
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            ResultSetMetaData meta = rs.getMetaData();

            int columnCount = meta.getColumnCount();

            // Tambahkan nama kolom
            for (int i = 1; i <= columnCount; i++) {
                model.addColumn(meta.getColumnName(i));
            }

            // Tambahkan data baris
            while (rs.next()) {
                Object[] rowData = new Object[columnCount];
                for (int i = 1; i <= columnCount; i++) {
                    rowData[i - 1] = rs.getObject(i);
                }
                model.addRow(rowData);
            }

            rs.close();
            stmt.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return model;
    }
}
