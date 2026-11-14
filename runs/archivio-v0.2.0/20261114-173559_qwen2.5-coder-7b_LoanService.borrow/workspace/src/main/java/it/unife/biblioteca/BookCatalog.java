package it.unife.biblioteca;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class BookCatalog {

    /**
     * Searches title and author, ignoring case and surrounding spaces. A blank
     * query matches every book. The result is a new list sorted by title
     * (case-insensitive). A null or empty list of books gives an empty list.
     * A null query is an error, even when the list is null or empty.
     */
    public List<Book> search(List<Book> books, String query) {
        if (query == null) {
            throw new IllegalArgumentException("query nulla");
        }
        if (books == null || books.isEmpty()) {
            return List.of();
        }
        String q = query.trim().toLowerCase();
        List<Book> result = new ArrayList<>();
        for (Book b : books) {
            if (q.isEmpty()
                    || b.title().toLowerCase().contains(q)
                    || b.author().toLowerCase().contains(q)) {
                result.add(b);
            }
        }
        result.sort(Comparator.comparing(b -> b.title().toLowerCase()));
        return result;
    }
}
