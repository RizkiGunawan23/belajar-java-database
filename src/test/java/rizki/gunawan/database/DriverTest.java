package rizki.gunawan.database;

import java.sql.Driver;
import java.sql.DriverManager;
import java.util.Enumeration;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DriverTest {
    @Test
    void testDriver() {
        // Registrasi driver PostgreSQL secara eksplisit (meskipun sejak JDBC 4.0
        // biasanya otomatis)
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
}
