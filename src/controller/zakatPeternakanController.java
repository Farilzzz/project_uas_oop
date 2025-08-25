package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

import koneksi.koneksi;
import model.BerdasarkanNisabPeternakan;
import model.Session;

public class zakatPeternakanController {

    private BerdasarkanNisabPeternakan model;
    private StringBuilder hasilOutput;
    koneksi konek = new koneksi();

    public zakatPeternakanController() {
        model = new BerdasarkanNisabPeternakan();
        hasilOutput = new StringBuilder();
    }

    public String prosesZakat(int kambing, int sapi, int unta) {
        hasilOutput.setLength(0); // reset StringBuilder
        hasilOutput.append("--- Hasil Perhitungan Zakat Peternakan ---\n");

        try (Connection conn = konek.getKoneksi()) {

            if (kambing > 0) {
                prosesZakatKambing(conn, kambing);
            }

            if (sapi > 0) {
                prosesZakatSapi(conn, sapi);
            }

            if (unta > 0) {
                prosesZakatUnta(conn, unta);
            }

        } catch (SQLException e) {
            hasilOutput.append("Gagal menyimpan ke database: ").append(e.getMessage());
        }

        return hasilOutput.toString();
    }

    private void prosesZakatKambing(Connection conn, int jumlah) throws SQLException {
        String zakat = model.hitungZakatKambing(jumlah);
        hasilOutput.append("KAMBING\nJumlah: ").append(jumlah)
                .append("\nZakat: ").append(zakat).append("\n\n");

        String sql = "INSERT INTO zakat_ternak_kambing (jumlah_kambing, wajib_zakat, jumlah_zakat, nisab_kambing, user_id, tanggal_hitung) VALUES (?, ?, ?, ?, ?, NOW())";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, jumlah);
            ps.setString(2, jumlah >= 40 ? "YA" : "TIDAK");
            ps.setString(3, zakat);
            ps.setInt(4, 40);
            ps.setInt(5, Session.getUserId());
            ps.executeUpdate();
        }
    }

    private void prosesZakatSapi(Connection conn, int jumlah) throws SQLException {
        String zakat = model.hitungZakatSapi(jumlah);
        hasilOutput.append("SAPI\nJumlah: ").append(jumlah)
                .append("\nZakat: ").append(zakat).append("\n\n");

        String sql = "INSERT INTO zakat_ternak_sapi (jumlah_sapi, wajib_zakat, jumlah_zakat, nisab_sapi, user_id, tanggal_hitung) VALUES (?, ?, ?, ?, ?, NOW())";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, jumlah);
            ps.setString(2, jumlah >= 30 ? "YA" : "TIDAK");
            ps.setString(3, zakat);
            ps.setInt(4, 30);
            ps.setInt(5, Session.getUserId());
            ps.executeUpdate();
        }
    }

    private void prosesZakatUnta(Connection conn, int jumlah) throws SQLException {
        String zakat = model.hitungZakatUnta(jumlah);
        hasilOutput.append("UNTA\nJumlah: ").append(jumlah)
                .append("\nZakat: ").append(zakat).append("\n\n");

        String sql = "INSERT INTO zakat_ternak_unta (jumlah_unta, wajib_zakat, jumlah_zakat, nisab_unta, user_id, tanggal_hitung) VALUES (?, ?, ?, ?, ?, NOW())";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, jumlah);
            ps.setString(2, jumlah >= 5 ? "YA" : "TIDAK");
            ps.setString(3, zakat);
            ps.setInt(4, 5);
            ps.setInt(5, Session.getUserId());
            ps.executeUpdate();
        }
    }

    public String getInfoNisab() {
        return model.infoNisabHewan();
    }
}
