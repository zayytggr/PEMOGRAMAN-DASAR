/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package projekAkhir;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class Koneksi {
    public static Connection getConnection() {
        try {
            String url =
                "jdbc:mysql://localhost:3306/db_stok_umkm";

            return DriverManager.getConnection(
                url, "root", ""
            );

        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return null;
        }
    }
}
