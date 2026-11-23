//Nama : Ahmad Zayyan Widyadhana
//Nim : 09020626044
package praktikumcrud;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Koneksi {
    private static final String URL = "jdbc:mysql://localhost:3306/db_mahasiswa";
    private static final String USER = "root";
    private static final String PASS = ""; // XAMPP bawaan: password kosong
    public static Connection getConnection() throws SQLException {
    return DriverManager.getConnection(URL, USER, PASS);
}
}
