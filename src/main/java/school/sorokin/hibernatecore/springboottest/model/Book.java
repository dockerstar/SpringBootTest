package school.sorokin.hibernatecore.springboottest.model;

public record Book(
        Long book_id,
        String title,
        String author,
        String isbn
) {
}
