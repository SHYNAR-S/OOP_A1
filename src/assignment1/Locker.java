
package assignment1;

public class Locker {

    // Fields
    private int number;
    private int size;
    private Student owner;

    // Constructor
    public Locker(int number, int size) {
        if (number < 1) {
            throw new IllegalArgumentException("Locker number must be positive");
        }

        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("A locker size must be 1-100");
        }

        this.number = number;
        this.size = size;
        this.owner = null;
    }

    // Check whether the locker is free
    public boolean isFree() {
        return owner == null;
    }

    // Put a student's bag into the locker
    public boolean put(Student student) {
        if (student == null || !isFree()) {
            return false;
        }

        if (student.getBagSize() > size) {
            return false;
        }

        owner = student;
        return true;
    }

    // Take the bag from the locker
    public Student take() {
        if (isFree()) {
            return null;
        }

        Student student = owner;
        owner = null;

        return student;
    }

    // Calculate empty space
    public int getEmptySpace() {
        if (isFree()) {
            return size;
        }

        return size - owner.getBagSize();
    }

    // Getters
    public int getNumber() {
        return number;
    }

    public int getSize() {
        return size;
    }

    public Student getOwner() {
        return owner;
    }
}
