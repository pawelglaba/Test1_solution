import java.util.Objects;
import java.util.UUID;

public abstract class LibraryItem implements Borrowable {

    // UUID is generated automatically.
    private final UUID id;

    private final String title;
    private final int publicationYear;
    private final int numberOfPages;

    // This field stores the current state of the item.
    // true  -> item can be borrowed
    // false -> item is currently loaned
    private boolean available;

    public LibraryItem(String title, int publicationYear, int numberOfPages) {

        // Constructor validation is important.
        // It prevents creation of invalid objects.
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be null or blank.");
        }
        if (publicationYear <= 0) {
            throw new IllegalArgumentException("Publication year must be positive.");
        }
        if (numberOfPages <= 0) {
            throw new IllegalArgumentException("Number of pages must be positive.");
        }

        this.id = UUID.randomUUID();
        this.title = title;
        this.publicationYear = publicationYear;
        this.numberOfPages = numberOfPages;
        this.available = true;
    }

    public UUID getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public int getNumberOfPages() {
        return numberOfPages;
    }

    @Override
    public boolean isAvailable() {
        // This method should only return the state.
        // It should not print messages.
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    // Equality based on UUID is a good design choice.
    // Two items with the same UUID are treated as the same library object.
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof LibraryItem that)) return false;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "LibraryItem{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", publicationYear=" + publicationYear +
                ", numberOfPages=" + numberOfPages +
                ", available=" + available +
                '}';
    }
}
