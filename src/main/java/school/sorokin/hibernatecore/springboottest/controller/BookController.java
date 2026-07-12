package school.sorokin.hibernatecore.springboottest.controller;

import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import school.sorokin.hibernatecore.springboottest.model.Book;
import school.sorokin.hibernatecore.springboottest.service.BookService;

import java.util.List;

@RestController
@RequestMapping("/api/book")
public class BookController {
    private final BookService bookService;
    private final Logger log = LoggerFactory.getLogger(BookController.class);

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @PostMapping
    public ResponseEntity<Book> create(@RequestBody @Valid Book book) {
        log.info("Пользователь создан");
        return ResponseEntity.status(HttpStatus.CREATED).body(bookService.save(book));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> findById(@PathVariable Long id) {
        Book book = bookService.findById(id);
        if (book == null) {
            log.info("Book с id = %s не существует".formatted(id));
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        log.info("Book с id = %s найден: \n%s".formatted(id, book));
        return ResponseEntity.ok(book);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Book> update(
            @PathVariable Long id,
            @RequestBody @Valid Book updateBook) {
        Book book = bookService.findById(id);
        if (book== null) {
            log.info("Book с id = %s не существует".formatted(id));
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        log.info("Book с id = %s найден: \n%s".formatted(id, book));
        return ResponseEntity.ok(bookService.update(id, updateBook));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        Book book = bookService.findById(id);
        if (book == null) {
            log.info("Book с id = %s не существует".formatted(id));
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        bookService.delete(id);
        log.info("Book с id = %s удален".formatted(id));
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<Book>> findByAll() {
        return ResponseEntity.ok(bookService.findByAll());
    }
}
