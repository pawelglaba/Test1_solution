import java.time.LocalDate;

public class Tester {

    public static void main(String[] args) {
        Library library = new Library();

        // ----- Create at least 5 library items -----
        LibraryItem book1 = new Book("Effective Java", 2018, 416, "Joshua Bloch");
        LibraryItem book2 = new Book("Clean Code", 2008, 464, "Robert C. Martin");
        LibraryItem magazine1 = new Magazine("Science Monthly", 2025, 60, 4);
        LibraryItem magazine2 = new Magazine("Tech Review", 2026, 52, 8);
        LibraryItem comic1 = new ComicBook("Batman: Year One", 1987, 144, "David Mazzucchelli");

        // Register items in the system.
        library.registerItem(book1);
        library.registerItem(book2);
        library.registerItem(magazine1);
        library.registerItem(magazine2);
        library.registerItem(comic1);

        // ----- Create at least 3 members -----
        Member member1 = new Member("Alice Johnson", 22, true);
        Member member2 = new Member("Bob Smith", 31, true);
        Member member3 = new Member("Charlie Brown", 19, false);

        // Register members in the system.
        library.registerMember(member1);
        library.registerMember(member2);
        library.registerMember(member3);

        System.out.println("=== SUCCESSFUL LOANS ===");

        try {
            // Three successful loans required by the task.
            library.addLoan(book1, member1, LocalDate.of(2026, 4, 22), 7);
            library.addLoan(magazine1, member1, LocalDate.of(2026, 4, 22), 10);
            library.addLoan(comic1, member2, LocalDate.of(2026, 4, 23), 14);
        } catch (Exception e) {
            // This block should normally not execute here.
            // It is left here only for safety.
            System.out.println("Unexpected exception: " + e.getMessage());
        }

        System.out.println("=== EXCEPTION CASES ===");

        try {
            // Case 1: inactive member tries to borrow an item.
            library.addLoan(book2, member3, LocalDate.of(2026, 4, 24), 5);
        } catch (MemberInactiveException | ItemUnavailableException | ItemAlreadyLoanedException e) {
            System.out.println("Caught exception: " + e.getMessage());
        }

        try {
            // Case 2: borrowing the same item again before return.
            library.addLoan(book1, member2, LocalDate.of(2026, 4, 25), 3);
        } catch (MemberInactiveException | ItemUnavailableException | ItemAlreadyLoanedException e) {
            System.out.println("Caught exception: " + e.getMessage());
        }

        System.out.println("=== RETURN ITEM ===");
        library.returnItem(book1);

        System.out.println("=== MEMBER STATISTICS ===");
        library.printMemberStatistics();

        System.out.println("=== EXAMPLE OBJECT OUTPUT ===");
        System.out.println(book1);
        System.out.println(magazine1);
        System.out.println(comic1);
        System.out.println(member1);
        System.out.println(library);
    }
}