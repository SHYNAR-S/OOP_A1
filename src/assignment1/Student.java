
package assignment1;

public class Student {

    // Fields
    private String name;
    private int bagSize;

    // Constructor
    public Student(String name, int bagSize) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Student name cannot be empty");
        }

        this.name = name.trim();
        setBagSize(bagSize);
    }

    // Setters
    public void setBagSize(int bagSize) {
        if (bagSize < 1 || bagSize > 100) {
            throw new IllegalArgumentException("A bag must have 1-100 l");
        }

        this.bagSize = bagSize;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getBagSize() {
        return bagSize;
    }
}
