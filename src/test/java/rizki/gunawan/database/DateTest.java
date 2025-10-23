package rizki.gunawan.database;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Time;
import java.sql.Timestamp;

import org.junit.jupiter.api.Test;

public class DateTest {
    @Test
    void testDate() throws SQLException {
        Connection connection = ConnectionUtil.getDataSource().getConnection();

        String sql = "INSERT INTO sample_time(sample_date, sample_time, sample_timestamp) VALUES (?, ?, ?)";
        PreparedStatement preparedStatement = connection.prepareStatement(sql);

        preparedStatement.clearParameters();
        preparedStatement.setDate(1, new Date(System.currentTimeMillis()));
        preparedStatement.setTime(2, new Time(System.currentTimeMillis()));
        preparedStatement.setTimestamp(3, new Timestamp(System.currentTimeMillis()));
        
        int result = preparedStatement.executeUpdate();

        System.out.println("Total row inserted: " + result);

        preparedStatement.close();
        connection.close(); 
    }

    @Test
    void testDateQuery() throws SQLException {
        Connection connection = ConnectionUtil.getDataSource().getConnection();

        Statement statement = connection.createStatement();
        
        String sql = "SELECT * FROM sample_time";
        
        ResultSet result = statement.executeQuery(sql);

        while (result.next()) {
            Date sampleDate = result.getDate("sample_date");
            Time sampleTime = result.getTime("sample_time");
            Timestamp sampleTimestamp = result.getTimestamp("sample_timestamp");
            System.out.println("sample_date: " + sampleDate + ", sample_time: " + sampleTime + ", sample_timestamp: " + sampleTimestamp);
        }

        statement.close();
        connection.close(); 
    }
}
