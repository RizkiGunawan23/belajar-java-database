package rizki.gunawan.database.repository;

import java.util.List;

import rizki.gunawan.database.entity.Comment;

public interface CommentRepository {
    
    void save(Comment comment);

    Comment findById(Integer id);

    List<Comment> findAll();

    List<Comment> findAllByEmail(String email);

}
