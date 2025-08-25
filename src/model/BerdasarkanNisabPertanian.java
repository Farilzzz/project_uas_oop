package model;

public class BerdasarkanNisabPertanian extends ZakatMal {

    private double hasilPanenKg;
    private double hargaPerKg;
    private double biayaProduksi;
    private String jenisIrigasi;
    private String jenisTanaman = "Umum";

    private final double nisabKg = 653;

    public BerdasarkanNisabPertanian() {
        super("Nisab Pertanian");
    }

    // Setter
    public void setJenisTanaman(String jenis) {
        this.jenisTanaman = jenis;
    }

    public void setHasilPanenKg(double hasilPanenKg) {
        this.hasilPanenKg = hasilPanenKg;
    }

    public void setHargaPerKg(double hargaPerKg) {
        this.hargaPerKg = hargaPerKg;
    }

    public void setBiayaProduksi(double biayaProduksi) {
        this.biayaProduksi = biayaProduksi;
    }

    public void setJenisIrigasi(String jenisIrigasi) {
        this.jenisIrigasi = jenisIrigasi;
    }

    // Getter
    public double getHasilPanenKg() {
        return hasilPanenKg;
    }

    public double getHargaPerKg() {
        return hargaPerKg;
    }

    public double getBiayaProduksi() {
        return biayaProduksi;
    }

    public double getPendapatanKotor() {
        return hasilPanenKg * hargaPerKg;
    }

    public double getPendapatanBersih() {
        return getPendapatanKotor() - biayaProduksi;
    }

    public double getZakatKg() {
        double persen = jenisIrigasi.equalsIgnoreCase("Air Hujan") ? 0.10 : 0.05;
        return hasilPanenKg * persen;
    }

    public double getZakatUang() {
        return getZakatKg() * hargaPerKg;
    }

    public double getNisabKg() {
        return nisabKg;
    }

    public String getJenisIrigasi() {
        return jenisIrigasi;
    }

    @Override
    public boolean kenaNisab() {
        // Wajib zakat jika hasil panen >= 653kg dan pendapatan bersih > 0
        return hasilPanenKg >= nisabKg && getPendapatanBersih() > 0;
    }

    @Override
    public double hitungZakat() {
        return kenaNisab() ? getZakatUang() : 0;
    }

    public String infoZakat() {
        if (!kenaNisab()) {
            if (hasilPanenKg < nisabKg) {
                return "Tidak wajib zakat karena belum mencapai nisab (653 kg).";
            } else if (getPendapatanBersih() <= 0) {
                return "Tidak wajib zakat karena pendapatan bersih setelah biaya produksi tidak mencukupi.";
            } else {
                return "Tidak wajib zakat.";
            }
        }

        return String.format(
                "Zakat Pertanian (%s):\n"
                + "- Hasil Panen: %.2f kg\n"
                + "- Harga per Kg: Rp %, .0f\n"
                + "- Biaya Produksi: Rp %, .0f\n"
                + "- Jenis Irigasi: %s\n"
                + "- Pendapatan Kotor: Rp %, .0f\n"
                + "- Pendapatan Bersih: Rp %, .0f\n"
                + "- Zakat (Kg): %.2f kg\n"
                + "- Zakat (Rp): Rp %, .0f",
                jenisTanaman,
                hasilPanenKg,
                hargaPerKg,
                biayaProduksi,
                jenisIrigasi,
                getPendapatanKotor(),
                getPendapatanBersih(),
                getZakatKg(),
                getZakatUang()
        );
    }
}
