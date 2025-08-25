package controller;

import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;
import model.userModel;

public class dataUserController {
    private userModel model;
    
    public dataUserController() throws SQLException {
        model = new userModel();
    }

    public DefaultTableModel ambilModelTabelUser() {
        return model.getUserTableModel();
    }
}
