public class Magazine extends LibraryItem {

    private final int issueNumber;

    public Magazine(String title, int publicationYear, int numberOfPages, int issueNumber) {
        super(title, publicationYear, numberOfPages);

        if (issueNumber <= 0) {
            throw new IllegalArgumentException("Issue number must be positive.");
        }

        this.issueNumber = issueNumber;
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    @Override
    public String toString() {
        return "Magazine{" +
                "id=" + getId() +
                ", title='" + getTitle() + '\'' +
                ", publicationYear=" + getPublicationYear() +
                ", numberOfPages=" + getNumberOfPages() +
                ", available=" + isAvailable() +
                ", issueNumber=" + issueNumber +
                '}';
    }
}