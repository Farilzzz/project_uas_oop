/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package koneksi;

import java.beans.Statement;
import java.sql.*;

/**
 *
 * @author ASUS
 */
public class koneksi {

    Connection con;
    Statement stm;

    public static Connection getConnection() {
        Connection conn = null;
        String url = "jdbc:mysql://localhost/project_uas";
        String user = "root";
        String password = "";
        try {
            conn = DriverManager.getConnection(url, user, password);

        } catch (SQLException e) {
            System.out.println(e);
        }
        return conn;
    }

    public static void main(String[] args) {
        try {
            Connection c = koneksi.getConnection();
            System.out.println(String.format("Connection to database %s" + " succesfully.", c.getCatalog()));

        } catch (SQLException e) {
            System.out.println(e);
        }
    }
}
