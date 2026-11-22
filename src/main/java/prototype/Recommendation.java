package prototype;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Prototype containing an audience and its own deep-copied book collection.
 */
public final class Recommendation {
    private String targetAudience;
    private final List<Book> books;

    public Recommendation(String targetAudience) {
        this.targetAudience = requireAudience(targetAudience);
        this.books = new ArrayList<>();
    }

    public Recommendation clone() {
        Recommendation copy = new Recommendation(targetAudience);
        for (Book book : books) {
            copy.books.add(book.clone());
        }
        return copy;
    }

    public void setTargetAudience(String targetAudience) {
        this.targetAudience = requireAudience(targetAudience);
    }

    public void addBook(Book book) {
        books.add(Objects.requireNonNull(book, "book"));
    }

    public boolean removeBook(Book book) {
        return books.remove(book);
    }

    public String getTargetAudience() {
        return targetAudience;
    }

    public List<Book> getBooks() {
        return Collections.unmodifiableList(books);
    }

    @Override
    public String toString() {
        return targetAudience + " (" + books.size() + " books)";
    }

    private static String requireAudience(String audience) {
        Objects.requireNonNull(audience, "targetAudience");
        if (audience.isBlank()) {
            throw new IllegalArgumentException("Target audience cannot be blank");
        }
        return audience;
    }
}
