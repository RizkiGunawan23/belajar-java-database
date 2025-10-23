package rizki.gunawan.database;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.junit.jupiter.api.Test;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class ConnectionPoolTest {
    @Test
    void testHikariCP() {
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

        HikariDataSource dataSource = new HikariDataSource(config);
        try (Connection connection = dataSource.getConnection()) {
            // Lakukan operasi database dengan connection
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            dataSource.close();
        }
    }

    @Test
    void testConnectionUtil() {
        HikariDataSource dataSource = ConnectionUtil.getDataSource();
        try (Connection connection = dataSource.getConnection()) {
            // Lakukan operasi database dengan connection
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            dataSource.close();
        }
    }

    @Test
    void testCreateStatement() throws SQLException {
        Connection connection = ConnectionUtil.getDataSource().getConnection();

        Statement statement = connection.createStatement();

        statement.close();
        connection.close();
    }

    @Test
    void testExecuteUpdateInsert() throws SQLException {
        Connection connection = ConnectionUtil.getDataSource().getConnection();

        Statement statement = connection.createStatement();

        // String sql = "INSERT INTO customers(id, name, email) VALUES ('c002',
        // 'Albert', 'albert@mail.com')";
        String sql = "INSERT INTO customers(id, name, email) VALUES ('c001', 'Rizki Gunawan', 'rizkigunawan@mail.com')";
        int updateCount = statement.executeUpdate(sql);
        System.out.println("Update Count: " + updateCount);

        statement.close();
        connection.close();
    }

    @Test
    void testExecuteUpdateUpdate() throws SQLException {
        Connection connection = ConnectionUtil.getDataSource().getConnection();

        Statement statement = connection.createStatement();

        String sql = "UPDATE customers SET name='Albert Einstein' WHERE id='c002'";
        int updateCount = statement.executeUpdate(sql);
        System.out.println("Update Count: " + updateCount);

        statement.close();
        connection.close();
    }

    @Test
    void testExecuteUpdateDelete() throws SQLException {
        Connection connection = ConnectionUtil.getDataSource().getConnection();

        Statement statement = connection.createStatement();

        String sql = "DELETE FROM customers WHERE id='c001'";
        int updateCount = statement.executeUpdate(sql);
        System.out.println("Update Count: " + updateCount);

        statement.close();
        connection.close();
    }

    @Test
    void testExecuteQuery() throws SQLException {
        Connection connection = ConnectionUtil.getDataSource().getConnection();

        Statement statement = connection.createStatement();

        String sql = "SELECT * FROM customers";
        ResultSet resultSet = statement.executeQuery(sql);

        resultSet.close();
        statement.close();
        connection.close();
    }
}
