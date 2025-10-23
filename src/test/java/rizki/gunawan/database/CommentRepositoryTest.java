package rizki.gunawan.database;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import rizki.gunawan.database.entity.Comment;
import rizki.gunawan.database.repository.CommentRepository;
import rizki.gunawan.database.repository.CommentRepositoryImpl;

public class CommentRepositoryTest {

    private CommentRepository commentRepository;

    @BeforeEach
    void setUp() {
        commentRepository = new CommentRepositoryImpl();
    }

    @Test
    void testSave() {
        Comment comment = new Comment("gunawan@mail.com", "Ini komentar dari Gunawan");
        commentRepository.save(comment);

        assertNotNull(comment.getId());
    }

    @Test
    void testFindById() {
        Comment comment = commentRepository.findById(1003302);
        assertNotNull(comment);
    }

    @Test
    void testFindAll() {
        List<Comment> comments = commentRepository.findAll();
        assertNotNull(comments);
    }

    @Test
    void testFindAllByEmail() {
        List<Comment> comments = commentRepository.findAllByEmail("rizki@mail.com");
        assertNotNull(comments);
    }

}
