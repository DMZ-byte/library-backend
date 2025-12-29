package mdt.zadacamdt.service.impl;

import mdt.zadacamdt.model.Author;
import mdt.zadacamdt.model.Book;
import mdt.zadacamdt.repository.AuthorRepository;
import mdt.zadacamdt.service.AuthorService;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorServiceImpl(AuthorRepository authorRepository) {
        this.authorRepository = authorRepository;
    }

    @Override
    public List<Author> listOfAuthors() {
        return this.authorRepository.findAll();
    }

    @Override
    public Optional<Author> createAuthor(String name, Date birthday, List<Book> books) {
        Author author = new Author(name, birthday, books);

        return Optional.of(this.authorRepository.save(author));
    }

    @Override
    public Optional<Author> getAuthorById(Long id) {
        return this.authorRepository.findById(id);
    }

    @Override
    public Optional<Author> updateAuthor(Long id,String name, Date birthday) {
        Author author = authorRepository.findById(id).orElseThrow(() -> new RuntimeException("Didnt find author by name."));
        author.setName(name);
        author.setBirthday(birthday);

        return Optional.of(this.authorRepository.save(author));
    }

    @Override
    public void deleteAuthorById(Long id) {
        this.authorRepository.deleteById(id);
    }
}
