package it.unife.biblioteca;

public record Book(long id, String isbn, String title, String author, boolean available) {

    public Book withAvailable(boolean available) {
        return new Book(id, isbn, title, author, available);
    }
}
