package mdt.zadacamdt.model;


import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
public class Book {
    public Long getId() {
        return id;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "book_id")
    private Long id;
    @Column(name = "title")
    @NotBlank(message = "Title is required")
    @Size(message = "Title must be between 1 and 200 characters")
    private String title;
    @NotBlank(message = "ISBN is required")
    private String isbn;

    @NotBlank(message = "Publisher is required")
    @Size(min = 1,max = 100,message = "Publisher must be between 2 and 100 characters")
    private String publisher;

    @NotNull(message = "Page count is required")
    @Min(value = 1,message = "Page count must be at least 1")
    @Max(value = 10000,message = "Page count cannot exceed 10000")
    private Integer pageCount;

    @NotBlank(message = "Language is required")
    private String language;
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "author_id")
    @JsonIgnoreProperties({"books", "hibernateLazyInitializer", "handler"})
    private Author author;

    public Book(String title, String isbn, String publisher, Integer pageCount, String language, Author author) {
        this.title = title;
        this.isbn = isbn;
        this.publisher = publisher;
        this.pageCount = pageCount;
        this.language = language;
        this.author = author;
    }

    public Book() {

    }

    public Book(String title, String isbn, String publisher, Integer pageCount, String language) {
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public Integer getPageCount() {
        return pageCount;
    }

    public void setPageCount(Integer pageCount) {
        this.pageCount = pageCount;
    }

    public String getLanguage() {
        return language;
    }

    public void setLanguage(String language) {
        this.language = language;
    }

    public Author getAuthor() {
        return author;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }
}
