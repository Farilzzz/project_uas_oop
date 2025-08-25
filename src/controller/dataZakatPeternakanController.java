package controller;

import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
import model.dataZakatPeternakanModel;

public class dataZakatPeternakanController {

    private dataZakatPeternakanModel model;

    public dataZakatPeternakanController() throws SQLException {
        model = new dataZakatPeternakanModel();
    }

    public DefaultTableModel ambilModelTabelZakatPeternakan() {
        return model.getZakatPeternakanTabelModel();
    }
}
