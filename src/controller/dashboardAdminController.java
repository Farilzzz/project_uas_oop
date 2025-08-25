package controller;

import model.dashboardAdminModel;

public class dashboardAdminController {

    private dashboardAdminModel model;

    public dashboardAdminController() {
        model = new dashboardAdminModel();
    }

    public int getTotalUser() {
        return model.hitungJumlahData("user");
    }

    public int getZakatFitrah() {
        return model.hitungJumlahData("zakat_fitrah");
    }

    public int getZakatEmasPerak() {
        return model.hitungZakatEmasPerak();
    }

    public int getZakatPenghasilan() {
        return model.hitungJumlahData("zakat_penghasilan");
    }

    public int getZakatPerdagangan() {
        return model.hitungJumlahData("zakat_perdagangan");
    }

    public int getZakatPeternakan() {
        return model.hitungZakatPeternakan();
    }

    public int getZakatGandum() {
        return model.hitungJumlahData("zakat_gandum");
    }

    public int getZakatKurmaAnggur() {
        return model.hitungZakatKurmaAnggur();
    }
}
