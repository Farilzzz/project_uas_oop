package model;

public abstract class ZakatMal extends Zakat {

    protected String jenisNisab;
    protected String infoJenisNisab;

    public ZakatMal(String jenisNisab) {
        super("Zakat Mal");
        this.jenisNisab = jenisNisab;
    }

    public String getJenisNisab() {
        return jenisNisab;
    }

    public String getInfoJenisNisab() {
        return infoJenisNisab;
    }

    public void setInfoJenisNisab(String infoJenisNisab) {
        this.infoJenisNisab = infoJenisNisab;
    }

    @Override
    public abstract double hitungZakat();

    public abstract boolean kenaNisab();
}
