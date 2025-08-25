package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
import koneksi.koneksi;

public class dataZakatKurmaAnggurModel {

    private Connection conn;

    public Connection getConnection() {
        return this.conn;
    }

    public dataZakatKurmaAnggurModel() throws SQLException {
        this.conn = new koneksi().getKoneksi();
    }

    public DefaultTableModel getZakatKurmaAnggurTableModel() {
        DefaultTableModel model = new DefaultTableModel();

        try (Connection conn = new koneksi().getKoneksi()) {
            String sqlkurma = "SELECT *, 'Zakat Kurma' AS jenis FROM zakat_kurma";
            PreparedStatement stmtkurma = conn.prepareStatement(sqlkurma);
            ResultSet rskurma = stmtkurma.executeQuery();
            ResultSetMetaData metakurma = rskurma.getMetaData();
            int columnCount = metakurma.getColumnCount();

            for (int i = 1; i <= columnCount; i++) {
                model.addColumn(metakurma.getColumnName(i));
            }

            while (rskurma.next()) {
                Object[] rowData = new Object[columnCount];
                for (int i = 1; i <= columnCount; i++) {
                    rowData[i - 1] = rskurma.getObject(i);
                }
                model.addRow(rowData);
            }

            rskurma.close();
            stmtkurma.close();

            String sqlanggur = "SELECT *, 'Zakat Anggur' AS jenis FROM zakat_anggur";
            PreparedStatement stmtanggur = conn.prepareStatement(sqlanggur);
            ResultSet rsanggur = stmtanggur.executeQuery();

            while (rsanggur.next()) {
                Object[] rowData = new Object[columnCount];
                for (int i = 1; i <= columnCount; i++) {
                    rowData[i - 1] = rsanggur.getObject(i);
                }
                model.addRow(rowData);
            }

            rsanggur.close();
            stmtanggur.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return model;
    }

}
