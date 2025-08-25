package controller;

import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
import model.dataZakatPenghasilanModel;

public class dataZakatPenghasilanController {
    private dataZakatPenghasilanModel model;
    
    public dataZakatPenghasilanController() throws SQLException {
        model = new dataZakatPenghasilanModel();
    }

    public DefaultTableModel ambilModelTabelZakatPenghasilan() {
        return model.getZakatPenghasilanTableModel();
    }
}
