package rizki.gunawan.database;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.junit.jupiter.api.Test;

public class ResultSetTest {
    @Test
    void testExecuteQuery() throws SQLException {
        Connection connection = ConnectionUtil.getDataSource().getConnection();

        Statement statement = connection.createStatement();

        String sql = "SELECT * FROM customers";
        ResultSet resultSet = statement.executeQuery(sql);

        while (resultSet.next()) {
            // Bisa pakai nama tabel di depan kolom jika ada join dari beberapa tabel yang
            // memiliki nama kolom sama agar tidak bingung. Namun jika tidak ada join, tidak
            // perlu pakai nama tabel di depan kolom.

            // String id = resultSet.getString("customers.id");
            String id = resultSet.getString("id");
            // String name = resultSet.getString("customers.name");
            String name = resultSet.getString("name");
            // String email = resultSet.getString("customers.email");
            String email = resultSet.getString("email");

            System.out.println("{ id: " + id + ", name: " + name + ", email: " + email + " }");
        }

        resultSet.close();
        statement.close();
        connection.close();
    }
}
