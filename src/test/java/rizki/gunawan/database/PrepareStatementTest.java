package rizki.gunawan.database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import org.junit.jupiter.api.Test;

public class PrepareStatementTest {
    @Test
    void testPrepareStatement() throws SQLException {
        Connection connection = ConnectionUtil.getDataSource().getConnection();

        String username = "admin1";
        String password = "admin123";
        String sql = "SELECT * FROM admins WHERE username = ? AND password = ?";

        PreparedStatement statement = connection.prepareStatement(sql);
        statement.setString(1, username);
        statement.setString(2, password);

        ResultSet resultSet = statement.executeQuery();
        while (resultSet.next()) {
            System.out.println(
                    "Username: " + resultSet.getString("username") + ", Password: " + resultSet.getString("password"));
        }

        statement.close();
        connection.close();
    }
}
