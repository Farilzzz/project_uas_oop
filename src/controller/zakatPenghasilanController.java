package controller;

import java.sql.*;
import koneksi.koneksi;
import model.BerdasarkanNisabEmas;
import model.Session;

public class zakatPenghasilanController {

    private double gajiBulanan = 0;
    private double gajiTahunan = 0;
    private double penghasilanLain = 0;
    private double kebutuhanLain = 0;
    private BerdasarkanNisabEmas nisab;
    koneksi konek = new koneksi();

    public zakatPenghasilanController() {
        this.nisab = new BerdasarkanNisabEmas();
    }

    public void setInputBulanan(double gaji, double penghasilanLain, double kebutuhanLain) {
        this.gajiBulanan = gaji;
        this.penghasilanLain = penghasilanLain;
        this.kebutuhanLain = kebutuhanLain;
        this.gajiTahunan = 0; // reset
    }

    public void setInputTahunan(double gaji, double penghasilanLain, double kebutuhanLain) {
        this.gajiTahunan = gaji;
        this.penghasilanLain = penghasilanLain;
        this.kebutuhanLain = kebutuhanLain;
        this.gajiBulanan = 0; // reset
    }

    public double getTotalPenghasilanTahunan() {
        double total = (gajiTahunan > 0 ? gajiTahunan : (gajiBulanan * 12)) + penghasilanLain;
        return total - kebutuhanLain;
    }

    public boolean kenaNisab() {
        return getTotalPenghasilanTahunan() >= nisab.getNisabEmas();
    }

    public double hitungZakatTahunan() {
        return kenaNisab() ? getTotalPenghasilanTahunan() * 0.025 : 0;
    }

    public double hitungZakatBulanan() {
        return hitungZakatTahunan() / 12;
    }

    public double getNisab() {
        return nisab.getNisabEmas();
    }

    public boolean simpanZakat() {
        try {
            if (!kenaNisab()) {
                return false;
            }

            String sql = "INSERT INTO zakat_penghasilan "
                    + "(gaji_bulanan, penghasilan_lain, kebutuhan_lain, total_penghasilan_bulanan, penghasilan_tahunan, nisab, harga_emas_gr, wajib_zakat, jumlah_zakat, status, tanggal_hitung, user_id) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, NOW(), ?)";

            try (Connection conn = konek.getKoneksi();
                    PreparedStatement stmt = conn.prepareStatement(sql)) {

                stmt.setDouble(1, gajiBulanan);
                stmt.setDouble(2, penghasilanLain);
                stmt.setDouble(3, kebutuhanLain);
                stmt.setDouble(4, gajiBulanan + penghasilanLain); // bisa 0 kalau input tahunan
                stmt.setDouble(5, getTotalPenghasilanTahunan());
                stmt.setDouble(6, getNisab());
                stmt.setDouble(7, nisab.getHargaEmas());
                stmt.setBoolean(8, true); // sudah dicek di atas
                stmt.setDouble(9, hitungZakatTahunan());
                stmt.setString(10, "Belum Lunas");
                stmt.setInt(11, Session.getUserId());

                return stmt.executeUpdate() > 0;
            }

        } catch (Exception e) {
            System.out.println("Error Zakat Penghasilan: " + e.getMessage());
            return false;
        }
    }

}
