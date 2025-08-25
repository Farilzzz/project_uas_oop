package controller;

import java.sql.*;
import koneksi.koneksi;
import model.BerdasarkanNisabPertanian;
import model.Session;

public class zakatPertanianController {

    private BerdasarkanNisabPertanian model;
    koneksi konek = new koneksi();

    public zakatPertanianController() {
        model = new BerdasarkanNisabPertanian();

    }

    public void setData(double hasilPanenKg, double hargaPerKg, double biayaProduksi, String jenisIrigasi) {
        model.setHasilPanenKg(hasilPanenKg);
        model.setHargaPerKg(hargaPerKg);
        model.setBiayaProduksi(biayaProduksi);
        model.setJenisIrigasi(jenisIrigasi);
    }

    public void setJenisTanaman(String jenisTanaman) {
        model.setJenisTanaman(jenisTanaman);
    }

    public boolean kenaNisab() {
        return model.kenaNisab();
    }

    public double getZakatKg() {
        return model.getZakatKg();
    }

    public double getZakatUang() {
        return model.getZakatUang();
    }

    public double getPendapatanKotor() {
        return model.getPendapatanKotor();
    }

    public double getPendapatanBersih() {
        return model.getPendapatanBersih();
    }

    public String getInfoZakat() {
        return model.infoZakat();
    }

    public double getNisabKg() {
        return model.getNisabKg();
    }

    public boolean simpanKeDatabase() {
        if (!kenaNisab()) {

            return false;
        }

        String sql = "INSERT INTO zakat_gandum (jenis_perairan, jumlah_panen_kg, harga_jual_kg, pendapatan_hasil_panen, pendapatan_bersih, nisab_gandum, wajib_zakat, jumlah_zakat, konversi_uang, user_id, status, tanggal_hitung) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, NOW())";

        try (Connection conn = konek.getKoneksi();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, model.getJenisIrigasi());
            ps.setDouble(2, model.getHasilPanenKg());
            ps.setDouble(3, model.getHargaPerKg());
            ps.setDouble(4, model.getPendapatanKotor());
            ps.setDouble(5, model.getPendapatanBersih());
            ps.setDouble(6, model.getNisabKg());
            ps.setString(7, "YA");
            ps.setDouble(8, model.getZakatKg());
            ps.setDouble(9, model.getZakatUang());
            ps.setInt(10, Session.getUserId());
            ps.setString(11, "Belum Lunas");

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("DB Error: " + e.getMessage());
            return false;
        }
    }

    public boolean simpanZakatBuah(String jenis, double hasilPanen, double hargaJual, double biayaProduksi, String jenisIrigasi) {
        try {
            BerdasarkanNisabPertanian zakat = new BerdasarkanNisabPertanian();
            zakat.setHasilPanenKg(hasilPanen);
            zakat.setHargaPerKg(hargaJual);
            zakat.setBiayaProduksi(biayaProduksi);
            zakat.setJenisIrigasi(jenisIrigasi);
            zakat.setJenisTanaman(jenis);

            if (!zakat.kenaNisab()) {
                return false;
            }

            String tableName = jenis.equalsIgnoreCase("kurma") ? "zakat_kurma" : "zakat_anggur";

            String sql = "INSERT INTO " + tableName + " (jenis_perairan, jumlah_panen_kg, harga_jual_kg, pendapatan_hasil_panen, pendapatan_bersih, nisab_" + jenis + ", wajib_zakat, jumlah_zakat, konversi_uang, user_id, status, tanggal_hitung) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, NOW())";

            try (Connection conn = konek.getKoneksi();
                    PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, jenisIrigasi);
                ps.setDouble(2, hasilPanen);
                ps.setDouble(3, hargaJual);
                ps.setDouble(4, hasilPanen * hargaJual);
                ps.setDouble(5, zakat.getPendapatanBersih());
                ps.setDouble(6, zakat.getNisabKg());
                ps.setString(7, "YA");
                ps.setDouble(8, zakat.getZakatKg());
                ps.setDouble(9, zakat.getZakatUang());
                ps.setInt(10, Session.getUserId());
                ps.setString(11, "Belum Lunas");

                return ps.executeUpdate() > 0;
            }

        } catch (Exception e) {
            System.out.println("Error simpan zakat " + jenis + ": " + e.getMessage());
            return false;
        }
    }
}
