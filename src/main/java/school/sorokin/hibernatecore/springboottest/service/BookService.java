package school.sorokin.hibernatecore.springboottest.service;

import org.springframework.stereotype.Service;
import school.sorokin.hibernatecore.springboottest.exception.ResourceNotFoundException;
import school.sorokin.hibernatecore.springboottest.model.Book;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class BookService {
    private final Map<Long, Book> bookMap;
    private Long idCounter;


    public BookService() {
        this.bookMap = new HashMap<>();
        this.idCounter = 0L;
    }

    public Book save(Book book) {
        Long id = ++idCounter;
        Book bookCreated = new Book(
                id, book.title(), book.author(), book.isbn()
        );
        bookMap.put(id, bookCreated);
        return bookCreated;
    }

    public Book findById(Long id)
    {
        Book book = bookMap.get(id);
        if (book==null) throw new ResourceNotFoundException("Сущность не найдена");
        return bookMap.get(id);
    }

    public List<Book> findByAll() {
        return bookMap.values().stream().toList();
    }

    public Book update(Long id , Book book) {
        Book bookUpdate = new Book(
                id,
                book.title(),
                book.author(),
                book.isbn()
        ) ;
        bookMap.put(id, bookUpdate);
        return bookUpdate;
    }

    public void delete(Long id) {
        bookMap.remove(id);
    }
 }
