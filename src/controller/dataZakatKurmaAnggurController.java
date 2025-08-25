package controller;

import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
import model.dataZakatKurmaAnggurModel;

public class dataZakatKurmaAnggurController {
    private dataZakatKurmaAnggurModel model;
    
    public dataZakatKurmaAnggurController() throws SQLException {
        model = new dataZakatKurmaAnggurModel();
    }

    public DefaultTableModel ambilModelTabelZakatKurmaAnggur() {
        return model.getZakatKurmaAnggurTableModel();
    }
}