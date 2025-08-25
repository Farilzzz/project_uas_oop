package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import koneksi.koneksi;
import model.Session;
import model.ZakatFitrah;

public class zakatFitrahController {

    private ZakatFitrah zakatFitrah;
    koneksi konek = new koneksi();

    public void setData(int jumlahJiwa, double hargaBeras) throws SQLException {
        zakatFitrah = new ZakatFitrah(jumlahJiwa, hargaBeras);
    }

    public double getTotalZakatKg() {
        return zakatFitrah.getTotalBerasKg();
    }

    public double getTotalZakatRp() {
        return zakatFitrah.hitungZakat();
    }

    public boolean isValid() {
        return zakatFitrah.kenaNisab();
    }

    public ZakatFitrah getZakatFitrah() {
        return zakatFitrah;
    }

    public boolean simpanZakatFitrah(ZakatFitrah zakat) {
        String sql = "INSERT INTO zakat_fitrah (jumlah_jiwa, harga_beras, nisab_kg, jumlah_zakat, jumlah_uang, user_id, tanggal_hitung, status) VALUES (?, ?, ?, ?, ?, ?, NOW(), ?)";

        try (Connection conn = konek.getKoneksi();
                PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, zakat.getJumlahJiwa());
            stmt.setDouble(2, zakat.getHargaBerasPerKg());
            stmt.setBoolean(3, zakat.kenaNisab());
            stmt.setDouble(4, zakat.getTotalBerasKg());
            stmt.setDouble(5, zakat.hitungZakat());
            stmt.setInt(6, Session.getUserId());
            stmt.setString(7, "Belum Lunas");

            return stmt.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Error DB: " + e.getMessage());
            return false;
        }
    }
}
