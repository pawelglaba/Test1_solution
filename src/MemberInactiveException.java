public class MemberInactiveException extends Exception {

    // Custom exception used when an inactive member
    // tries to borrow an item.
    public MemberInactiveException(String message) {
        super(message);
    }
}