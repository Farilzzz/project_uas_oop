package model;

public class bayarZakatModel {

    private int userId;
    private String jenisZakat;
    private String status;
    private String tanggalPembayaran;

    public bayarZakatModel(int userId, String jenisZakat, String status, String tanggalPembayaran) {
        this.userId = userId;
        this.jenisZakat = jenisZakat;
        this.status = status;
        this.tanggalPembayaran = tanggalPembayaran;
    }

    // Getter & Setter
    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getJenisZakat() {
        return jenisZakat;
    }

    public void setJenisZakat(String jenisZakat) {
        this.jenisZakat = jenisZakat;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getTanggalPembayaran() {
        return tanggalPembayaran;
    }

    public void setTanggalPembayaran(String tanggalPembayaran) {
        this.tanggalPembayaran = tanggalPembayaran;
    }
}
