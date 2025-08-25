package controller;

import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
import model.dataZakatEmasPerakModel;

public class dataZakatEmasPerakController {
    private dataZakatEmasPerakModel model;
    
    public dataZakatEmasPerakController() throws SQLException {
        model = new dataZakatEmasPerakModel();
    }

    public DefaultTableModel ambilModelTabelZakatEmasPerak() {
        return model.getZakatEmasPerakTableModel();
    }
}
