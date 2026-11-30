package backend;

import java.sql.Connection;
import java.sql.DriverManager;

public class Testkoneksi {

    public static Connection getConnection() {

        String url = "jdbc:mysql://localhost:3306/db_gym";
        String user = "root";
        String pass = "";

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection(url, user, pass);

        } catch (Exception e) {
            System.out.println("Koneksi gagal : " + e.getMessage());
            return null;
        }
    }
}