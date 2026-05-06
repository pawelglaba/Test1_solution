
import java.util.Objects;
import java.util.UUID;

public class Member {

    private final UUID id;
    private final String fullName;
    private final int age;
    private final boolean active;

    // This field stores how many items this member has borrowed in total.
    // It is useful for statistics.
    private int borrowedItemsCount;

    public Member(String fullName, int age, boolean active) {

        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException("Full name cannot be null or blank.");
        }
        if (age <= 0) {
            throw new IllegalArgumentException("Age must be positive.");
        }

        this.id = UUID.randomUUID();
        this.fullName = fullName;
        this.age = age;
        this.active = active;
        this.borrowedItemsCount = 0;
    }

    public UUID getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public int getAge() {
        return age;
    }

    public boolean isActive() {
        return active;
    }

    public int getBorrowedItemsCount() {
        return borrowedItemsCount;
    }

    public void incrementBorrowedItemsCount() {
        borrowedItemsCount++;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Member member)) return false;
        return Objects.equals(id, member.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Member{" +
                "id=" + id +
                ", fullName='" + fullName + '\'' +
                ", age=" + age +
                ", active=" + active +
                ", borrowedItemsCount=" + borrowedItemsCount +
                '}';
    }
}