
package assignment1;

public class LockerRoomTest {

    private static int passed = 0;

    public static void main(String[] args) {
        testAddLocker();
        testExactFit();
        testSmallestSuitableLocker();
        testTieUsesSmallerNumber();
        testDuplicateStudent();
        testNoSuitableLocker();
        testTakeLocker();
        testInvalidBagSize();
        testInvalidLockerSize();

        System.out.println("\nTests passed: " + passed + "/9");
    }

    private static void check(boolean condition, String testName) {
        if (!condition) {
            throw new AssertionError("FAILED: " + testName);
        }

        passed++;
        System.out.println("PASSED: " + testName);
    }

    private static void expectException(
            Class<? extends RuntimeException> expected,
            Runnable action,
            String testName) {

        try {
            action.run();
            throw new AssertionError("FAILED: " + testName);
        } catch (RuntimeException e) {
            if (!expected.isInstance(e)) {
                throw new AssertionError("Wrong exception: " + testName);
            }

            passed++;
            System.out.println("PASSED: " + testName);
        }
    }

    private static void testAddLocker() {
        LockerRoom room = new LockerRoom(2);
        room.addLocker(10);
        room.addLocker(20);

        check(room.getCount() == 2, "Add lockers");
    }

    private static void testExactFit() {
        LockerRoom room = new LockerRoom(1);
        room.addLocker(20);

        Locker locker = room.put(new Student("Aliya", 20));

        check(locker.getNumber() == 1, "Exact fit");
    }

    private static void testSmallestSuitableLocker() {
        LockerRoom room = new LockerRoom(3);
        room.addLocker(30);
        room.addLocker(20);
        room.addLocker(50);

        Locker locker = room.put(new Student("Dias", 15));

        check(locker.getNumber() == 2, "Smallest suitable locker");
    }

    private static void testTieUsesSmallerNumber() {
        LockerRoom room = new LockerRoom(2);
        room.addLocker(20);
        room.addLocker(20);

        Locker locker = room.put(new Student("Timur", 15));

        check(locker.getNumber() == 1, "Tie uses smaller locker number");
    }

    private static void testDuplicateStudent() {
        LockerRoom room = new LockerRoom(2);
        room.addLocker(20);
        room.addLocker(30);

        room.put(new Student("Aliya", 15));

        expectException(
                IllegalStateException.class,
                () -> room.put(new Student("Aliya", 10)),
                "Student cannot get two lockers"
        );
    }

    private static void testNoSuitableLocker() {
        LockerRoom room = new LockerRoom(2);
        room.addLocker(10);
        room.addLocker(20);

        expectException(
                IllegalStateException.class,
                () -> room.put(new Student("Erlan", 25)),
                "No suitable locker"
        );
    }

    private static void testTakeLocker() {
        LockerRoom room = new LockerRoom(1);
        room.addLocker(20);

        room.put(new Student("Aliya", 15));
        room.take("Aliya");

        check(room.findLocker("Aliya") == null, "Take locker");
    }

    private static void testInvalidBagSize() {
        expectException(
                IllegalArgumentException.class,
                () -> new Student("Bob", 0),
                "Invalid bag size"
        );
    }

    private static void testInvalidLockerSize() {
        LockerRoom room = new LockerRoom(1);

        expectException(
                IllegalArgumentException.class,
                () -> room.addLocker(101),
                "Invalid locker size"
        );
    }
}
