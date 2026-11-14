package it.unife.biblioteca;

import java.util.Optional;

public interface BookRepository {
    Optional<Book> findById(long id);
    Book save(Book book);
    boolean isReservedByOthers(long bookId, long memberId);
}
