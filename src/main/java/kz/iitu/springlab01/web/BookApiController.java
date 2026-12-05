package kz.iitu.springlab01.web;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import kz.iitu.springlab01.catalog.Book;
import kz.iitu.springlab01.catalog.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/lab12/books")
public class BookApiController {
    private final BookService service;

    public BookApiController(BookService service) {
        this.service = service;
    }

    @GetMapping
    public List<Book> all() {
        return service.findAll(null);
    }

    @GetMapping("/{id}")
    public Book byId(@PathVariable long id) {
        return service.findById(id).orElseThrow(() -> new BookNotFoundException(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Book create(@Valid @RequestBody CreateBookRequest request) {
        return service.create(new Book(null, request.title(), request.author(), request.year()));
    }

    public record CreateBookRequest(
            @NotBlank String title,
            @NotBlank String author,
            @Min(1450) int year
    ) {}

    public static class BookNotFoundException extends RuntimeException {
        public BookNotFoundException(long id) {
            super("Book " + id + " not found");
        }
    }
}
