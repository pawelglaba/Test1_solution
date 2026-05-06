import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Library {

    private final List<LibraryItem> items;
    private final List<Member> members;
    private final List<Loan> activeLoans;

    public Library() {
        this.items = new ArrayList<>();
        this.members = new ArrayList<>();
        this.activeLoans = new ArrayList<>();
    }

    public void registerItem(LibraryItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null.");
        }

        items.add(item);
    }

    public void registerMember(Member member) {
        if (member == null) {
            throw new IllegalArgumentException("Member cannot be null.");
        }

        members.add(member);
    }

    public void addLoan(LibraryItem item, Member member, LocalDate loanDate, int numberOfDays)
            throws ItemUnavailableException, MemberInactiveException, ItemAlreadyLoanedException {

        // Library manages the system, so all important checks belong here.

        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null.");
        }

        if (member == null) {
            throw new IllegalArgumentException("Member cannot be null.");
        }

        // A good system should not allow operations on objects
        // that were never registered.
        if (!items.contains(item)) {
            throw new IllegalArgumentException("Item is not registered in the library.");
        }

        if (!members.contains(member)) {
            throw new IllegalArgumentException("Member is not registered in the library.");
        }

        // First: check whether the same item is already on the active loans list.
        // This directly satisfies the task requirement for ItemAlreadyLoanedException.
        for (Loan loan : activeLoans) {
            if (loan.getItem().equals(item)) {
                throw new ItemAlreadyLoanedException(
                        "Item \"" + item.getTitle() + "\" is already loaned."
                );
            }
        }

        // Second: inactive member cannot borrow anything.
        if (!member.isActive()) {
            throw new MemberInactiveException(
                    "Member \"" + member.getFullName() + "\" is inactive."
            );
        }

        // Third: item must be available.
        // In this small project this state should be consistent with activeLoans,
        // but it is still good practice to keep this check.
        if (!item.isAvailable()) {
            throw new ItemUnavailableException(
                    "Item \"" + item.getTitle() + "\" is unavailable."
            );
        }

        Loan newLoan = new Loan(item, member, loanDate, numberOfDays);
        activeLoans.add(newLoan);

        // Update item state.
        item.setAvailable(false);

        // Update statistics.
        member.incrementBorrowedItemsCount();

        // The task explicitly says to print all borrowed items after adding a new loan.
        printBorrowedItemsSummary();
    }

    public void returnItem(LibraryItem item) {
        if (item == null) {
            throw new IllegalArgumentException("Item cannot be null.");
        }

        Loan loanToRemove = null;

        // We search for the matching active loan.
        for (Loan loan : activeLoans) {
            if (loan.getItem().equals(item)) {
                loanToRemove = loan;
                break;
            }
        }

        if (loanToRemove != null) {
            activeLoans.remove(loanToRemove);
            item.setAvailable(true);
            System.out.println("Item returned: " + item.getTitle());
        } else {
            System.out.println("Item is not currently loaned: " + item.getTitle());
        }
    }

    public void printBorrowedItemsSummary() {
        System.out.println("Borrowed items summary:");

        for (Loan loan : activeLoans) {
            System.out.println(
                    loan.getItem().getTitle() + ", " +
                            loan.getMember().getFullName() + ", " +
                            loan.getLoanDate() + ", " +
                            loan.getNumberOfDays()
            );
        }

        System.out.println();
    }

    public void printMemberStatistics() {
        System.out.println("Member statistics:");

        // Members are sorted by total number of borrowed items, descending.
        members.stream()
                .sorted(Comparator.comparingInt(Member::getBorrowedItemsCount).reversed())
                .forEach(member ->
                        System.out.println(member.getFullName() + ", " + member.getBorrowedItemsCount()));

        System.out.println();
    }

    @Override
    public String toString() {
        return "Library{" +
                "items=" + items.size() +
                ", members=" + members.size() +
                ", activeLoans=" + activeLoans.size() +
                '}';
    }
}