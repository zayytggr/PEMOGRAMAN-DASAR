
package projekAkhir;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import org.mindrot.jbcrypt.BCrypt;
import javax.swing.JOptionPane;

public class AuthService {

    // PROSES REGISTER
    public static boolean register(
            String nama,
            String username,
            String password) {

        String sql = "INSERT INTO users "
                + "(nama, username, password_hash) "
                + "VALUES (?, ?, ?)";

        String hash = BCrypt.hashpw(
            password,
            BCrypt.gensalt(12)
        );

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement pst =
                conn.prepareStatement(sql)) {

            pst.setString(1, nama);
            pst.setString(2, username);
            pst.setString(3, hash);

            pst.executeUpdate();

            return true;

        } catch (SQLException e) {

            if (e.getErrorCode() == 1062) {

                JOptionPane.showMessageDialog(
                    null,
                    "Username sudah digunakan!"
                );

            } else {

                JOptionPane.showMessageDialog(
                    null,
                    "Registrasi gagal: " + e.getMessage()
                );
            }

            return false;
        }
    }


    // PROSES LOGIN
    public static boolean login(
            String username,
            String password) {

        String sql = "SELECT password_hash "
                + "FROM users WHERE username = ?";

        try (Connection conn = Koneksi.getConnection();
             PreparedStatement pst =
                conn.prepareStatement(sql)) {

            pst.setString(1, username);

            try (ResultSet rs = pst.executeQuery()) {

                if (rs.next()) {

                    String hash = rs.getString(
                        "password_hash"
                    );

                    return BCrypt.checkpw(
                        password,
                        hash
                    );
                }
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(
                null,
                "Login gagal: " + e.getMessage()
            );
        }

        return false;
    }
}
