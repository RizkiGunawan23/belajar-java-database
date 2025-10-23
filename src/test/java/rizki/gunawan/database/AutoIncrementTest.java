package rizki.gunawan.database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.junit.jupiter.api.Test;

public class AutoIncrementTest {
    @Test
    void testAutoIncrement() throws SQLException {
        Connection connection = ConnectionUtil.getDataSource().getConnection();

        String sql = "INSERT INTO comments(email, comment) VALUES (?, ?)";
        // Parameter kedua ini diperlukan agar bisa mendapatkan generated keys
        PreparedStatement preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);

        preparedStatement.setString(1, "guest@mail.com");
        preparedStatement.setString(2, "Hi, saya guest!");
        
        preparedStatement.executeUpdate();

        ResultSet resultSet = preparedStatement.getGeneratedKeys();
        if (resultSet.next()) {
            // Column index pakai angka 1, karena memang generated key tidak punya kolom.
            // Sesuaikan juga tipe data generated key-nya dengan tipe data id di database
            int generatedId = resultSet.getInt(1);
            System.out.println("Generated ID: " + generatedId);
        }

        preparedStatement.close();
        connection.close(); 
    }
}
