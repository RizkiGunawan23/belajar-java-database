package rizki.gunawan.database;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class ConnectionUtil {
    private static HikariDataSource dataSource;

    static {
        HikariConfig config = new HikariConfig();
        config.setDriverClassName("org.postgresql.Driver");
        config.setJdbcUrl("jdbc:postgresql://localhost:5432/belajar_java_database");
        config.setUsername("postgres");
        config.setPassword("postgres");

        // Maximum connection yang diizinkan dalam pool
        config.setMaximumPoolSize(10);

        // Minimum connection idle yang dipertahankan dalam pool
        config.setMinimumIdle(5);

        // Waktu maksimal dari connection idle sebelum dihapus dari pool (dalam
        // milidetik).
        config.setIdleTimeout(60 * 1_000);

        // Waktu maksimal sebuah connection dapat digunakan sebelum di-recycle (dalam
        // milidetik).
        config.setMaxLifetime(10 * 60 * 1_000);

        // Waktu maksimal untuk mendapatkan connection dari pool (dalam milidetik).
        config.setConnectionTimeout(30 * 1_000);

        dataSource = new HikariDataSource(config);
    }

    public static HikariDataSource getDataSource() {
        return dataSource;
    }
}
