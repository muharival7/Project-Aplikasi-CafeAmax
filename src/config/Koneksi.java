package Config;

import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Koneksi {
    private static Connection conn;

    public static Connection getConnection() {
        try {
           String url = "jdbc:mysql://localhost:3306/cafe_amax";
           String user = "root";
           String pass = "";

           conn = DriverManager.getConnection(url, user, pass);
        } catch (SQLException e) {
            System.err.println(e);
        }
        return conn;
    }

    public static Connection configDB() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}

