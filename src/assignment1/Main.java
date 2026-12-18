
package assignment1;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        LockerRoom room = new LockerRoom(6);

        // Create the initial six lockers
        int[] sizes = {10, 20, 20, 30, 50, 80};

        for (int size : sizes) {
            room.addLocker(size);
        }

        System.out.println("=== UNIVERSITY GYM LOCKER SYSTEM ===");
        System.out.println("Available commands:");
        System.out.println("put <name> <bagSize>");
        System.out.println("take <name>");
        System.out.println("where <name>");
        System.out.println("status");
        System.out.println("report");
        System.out.println("exit");

        while (true) {

            System.out.print("\n> ");

            String line = scanner.nextLine().trim();

            if (line.isEmpty()) {
                continue;
            }

            String[] words = line.split("\\s+");

            try {

                switch (words[0].toLowerCase()) {
                    case "task1":
                        runTask1();
                        break;

                    case "day":

                        runOwnDay();
                        break;

                    case "put":

                        if (words.length != 3) {
                            throw new IllegalArgumentException(
                                    "Usage: put <name> <bagSize>"
                            );
                        }

                        int bagSize;

                        try {
                            bagSize = Integer.parseInt(words[2]);
                        } catch (NumberFormatException e) {
                            throw new IllegalArgumentException(
                                    "Bag size must be a number"
                            );
                        }

                        Student student = new Student(words[1], bagSize);

                        Locker assignedLocker = room.put(student);

                        System.out.println(
                                student.getName()
                                        + " -> locker "
                                        + assignedLocker.getNumber()
                                        + " (" + assignedLocker.getSize() + " l)"
                        );

                        break;

                    case "take":

                        if (words.length != 2) {
                            throw new IllegalArgumentException(
                                    "Usage: take <name>"
                            );
                        }

                        Locker takenLocker = room.take(words[1]);

                        System.out.println(
                                words[1] + " took the bag from locker "
                                        + takenLocker.getNumber()
                        );

                        break;

                    case "where":

                        if (words.length != 2) {
                            throw new IllegalArgumentException(
                                    "Usage: where <name>"
                            );
                        }

                        Locker foundLocker = room.findLocker(words[1]);

                        if (foundLocker == null) {
                            throw new IllegalStateException(
                                    words[1] + " has no locker"
                            );
                        }

                        System.out.println(
                                words[1] + ": locker "
                                        + foundLocker.getNumber()
                        );

                        break;

                    case "status":

                        System.out.println(room.getReport());

                        break;

                    case "report":

                        System.out.println(room.getReport());

                        break;

                    case "exit":

                        System.out.println("Program terminated.");
                        scanner.close();
                        return;

                    default:

                        throw new IllegalArgumentException(
                                "Unknown command: " + words[0]
                        );
                }

            } catch (IllegalArgumentException | IllegalStateException e) {

                System.out.println("Error: " + e.getMessage());

            }
        }
    }

    private static void runOwnDay() {

        LockerRoom room = new LockerRoom(6);

        int[] sizes = {10, 20, 20, 30, 50, 80};

        for (int size : sizes) {
            room.addLocker(size);
        }

        int[] bagSizes = {15, 35, 10, 25, 5, 20};

        System.out.println("\n=== TASK 4: MY OWN DAY ===");
        System.out.println("Barcode: 261403");

        // Step 1: S1-S6 put their bags
        for (int i = 0; i < bagSizes.length; i++) {
            Student student = new Student("S" + (i + 1), bagSizes[i]);

            Locker locker = room.put(student);

            System.out.println(
                    student.getName() + " -> locker "
                            + locker.getNumber()
            );
        }

        // Step 2: S2 and S5 take their bags
        room.take("S2");
        System.out.println("S2 took the bag");

        room.take("S5");
        System.out.println("S5 took the bag");

        // Step 3: S7 and S8 put their bags
        Student s7 = new Student("S7", 40);
        Student s8 = new Student("S8", 15);

        System.out.println(
                "S7 -> locker " + room.put(s7).getNumber()
        );

        System.out.println(
                "S8 -> locker " + room.put(s8).getNumber()
        );

        // Step 4: Print the final report
        System.out.println("\n" + room.getReport());
    }


    private static void runTask1() {
        System.out.println("\n=== TASK 1: CREATING LOCKERS ===");

        LockerRoom room = new LockerRoom(6);

        int[] sizes = {10, 20, 20, 30, 50, 80};

        for (int size : sizes) {
            room.addLocker(size);
        }

        System.out.println(room.getReport());

        System.out.println("\nTesting invalid locker size:");

        try {
            room.addLocker(0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: a locker size must be 1-100");
        }
    }


}
