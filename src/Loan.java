import java.time.LocalDate;

public class Loan {

    // A Loan is not a Library.
    // A Loan is not a LibraryItem.
    // A Loan is one borrowing event.
    private final LibraryItem item;
    private final Member member;
    private final LocalDate loanDate;
    private final int numberOfDays;

    public Loan(LibraryItem item, Member member, LocalDate loanDate, int numberOfDays) {

        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null.");
        }
        if (member == null) {
            throw new IllegalArgumentException("Member cannot be null.");
        }
        if (loanDate == null) {
            throw new IllegalArgumentException("Loan date cannot be null.");
        }
        if (numberOfDays <= 0) {
            throw new IllegalArgumentException("Number of loan days must be positive.");
        }

        this.item = item;
        this.member = member;
        this.loanDate = loanDate;
        this.numberOfDays = numberOfDays;
    }

    public LibraryItem getItem() {
        return item;
    }

    public Member getMember() {
        return member;
    }

    public LocalDate getLoanDate() {
        return loanDate;
    }

    public int getNumberOfDays() {
        return numberOfDays;
    }

    @Override
    public String toString() {
        // Exact format requested in the task.
        return "\"" + member.getFullName() + "\" borrowed \"" +
                item.getTitle() + "\" for " + numberOfDays + " days";
    }
}
