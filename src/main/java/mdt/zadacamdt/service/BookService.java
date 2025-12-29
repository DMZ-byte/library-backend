package mdt.zadacamdt.service;

import mdt.zadacamdt.model.Author;
import mdt.zadacamdt.model.Book;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

public interface BookService {
    /*
   * private String title;
   private String isbn;
   private String publisher;
   private Integer pageCount;
   private String language;
   * */
    Book createBook(String title, String isbn, String publisher, Integer pageCount, String language, Author author);

    Optional<Book> findBookById(Long id);

    void deleteBookById(Long id);

    List<Book> listOfBooks();
    Optional<Book> updateBook(Long id,String title, String isbn, String publisher, Integer pageCount, String language, Author author);

    List<Book> listAllBooksByAuthor(String authorName);

}
