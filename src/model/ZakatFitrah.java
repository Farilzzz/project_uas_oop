package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
import koneksi.koneksi;

public class ZakatFitrah extends Zakat {

    private int jumlahJiwa;
    private double hargaBerasPerKg;
    private Connection conn;

    public Connection getConnection() {
        return this.conn;
    }
    
    public ZakatFitrah() throws SQLException {
    super("Zakat Fitrah");
    this.conn = new koneksi().getKoneksi();
}

    public ZakatFitrah(int jumlahJiwa, double hargaBerasPerKg) throws SQLException {
        super("Zakat Fitrah");
        this.jumlahJiwa = jumlahJiwa;
        this.hargaBerasPerKg = hargaBerasPerKg;
    }

    @Override
    public double hitungZakat() {
        return jumlahJiwa * hargaBerasPerKg;
    }

    public boolean kenaNisab() {
        return jumlahJiwa > 0;
    }

    public double getTotalBerasKg() {
        return jumlahJiwa * 2.5;
    }

    public int getJumlahJiwa() {
        return jumlahJiwa;
    }

    public double getHargaBerasPerKg() {
        return hargaBerasPerKg;
    }

    public DefaultTableModel getZakatFitrahTableModel() {
        DefaultTableModel model = new DefaultTableModel();

        try {
            String sql = "SELECT * FROM zakat_fitrah";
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
