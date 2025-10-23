package rizki.gunawan.database;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.fail;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Enumeration;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

public class ConnectionTest {
    @BeforeAll
    static void setUp() {
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            fail("Driver PostgreSQL tidak ditemukan: " + e.getMessage());
        }

        // Verifikasi bahwa driver sudah terdaftar
        boolean driverFound = false;
        Enumeration<Driver> drivers = DriverManager.getDrivers();
        while (drivers.hasMoreElements()) {
            Driver driver = drivers.nextElement();
            if (driver.getClass().getName().equals("org.postgresql.Driver")) {
                driverFound = true;
                break;
            }
        }

        assertTrue(driverFound, "Driver PostgreSQL tidak terdaftar di DriverManager");
    }

    @Test
    void testConnection() {
        String jdbcUrl = "jdbc:postgresql://localhost/belajar_java_database";
        String username = "postgres";
        String password = "postgres";

        try (Connection connection = DriverManager.getConnection(jdbcUrl, username, password)) {
            assertTrue(connection != null && !connection.isClosed(), "Koneksi berhasil dibuat");
        } catch (SQLException e) {
            fail("Gagal membuat koneksi: " + e.getMessage());
        }
    }
}
