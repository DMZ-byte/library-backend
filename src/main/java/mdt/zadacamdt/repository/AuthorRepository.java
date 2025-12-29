package mdt.zadacamdt.repository;


import mdt.zadacamdt.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {
    void deleteById(Long id);

    List<Author> findAll();

    Optional<Author> findAuthorByName(String name);
}
