package rizki.gunawan.database.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import rizki.gunawan.database.ConnectionUtil;
import rizki.gunawan.database.entity.Comment;

public class CommentRepositoryImpl implements CommentRepository{
    
    @Override
    public void save(Comment comment) {
        try (Connection connection = ConnectionUtil.getDataSource().getConnection()) {
            connection.setAutoCommit(false);

            String sql = "INSERT INTO comments(email, comment) VALUES (?, ?)";

            try (PreparedStatement preparedStatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
                preparedStatement.setString(1, comment.getEmail());
                preparedStatement.setString(2, comment.getComment());
                preparedStatement.executeUpdate();

                try (ResultSet resultSet = preparedStatement.getGeneratedKeys()) {
                    // Jika ada key yang di-generate, maka proses berhasil.
                    // Set id ke objek comment menggunakan id yang di-generate database.
                    if (resultSet.next()) {
                        comment.setId(resultSet.getInt(1));
                    }
                }
            }

            connection.commit();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Comment findById(Integer id) {
        try (Connection connection = ConnectionUtil.getDataSource().getConnection()) {
            String sql = "SELECT * FROM comments WHERE id = ?";

            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                preparedStatement.setInt(1, id);
                preparedStatement.executeQuery();

                try (ResultSet resultSet = preparedStatement.getResultSet()) {
                    // Jika ditemukan, return object Comment
                    if (resultSet.next()) {
                        return new Comment(
                            resultSet.getInt("id"),
                            resultSet.getString("email"),
                            resultSet.getString("comment")
                        );
                    }

                    // Jika tidak ditemukan, kembalikan null
                    return null;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public List<Comment> findAll() {
        try (Connection connection = ConnectionUtil.getDataSource().getConnection()) {
            String sql = "SELECT * FROM comments";
            
            try (Statement statement = connection.createStatement()) {
                try (ResultSet resultSet = statement.executeQuery(sql)) {
                    List<Comment> comments = new ArrayList<>();

                    // Selama masih ada data, tambahkan ke list
                    while (resultSet.next()) {
                        Comment comment = new Comment(
                            resultSet.getInt("id"),
                            resultSet.getString("email"),
                            resultSet.getString("comment")
                        );
                        comments.add(comment);
                    }

                    // Mengembalikan daftar komentar.
                    // Bisa ada atau kosong.
                    return comments;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    
    @Override
    public List<Comment> findAllByEmail(String email) {
        try (Connection connection = ConnectionUtil.getDataSource().getConnection()) {
            String sql = "SELECT * FROM comments WHERE email = ?";
            
            try (PreparedStatement preparedStatement = connection.prepareStatement(sql)) {
                preparedStatement.setString(1, email);
                
                try (ResultSet resultSet = preparedStatement.executeQuery()) {
                    List<Comment> comments = new ArrayList<>();
                    
                    // Selama masih ada data, tambahkan ke list
                    while (resultSet.next()) {
                        Comment comment = new Comment(
                            resultSet.getInt("id"),
                            resultSet.getString("email"),
                            resultSet.getString("comment")
                        );
                        comments.add(comment);
                    }

                    return comments;
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
