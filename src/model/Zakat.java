package model;

public abstract class Zakat {
    protected String jenisZakat;

    public Zakat(String jenisZakat) {
        this.jenisZakat = jenisZakat;
    }

    public String getJenisZakat() {
        return jenisZakat;
    }

    public void setJenisZakat(String jenisZakat) {
        this.jenisZakat = jenisZakat;
    }

    // Tambahkan abstract method
    public abstract double hitungZakat();
    
}









