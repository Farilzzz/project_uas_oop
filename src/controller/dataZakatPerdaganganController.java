package controller;

import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
import model.dataZakatPerdaganganModel;

public class dataZakatPerdaganganController {

    private dataZakatPerdaganganModel model;

    public dataZakatPerdaganganController() throws SQLException {
        model = new dataZakatPerdaganganModel();
    }

    public DefaultTableModel ambilModelTabelZakatPerdagangan() {
        return model.getZakatPerdaganganTableModel();
    }
}
