package model;

import java.sql.*;
import javax.swing.table.DefaultTableModel;
import koneksi.koneksi;

public class userModel {

    private Connection conn;

    public Connection getConnection() {
        return this.conn;
    }

    public userModel() throws SQLException {
        this.conn = new koneksi().getKoneksi();
    }

    public ResultSet loginUser(String username, String password) throws SQLException {
        String sql = "SELECT * FROM user WHERE username = ? AND password = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, username);
        stmt.setString(2, password);
        return stmt.executeQuery();
    }

    public void updateLoginTimestamp(int userId) throws SQLException {
        String sql = "UPDATE user SET tanggal_login_terakhir = NOW() WHERE id = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, userId);
        stmt.executeUpdate();
    }

    public void registerUser(String username, String password) throws SQLException {
        String sql = "INSERT INTO user(username, password, tanggal_register) VALUES (?, ?, NOW())";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, username);
        stmt.setString(2, password);
        stmt.executeUpdate();
        stmt.close();
    }

    public void resetPassword(String username, String password) throws SQLException {
        String checkSql = "SELECT * FROM user WHERE username = ?";
        PreparedStatement checkStmt = conn.prepareStatement(checkSql);
        checkStmt.setString(1, username);
        ResultSet rs = checkStmt.executeQuery();

        if (rs.next()) {
            String updateSql = "UPDATE user SET password = ? WHERE username = ?";
            PreparedStatement updateStmt = conn.prepareStatement(updateSql);
            updateStmt.setString(1, password);
            updateStmt.setString(2, username);
            updateStmt.executeUpdate();
            updateStmt.close();
        } else {
            throw new SQLException("Username tidak ditemukan.");
        }

        rs.close();
        checkStmt.close();

    }

    public ResultSet getUserInfoById(int userId) throws SQLException {
        String sql = "SELECT username, password, tanggal_register, tanggal_login_terakhir FROM user WHERE id = ?";
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setInt(1, userId);
        return stmt.executeQuery();
    }

    public DefaultTableModel getUserTableModel() {
        DefaultTableModel model = new DefaultTableModel();

        try {
            String sql = "SELECT * FROM user";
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
