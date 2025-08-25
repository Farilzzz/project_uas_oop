package model;

public class historyZakatModel {

    private String jenisZakat;
    private String keterangan;
    private String jumlahZakat;
    private String jumlahUang;
    private String tanggal;
    private String status;

    public historyZakatModel(String jenisZakat, String keterangan, String jumlahZakat, String jumlahUang, String tanggal, String status) {
        this.jenisZakat = jenisZakat;
        this.keterangan = keterangan;
        this.jumlahZakat = jumlahZakat;
        this.jumlahUang = jumlahUang;
        this.tanggal = tanggal;
        this.status = status;
    }

    // Getter & Setter
    public String getJenisZakat() {
        return jenisZakat;
    }

    public String getKeterangan() {
        return keterangan;
    }

    public String getJumlahZakat() {
        return jumlahZakat;
    }

    public String getJumlahUang() {
        return jumlahUang;
    }

    public String getTanggal() {
        return tanggal;
    }

    public String getStatus() {
        return status;
    }
}
