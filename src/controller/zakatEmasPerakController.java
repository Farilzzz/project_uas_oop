package controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import koneksi.koneksi;
import model.BerdasarkanNisabEmas;
import model.Session;

public class zakatEmasPerakController {

    private double jumlahEmas;
    private double jumlahPerak;
    private BerdasarkanNisabEmas model;
    koneksi konek = new koneksi();

    public zakatEmasPerakController() {
        model = new BerdasarkanNisabEmas();
    }

    public void setData(double jumlahEmas, double jumlahPerak) {
        this.jumlahEmas = jumlahEmas;
        this.jumlahPerak = jumlahPerak;
    }

    public boolean kenaNisabEmas() {
        return jumlahEmas >= 85;
    }

    public boolean kenaNisabPerak() {
        return jumlahPerak >= 595;
    }

    public double hitungZakatEmasRp() {
        if (!kenaNisabEmas()) {
            return 0;
        }
        return jumlahEmas * 0.025 * model.getHargaEmas();
    }

    public double hitungZakatPerakRp() {
        if (!kenaNisabPerak()) {
            return 0;
        }
        return jumlahPerak * 0.025 * model.getHargaPerak();
    }

    public String getInfo() {
        String info = "";

        if (kenaNisabEmas()) {
            info += String.format("Zakat Emas: %.2f gram (Rp %, .0f)\n",
                    jumlahEmas * 0.025, hitungZakatEmasRp());
        } else {
            info += "Zakat Emas: Tidak Wajib\n";
        }

        if (kenaNisabPerak()) {
            info += String.format("Zakat Perak: %.2f gram (Rp %, .0f)\n",
                    jumlahPerak * 0.025, hitungZakatPerakRp());
        } else {
            info += "Zakat Perak: Tidak Wajib\n";
        }

        return info;
    }

    public boolean simpanZakatEmas(double jumlahEmas) {
        this.jumlahEmas = jumlahEmas;

        try (Connection conn = konek.getKoneksi()) {
            double harga = model.getHargaEmas();
            double nisab = model.getNisabEmas();
            double zakat = jumlahEmas * 0.025;
            double uang = zakat * harga;

            String sql = "INSERT INTO zakat_emas (jumlah_emas, jumlah_zakat, konversi_uang, wajib_zakat, harga_emas_g, nisab_emas, user_id, status, tanggal_hitung) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, NOW())";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setDouble(1, jumlahEmas);
            ps.setDouble(2, zakat);
            ps.setDouble(3, uang);
            ps.setString(4, "YA");
            ps.setDouble(5, harga);
            ps.setDouble(6, nisab);
            ps.setInt(7, Session.getUserId());
            ps.setString(8, "Belum Lunas");

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error menyimpan zakat emas: " + e.getMessage());
            return false;
        }
    }

    public boolean simpanZakatPerak(double jumlahPerak) {
        this.jumlahPerak = jumlahPerak;

        try (Connection conn = konek.getKoneksi()) {
            double harga = model.getHargaPerak();
            double nisab = model.getNisabPerak();
            double zakat = jumlahPerak * 0.025;
            double uang = zakat * harga;

            String sql = "INSERT INTO zakat_perak (jumlah_perak, jumlah_zakat, konversi_uang, wajib_zakat, harga_perak_g, nisab_perak, user_id, status, tanggal_hitung) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, NOW())";

            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setDouble(1, jumlahPerak);
            ps.setDouble(2, zakat);
            ps.setDouble(3, uang);
            ps.setString(4, "YA");
            ps.setDouble(5, harga);
            ps.setDouble(6, nisab);
            ps.setInt(7, Session.getUserId());
            ps.setString(8, "Belum Lunas");

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error menyimpan zakat perak: " + e.getMessage());
            return false;
        }
    }
}
