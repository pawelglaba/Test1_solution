public class Book extends LibraryItem {

    private final String author;

    public Book(String title, int publicationYear, int numberOfPages, String author) {
        super(title, publicationYear, numberOfPages);

        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("Author cannot be null or blank.");
        }

        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    @Override
    public String toString() {
        return "Book{" +
                "id=" + getId() +
                ", title='" + getTitle() + '\'' +
                ", publicationYear=" + getPublicationYear() +
                ", numberOfPages=" + getNumberOfPages() +
                ", available=" + isAvailable() +
                ", author='" + author + '\'' +
                '}';
    }
}