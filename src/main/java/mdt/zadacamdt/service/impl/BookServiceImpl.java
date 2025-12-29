package mdt.zadacamdt.service.impl;

import mdt.zadacamdt.model.Author;
import mdt.zadacamdt.model.Book;
import mdt.zadacamdt.repository.BookRepository;
import mdt.zadacamdt.service.BookService;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.Optional;


@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public Book createBook(String title, String isbn, String publisher, Integer pageCount, String language, Author author) {
        Book book = new Book(title, isbn, publisher, pageCount, language, author);
        return this.bookRepository.save(book);
    }

    @Override
    public Optional<Book> findBookById(Long id) {
        return this.bookRepository.findById(id);
    }

    @Override
    public void deleteBookById(Long id) {
        this.bookRepository.deleteById(id);
    }

    @Override
    public List<Book> listOfBooks() {
        return this.bookRepository.findAll();
    }

    @Override
    public Optional<Book> updateBook(Long id, String title, String isbn, String publisher, Integer pageCount, String language, Author author) {
        Book book = this.bookRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Book not found")
        );
        book.setAuthor(author);
        book.setTitle(title);
        book.setIsbn(isbn);
        book.setPublisher(publisher);
        book.setPageCount(pageCount);
        book.setLanguage(language);

        return Optional.of(this.bookRepository.save(book));
    }

    @Override
    public List<Book> listAllBooksByAuthor(String authorName) {
        return this.bookRepository.findAllByAuthorName(authorName);
    }




}
