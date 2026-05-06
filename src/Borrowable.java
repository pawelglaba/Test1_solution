public interface Borrowable {

    // This method should only answer one question:
    // "Is this item available right now?"
    // It should NOT print anything.
    // It should NOT take a Member as an argument,
    // because availability belongs to the item, not to the user.
    boolean isAvailable();
}
