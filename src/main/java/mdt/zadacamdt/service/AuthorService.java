package mdt.zadacamdt.service;

import mdt.zadacamdt.model.Author;
import mdt.zadacamdt.model.Book;

import java.util.Date;
import java.util.List;
import java.util.Optional;

public interface AuthorService {
    List<Author> listOfAuthors();

    Optional<Author> createAuthor(String name, Date birthday, List<Book> books);

    Optional<Author> getAuthorById(Long id);

    Optional<Author> updateAuthor(Long id,String name, Date birthday);

    void deleteAuthorById(Long id);
}
