package mdt.zadacamdt.controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import mdt.zadacamdt.model.Author;
import mdt.zadacamdt.model.Book;
import mdt.zadacamdt.service.AuthorService;
import mdt.zadacamdt.service.BookService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:3000")
@Validated
public class RestingController {
    private final AuthorService authorService;
    private final BookService bookService;

    public RestingController(AuthorService authorService, BookService bookService) {
        this.authorService = authorService;
        this.bookService = bookService;
    }
    @Operation(summary = "Get all authors", description = "Retrieves list of all authors")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved list",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Author.class)))
    })
    @GetMapping("/authors")
    public List<Author> getAllAuthors(){
        return this.authorService.listOfAuthors();
    }


    @Operation(summary = "Get author by ID", description = "Retrieves a specific author by their ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Author found",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Author.class))),
            @ApiResponse(responseCode = "404", description = "Author not found",
                    content = @Content)
    })
    @GetMapping("/authors/{id}")
    public Optional<Author> getAuthorById(@PathVariable Long id){
        return Optional.of(this.authorService.getAuthorById(id).orElseThrow(
                ()-> new RuntimeException("Author not found")
        ));
    }



    @Operation(summary = "Update author", description = "Updates an existing author's information")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Author updated successfully",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Author.class))),
            @ApiResponse(responseCode = "404", description = "Author not found",
                    content = @Content),
            @ApiResponse(responseCode = "400", description = "Invalid input",
                    content = @Content)
    })
    @PostMapping("/authors/update/{id}")
    public Optional<Author> updateAuthor(@PathVariable Long id, String name,@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Date birthday){
        Author author = this.authorService.getAuthorById(id).orElseThrow(
                () -> new RuntimeException("Author not found")
        );
        return this.authorService.updateAuthor(id,name,birthday);
    }

    @Operation(summary = "Delete author", description = "Deletes an author from the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Author deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Author not found",
                    content = @Content)
    })
    @PostMapping("/authors/delete/{id}")
    public void deleteAuthor(@PathVariable Long id){
        this.authorService.deleteAuthorById(id);
    }


    @Operation(summary = "Create new author", description = "Creates a new author in the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Author created successfully",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Author.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input",
                    content = @Content)
    })
    @PostMapping("/authors/create")
    public Optional<Author> createAuthor(
            @RequestParam String name,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Date birthday
    ) {
        return this.authorService.createAuthor(name, birthday, new ArrayList<>());
    }
    //books


    @Operation(summary = "Get all books", description = "Retrieves a list of all books in the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved list",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Book.class)))
    })
    @GetMapping("/books")
    public List<Book> getAllBooks(){
        return this.bookService.listOfBooks();
    }


    @Operation(summary = "Create new book", description = "Creates a new book in the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Book created successfully",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Book.class))),
            @ApiResponse(responseCode = "400", description = "Invalid input",
                    content = @Content),
            @ApiResponse(responseCode = "404", description = "Author not found",
                    content = @Content)
    })
    @PostMapping("/book/create")
    public Book createBook(@RequestParam String title,@RequestParam String isbn,@RequestParam String publisher,@RequestParam Integer pageCount,
                           @RequestParam String language,@RequestParam Author author){
        return this.bookService.createBook(title,isbn,publisher,pageCount,language,author);
    }


    @Operation(summary = "Get book by ID", description = "Retrieves a specific book by its ID")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Book found",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Book.class))),
            @ApiResponse(responseCode = "404", description = "Book not found",
                    content = @Content)
    })
    @GetMapping("/books/{id}")
    public Optional<Book> getBookById(@PathVariable Long id){
        return this.bookService.findBookById(id);
    }


    @Operation(summary = "Update book", description = "Updates an existing book's information")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Book updated successfully",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Book.class))),
            @ApiResponse(responseCode = "404", description = "Book or Author not found",
                    content = @Content),
            @ApiResponse(responseCode = "400", description = "Invalid input",
                    content = @Content)
    })
    @PostMapping("/books/update/{id}")
    public Optional<Book> updateBook(@PathVariable Long id,String title, String isbn, String publisher, Integer pageCount, String language, Author author){
        return this.bookService.updateBook(id, title, isbn, publisher, pageCount, language,  author);
    }

    @Operation(summary = "Delete book", description = "Deletes a book from the system")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Book deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Book not found",
                    content = @Content)
    })
    @PostMapping("/books/delete/{id}")
    public void deleteBook(@PathVariable Long id){
        this.bookService.deleteBookById(id);
    }


    @Operation(summary = "Get books by author name", description = "Retrieves all books written by a specific author")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Successfully retrieved books",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(implementation = Book.class)))
    })
    @GetMapping("/books/by-author/{author}")
    public List<Book> getBooksByAuthor(@PathVariable String author){
        return this.bookService.listAllBooksByAuthor(author);
    }

}
