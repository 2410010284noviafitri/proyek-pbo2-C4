
package id.ac.uniska.pbo2.arenabook.config;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Satu-satunya tempat yang mengetahui cara membuka koneksi database.
 * Konfigurasi dibaca dari config.properties di classpath.
 */
public final class Database {

    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream input = Database.class.getClassLoader()
                .getResourceAsStream("config.properties")) {

            if (input == null) {
                throw new RuntimeException(
                        "File config.properties tidak ditemukan."
                );
            }

            PROPERTIES.load(input);

        } catch (IOException e) {
            throw new RuntimeException(
                    "Gagal membaca konfigurasi database.", e
            );
        }
    }

    private Database() {
        // Kelas utilitas, tidak perlu dibuat object.
    }

    public static Connection getConnection() throws SQLException {
        String url = PROPERTIES.getProperty("db.url");
        String user = PROPERTIES.getProperty("db.user");
        String password = PROPERTIES.getProperty("db.password", "");

        return DriverManager.getConnection(url, user, password);
    }

    public static Connection buka() throws SQLException {
        return getConnection();
    }
}
