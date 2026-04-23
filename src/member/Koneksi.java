/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package member;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLDataException;
/**
 *
 * @author Ariansyah
 */

public class Koneksi {

    public static Connection getConnection() {
        try {
            String url = "jdbc:mysql://localhost:3306/db_fitnes";
            String user = "root";
            String pass = "maulana17";

            Connection conn = DriverManager.getConnection(url, user, pass);
            return conn;

        } catch (Exception e) {
            System.out.println("Koneksi gagal: " + e.getMessage());
            return null;
        }
    }
}
