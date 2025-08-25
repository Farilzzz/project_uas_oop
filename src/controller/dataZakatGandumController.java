package controller;

import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
import model.dataZakatGandumModel;

public class dataZakatGandumController {

    private dataZakatGandumModel model;

    public dataZakatGandumController() throws SQLException {
        model = new dataZakatGandumModel();
    }

    public DefaultTableModel ambilModelTabelZakatGandum() {
        return model.getZakatGandumTableModel();
    }
}
