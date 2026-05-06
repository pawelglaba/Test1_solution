public class ComicBook extends LibraryItem {

    private final String illustrator;

    public ComicBook(String title, int publicationYear, int numberOfPages, String illustrator) {
        super(title, publicationYear, numberOfPages);

        if (illustrator == null || illustrator.isBlank()) {
            throw new IllegalArgumentException("Illustrator cannot be null or blank.");
        }

        this.illustrator = illustrator;
    }

    public String getIllustrator() {
        return illustrator;
    }

    @Override
    public String toString() {
        return "ComicBook{" +
                "id=" + getId() +
                ", title='" + getTitle() + '\'' +
                ", publicationYear=" + getPublicationYear() +
                ", numberOfPages=" + getNumberOfPages() +
                ", available=" + isAvailable() +
                ", illustrator='" + illustrator + '\'' +
                '}';
    }
}