package model;

public class BerdasarkanNisabPeternakan extends ZakatMal {

    private int nisabKambing = 40;
    private int nisabSapi = 30;
    private int nisabUnta = 5;

    public BerdasarkanNisabPeternakan() {
        super("Nisab Peternakan");
    }

    // Kambing
    public String hitungZakatKambing(int jumlah) {
        if (jumlah < nisabKambing) {
            return "Tidak wajib zakat";
        } else if (jumlah <= 120) {
            return "1 ekor kambing";
        } else if (jumlah <= 200) {
            return "2 ekor kambing";
        } else if (jumlah <= 300) {
            return "3 ekor kambing";
        } else {
            int zakat = jumlah / 100;
            return zakat + " ekor kambing (per 100)";
        }
    }

    // Sapi
    public String hitungZakatSapi(int jumlah) {
        if (jumlah < nisabSapi) {
            return "Tidak wajib zakat";
        } else if (jumlah <= 39) {
            return "1 ekor sapi umur 1 tahun (tabi’)";
        } else if (jumlah <= 59) {
            return "1 ekor sapi umur 2 tahun (musinnah)";
        } else {
            int total = jumlah / 30;
            return total + " ekor sapi (per 30)";
        }
    }

    // Unta
    public String hitungZakatUnta(int jumlah) {
        if (jumlah < nisabUnta) {
            return "Tidak wajib zakat";
        } else if (jumlah <= 9) {
            return "1 ekor kambing";
        } else if (jumlah <= 14) {
            return "2 ekor kambing";
        } else if (jumlah <= 19) {
            return "3 ekor kambing";
        } else if (jumlah <= 24) {
            return "4 ekor kambing";
        } else if (jumlah <= 35) {
            return "1 ekor unta umur 1 tahun (bintu makhad)";
        } else if (jumlah <= 45) {
            return "1 ekor unta umur 2 tahun (bintu labun)";
        } else if (jumlah <= 60) {
            return "1 ekor unta umur 3 tahun (hiqqah)";
        } else if (jumlah <= 75) {
            return "1 ekor unta umur 4 tahun (jadz’ah)";
        } else if (jumlah <= 90) {
            return "2 ekor bintu labun";
        } else if (jumlah <= 120) {
            return "2 ekor hiqqah";
        } else {
            return (jumlah / 50) + " hiqqah atau " + (jumlah / 40) + " bintu labun";
        }
    }

    public String infoNisabHewan() {
        return "Nisab: Kambing ≥ 40, Sapi ≥ 30, Unta ≥ 5";
    }

    // Override dummy (karena ini class hanya logic nisab, bukan hitung nilai rupiah)
    @Override
    public double hitungZakat() {
        return 0;
    }

    @Override
    public boolean kenaNisab() {
        return false;
    }
}
