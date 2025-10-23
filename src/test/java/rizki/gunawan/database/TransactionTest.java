package rizki.gunawan.database;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import org.junit.jupiter.api.Test;

public class TransactionTest {
    @Test
    void testCommit() throws SQLException {
        Connection connection = ConnectionUtil.getDataSource().getConnection();
        connection.setAutoCommit(false);

        String sql = "INSERT INTO comments(email, comment) VALUES (?, ?)";
        
        int result = 0;
        
        for (int i = 1; i <= 100; i++) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, "rizki@mail.com");
            preparedStatement.setString(2, "Hi ke-" + i);
            preparedStatement.executeUpdate();
            preparedStatement.close();
            result++;
        }
        

        System.out.println("Total row inserted: " + result);

        connection.commit();
        connection.close(); 
    }

    @Test
    void testRollback() throws SQLException {
        Connection connection = ConnectionUtil.getDataSource().getConnection();
        connection.setAutoCommit(false);

        String sql = "INSERT INTO comments(email, comment) VALUES (?, ?)";
        
        int result = 0;
        
        for (int i = 1; i <= 100; i++) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, "rizki@mail.com");
            preparedStatement.setString(2, "Hi ke-" + i);
            preparedStatement.executeUpdate();
            preparedStatement.close();
            result++;
        }
        

        System.out.println("Total row inserted: " + result);

        connection.rollback();
        connection.close(); 
    }
}
