package model;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import koneksi.koneksi;

public class dashboardAdminModel {
    koneksi konek = new koneksi();

    public int hitungJumlahData(String namaTabel) {
        int jumlah = 0;
        try (Connection conn = konek.getKoneksi()) {
            String sql = "SELECT COUNT(*) FROM " + namaTabel;
            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                jumlah = rs.getInt(1);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return jumlah;
    }

    public int hitungZakatEmasPerak() {
        return hitungJumlahData("zakat_emas") + hitungJumlahData("zakat_perak");
    }

    public int hitungZakatPeternakan() {
        return hitungJumlahData("zakat_ternak_kambing") + hitungJumlahData("zakat_ternak_sapi") + hitungJumlahData("zakat_ternak_unta");
    }

    public int hitungZakatKurmaAnggur() {
        return hitungJumlahData("zakat_kurma") + hitungJumlahData("zakat_anggur");
    }
}
