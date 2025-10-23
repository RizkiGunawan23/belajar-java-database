package rizki.gunawan.database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;

import org.junit.jupiter.api.Test;

public class BatchTest {
    @Test
    void testStatement() throws SQLException {
        Connection connection = ConnectionUtil.getDataSource().getConnection();

        Statement statement = connection.createStatement();

        String sql = "INSERT INTO comments(email, comment) VALUES ('rizki@mail.com', 'hi')";

        for (int i = 0; i < 1_000; i++) 
            statement.addBatch(sql);

        int[] result = statement.executeBatch();

        System.out.println("Total row inserted: " + result.length);

        statement.close();
        connection.close(); 
    }

    @Test
    void testPreparedStatement() throws SQLException {
        Connection connection = ConnectionUtil.getDataSource().getConnection();

        String sql = "INSERT INTO comments(email, comment) VALUES (?, ?)";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);

        for (int i = 1; i <= 1_000; i++) {
            preparedStatement.clearParameters();
            preparedStatement.setString(1, "rizki@mail.com");
            preparedStatement.setString(2, "Hi ke-" + i);
            preparedStatement.addBatch();
        }
        
        int[] result = preparedStatement.executeBatch();

        System.out.println("Total row inserted: " + result.length);

        preparedStatement.close();
        connection.close(); 
    }
}
