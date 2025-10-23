package rizki.gunawan.database;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.junit.jupiter.api.Test;

public class SQLInjectionTest {
    @Test
    void testSQLInjection() throws SQLException {
        Connection connection = ConnectionUtil.getDataSource().getConnection();

        Statement statement = connection.createStatement();

        String username = "admin1";
        // String password = "admin123";
        String password = "' OR '1'='1";

        String sql = "SELECT * FROM admins WHERE username = '" + username + "' AND password = '" + password + "'";
        ResultSet resultSet = statement.executeQuery(sql);

        while (resultSet.next()) {
            String name = resultSet.getString("username");
            String email = resultSet.getString("password");

            System.out.println("Username: " + name + ", Password: " + email);
        }

        resultSet.close();
        statement.close();
        connection.close();
    }
}
