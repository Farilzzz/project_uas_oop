package model;

public class BerdasarkanNisabEmas extends ZakatMal {

    private double hargaEmas;
    private double hargaPerak;
    private double nisabEmas;
    private double nisabPerak;

    public BerdasarkanNisabEmas() {
        super("Nisab Emas");
        this.hargaEmas = 1754620;
        this.hargaPerak = 10591;
        this.nisabEmas = 85 * hargaEmas;
        this.nisabPerak = 595 * hargaPerak;
    }

    public double getHargaEmas() {
        return hargaEmas;
    }

    public double getHargaPerak() {
        return hargaPerak;
    }

    public double getNisabEmas() {
        return nisabEmas;
    }

    public double getNisabPerak() {
        return nisabPerak;
    }

    public String infoNisabEmas() {
        return "Nisab Emas: 85 gram x " + hargaEmas + " = Rp " + String.format("%,.0f", nisabEmas);
    }

    public String infoNisabPerak() {
        return "Nisab Perak: 595 gram x " + hargaPerak + " = Rp " + String.format("%,.0f", nisabPerak);
    }


    @Override
    public double hitungZakat() {
        return 0; // perhitungan zakat dilakukan di subclass spesifik (misal ZakatEmas)
    }

    @Override
    public boolean kenaNisab() {
        return false; // default: tidak dihitung langsung di sini
    }
}
