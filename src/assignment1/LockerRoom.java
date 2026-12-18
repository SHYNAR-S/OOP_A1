
package assignment1;

public class LockerRoom {

    // Fields
    private Locker[] lockers;
    private int count;

    // Constructor
    public LockerRoom(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException(
                    "Capacity must be positive"
            );
        }

        lockers = new Locker[capacity];
        count = 0;
    }

    // Add a new locker
    public void addLocker(int size) {
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException(
                    "A locker size must be 1-100"
            );
        }

        if (count >= lockers.length) {
            throw new IllegalStateException("Locker room is full");
        }

        lockers[count] = new Locker(count + 1, size);
        count++;
    }

    // Find a student's locker
    public Locker findLocker(String name) {
        for (int i = 0; i < count; i++) {
            Student owner = lockers[i].getOwner();

            if (owner != null && owner.getName().equals(name)) {
                return lockers[i];
            }
        }

        return null;
    }

    // Put a student's bag into the smallest suitable locker
    public Locker put(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }

        if (findLocker(student.getName()) != null) {
            throw new IllegalStateException(
                    student.getName() + " already has a locker"
            );
        }

        Locker bestLocker = null;

        for (int i = 0; i < count; i++) {
            Locker current = lockers[i];

            if (current.isFree()
                    && current.getSize() >= student.getBagSize()) {

                if (bestLocker == null
                        || current.getSize() < bestLocker.getSize()
                        || (current.getSize() == bestLocker.getSize()
                        && current.getNumber() < bestLocker.getNumber())) {

                    bestLocker = current;
                }
            }
        }

        if (bestLocker == null) {
            throw new IllegalStateException(
                    "No free locker for " + student.getName()
            );
        }

        bestLocker.put(student);
        return bestLocker;
    }

    // Take a bag from a locker
    public Locker take(String name) {
        Locker locker = findLocker(name);

        if (locker == null) {
            throw new IllegalStateException(
                    name + " has no locker"
            );
        }

        locker.take();
        return locker;
    }

    // Get a locker by its index
    public Locker getLocker(int index) {
        if (index < 0 || index >= count) {
            throw new IndexOutOfBoundsException("Invalid locker index");
        }

        return lockers[index];
    }

    // Get the number of lockers
    public int getCount() {
        return count;
    }

    // Generate the final report
    public String getReport() {
        StringBuilder report = new StringBuilder();

        int occupied = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int bagsVolume = 0;
        int emptyVolume = 0;

        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];

            report.append("Locker ")
                    .append(locker.getNumber())
                    .append(" (")
                    .append(locker.getSize())
                    .append(" l): ");

            if (locker.isFree()) {
                report.append("free\n");
                freeVolume += locker.getSize();
            } else {
                Student student = locker.getOwner();

                report.append(student.getName())
                        .append(", bag ")
                        .append(student.getBagSize())
                        .append(" l, empty ")
                        .append(locker.getEmptySpace())
                        .append(" l\n");

                occupied++;
                occupiedVolume += locker.getSize();
                bagsVolume += student.getBagSize();
                emptyVolume += locker.getEmptySpace();
            }
        }

        report.append("Occupied lockers: ")
                .append(occupied)
                .append(" of ")
                .append(count)
                .append("\n");

        report.append("Free volume: ")
                .append(freeVolume)
                .append(" l\n");

        report.append("Occupied volume: ")
                .append(occupiedVolume)
                .append(" l (bags ")
                .append(bagsVolume)
                .append(" l, empty ")
                .append(emptyVolume)
                .append(" l)");

        return report.toString();
    }
}
