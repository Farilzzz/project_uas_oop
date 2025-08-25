package controller;

import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
import model.ZakatFitrah;

public class dataZakatFitrahController {
    private ZakatFitrah model;
    
    public dataZakatFitrahController() throws SQLException {
        model = new ZakatFitrah();
    }

    public DefaultTableModel ambilModelTabelZakatFitrah() {
        return model.getZakatFitrahTableModel();
    }
}
