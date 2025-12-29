package mdt.zadacamdt.repository;

import mdt.zadacamdt.model.Author;
import mdt.zadacamdt.model.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {
    void deleteByTitle(String title);

    List<Book> findAllByAuthorName(String authorName);
}
