
# Locker Room Management System

## Project Description
This project is a Java console application developed for Assignment 1: Classes and Objects.

The program manages gym lockers and assigns them to students according to their bag sizes. Each student can have only one locker, and the system always selects the smallest available locker that can fit the student's bag.

## Features
- Create lockers with different sizes.
- Assign lockers to students automatically.
- Select the smallest suitable available locker.
- Prevent students from receiving multiple lockers.
- Release lockers when students take their bags.
- Find a student's locker.
- Generate locker occupancy and volume reports.
- Validate incorrect input.
- Run a predefined scenario using a personal barcode.

## Project Structure
- `Student.java` – stores student information.
- `Locker.java` – represents an individual locker.
- `LockerRoom.java` – manages all lockers and assignments.
- `Main.java` – console application and user interaction.
- `LockerRoomTest.java` – automated tests.

## Technologies
- Java
- Object-Oriented Programming
- IntelliJ IDEA
- Git and GitHub

## How to Run
1. Open the project in IntelliJ IDEA.
2. Run `Main.java`.
3. Enter commands in the console.

## Available Commands
- `put name size` – assign a locker.
- `take name` – release a locker.
- `where name` – find a student's locker.
- `status` – display locker information.
- `report` – generate a report.
- `day` – run the personal barcode scenario.
- `task1` – demonstrate locker creation and validation.
- `exit` – close the program.

## Testing
The project includes 9 automated tests covering normal operations, edge cases, and invalid input.

**Test result: 9/9 passed.**

## Author
Assignment 1 – Classes and Objects.
Satybay Shynar - IT-2612 - 261403