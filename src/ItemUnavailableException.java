public class ItemUnavailableException extends Exception {

    // Custom exception used when someone tries to borrow
    // an item that is currently unavailable.
    public ItemUnavailableException(String message) {
        super(message);
    }
}