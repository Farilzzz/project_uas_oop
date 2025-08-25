package koneksi;


import java.sql.*;

public class koneksi {

    private Connection connect;
    private final String driverName = "com.mysql.jdbc.Driver";
    private final String jdbc = "jdbc:mysql://";
    private final String host = "localhost:";
    private final String port = "3306/";
    private final String database = "project_uas";
    private final String url = jdbc + host + port  + database;
    private final String username = "root";
    private final String password = "";

    public Connection getKoneksi() throws SQLException {
        connect = null;
        try {
            Class.forName(driverName);
            System.out.println("Class Driver Ditemukan");
            connect = DriverManager.getConnection(url, username, password);
            System.out.println("Koneksi Database Sukses");
        } catch (SQLException se) {
            System.out.println("Koneksi Database Gagal: " + se);
            System.exit(0);
        } catch (ClassNotFoundException cnfe) {
            System.out.println("Class Driver Tidak Ditemukan, Terjadi Kesalahan Pada " + cnfe);
            System.exit(0);
        }
        return connect;
    }

    public static void main(String[] args) throws SQLException {
        koneksi k = new koneksi();
        k.getKoneksi();
    }
}
