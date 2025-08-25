package controller;

import java.sql.*;
import koneksi.koneksi;
import model.BerdasarkanNisabEmas;
import model.Session;

public class zakatPerdaganganController {

    private double modal;
    private double keuntungan;
    private double piutang;
    private double hutang;
    private double kerugian;

    private BerdasarkanNisabEmas nisab;
    koneksi konek = new koneksi();

    public zakatPerdaganganController() {
        this.nisab = new BerdasarkanNisabEmas();
    }

    public void setInput(double modal, double keuntungan, double piutang, double hutang, double kerugian) {
        this.modal = modal;
        this.keuntungan = keuntungan;
        this.piutang = piutang;
        this.hutang = hutang;
        this.kerugian = kerugian;
    }

    public double getTotalHarta() {
        return (modal + keuntungan + piutang) - (hutang + kerugian);
    }

    public boolean kenaNisab() {
        return getTotalHarta() >= nisab.getNisabEmas();
    }

    public double hitungZakat() {
        return kenaNisab() ? getTotalHarta() * 0.025 : 0;
    }

    public double getNisab() {
        return nisab.getNisabEmas();
    }

    public boolean simpanZakat() {
        try {
            String query = "INSERT INTO zakat_perdagangan "
                    + "(modal, keuntungan, piutang, hutang, kerugian, wajib_zakat, jumlah_zakat, nisab_emas, harga_emas_g, user_id, status, tanggal_hitung) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, NOW())";

            try (Connection conn = konek.getKoneksi();
                    PreparedStatement ps = conn.prepareStatement(query)) {

                ps.setDouble(1, modal);
                ps.setDouble(2, keuntungan);
                ps.setDouble(3, piutang);
                ps.setDouble(4, hutang);
                ps.setDouble(5, kerugian);
                ps.setString(6, kenaNisab() ? "YA" : "TIDAK");
                ps.setDouble(7, hitungZakat());
                ps.setDouble(8, nisab.getNisabEmas());
                ps.setDouble(9, nisab.getHargaEmas());
                ps.setInt(10, Session.getUserId());
                ps.setString(11, "Belum Lunas");

                return ps.executeUpdate() > 0;
            }

        } catch (Exception e) {
            System.out.println("Error simpan zakat perdagangan: " + e.getMessage());
            return false;
        }
    }
}
