/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package class_and_view;

/**
 *
 * @author ASUS
 */
public class ZakatFitrah extends Zakat {

    private int jumlahJiwa;
    final private double hargaBerasPerKg = 40000;
    private double jumlahUang;
    private double jumlahZakat;
    private double nisab;
    
    public ZakatFitrah(int jumlahJiwa) {
        super("Zakat Fitrah");
        this.jumlahJiwa = jumlahJiwa;
        this.jumlahZakat = jumlahJiwa * 2.5; // 2,5kg/jiwa
        this.jumlahUang = jumlahJiwa * hargaBerasPerKg;
        this.nisab = 2.5;
    }

  public int getJumlahJiwa() {
        return jumlahJiwa;
    }

    public double getHargaBerasPerKg() {
        return hargaBerasPerKg;
    }

    public double getJumlahZakat() {
        return jumlahZakat;
    }

    public double getJumlahUang() {
        return jumlahUang;
    }

    public double getNisab() {
        return nisab;
    }

}
