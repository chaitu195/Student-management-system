package com.chaitanya;

import com.chaitanya.model.Student;
import com.chaitanya.service.StudentService;

import java.util.List;
import java.util.Scanner;

public class App {

    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentService studentService = new StudentService();

    public static void main(String[] args) {

        boolean running = true;

        while (running) {

            displayMenu();

            int choice = readInt("Enter your choice: ");

            try {
                switch (choice) {
                    case 1 -> addStudent();
                    case 2 -> viewAllStudents();
                    case 3 -> searchStudent();
                    case 4 -> updateStudent();
                    case 5 -> deleteStudent();

                    case 6 -> {
                        running = false;
                        System.out.println(
                                "\nThank you for using Student Management System!");
                    }

                    default ->
                        System.out.println(
                                "Invalid choice! Please enter a number from 1 to 6.");
                }

            } catch (IllegalArgumentException e) {
                System.out.println(
                        "Validation error: " + e.getMessage());
            }
        }

        scanner.close();
    }

    private static void displayMenu() {

        System.out.println("\n================================");
        System.out.println("   STUDENT MANAGEMENT SYSTEM");
        System.out.println("================================");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
        System.out.println("================================");
    }

    private static void addStudent() {

        System.out.println("\n--- ADD STUDENT ---");

        String name = readString("Enter name: ");
        String email = readString("Enter email: ");
        String course = readString("Enter course: ");
        double marks = readDouble("Enter marks: ");

        boolean added = studentService.addStudent(
                name,
                email,
                course,
                marks);

        if (added) {
            System.out.println("Student added successfully!");
        } else {
            System.out.println("Failed to add student.");
        }
    }

    private static void viewAllStudents() {

        System.out.println("\n--- ALL STUDENTS ---");

        List<Student> students = studentService.getAllStudents();

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student student : students) {
            System.out.println(student);
        }
    }

    private static void searchStudent() {

        System.out.println("\n--- SEARCH STUDENT ---");

        int id = readInt("Enter student ID: ");

        Student student = studentService.getStudentById(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("Student found:");
        System.out.println(student);
    }

    private static void updateStudent() {

        System.out.println("\n--- UPDATE STUDENT ---");

        int id = readInt("Enter student ID: ");

        Student existingStudent = studentService.getStudentById(id);

        if (existingStudent == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("Current details:");
        System.out.println(existingStudent);

        String name = readString("Enter new name: ");
        String email = readString("Enter new email: ");
        String course = readString("Enter new course: ");
        double marks = readDouble("Enter new marks: ");

        boolean updated = studentService.updateStudent(
                id,
                name,
                email,
                course,
                marks);

        if (updated) {
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Failed to update student.");
        }
    }

    private static void deleteStudent() {

        System.out.println("\n--- DELETE STUDENT ---");

        int id = readInt("Enter student ID: ");

        Student student = studentService.getStudentById(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("Student to delete:");
        System.out.println(student);

        String confirmation = readString("Are you sure you want to delete? (yes/no): ");

        if (!confirmation.equalsIgnoreCase("yes")) {
            System.out.println("Delete cancelled.");
            return;
        }

        boolean deleted = studentService.deleteStudent(id);

        if (deleted) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Failed to delete student.");
        }
    }

    private static String readString(String message) {

        System.out.print(message);
        return scanner.nextLine().trim();
    }

    private static int readInt(String message) {

        while (true) {

            System.out.print(message);
            String input = scanner.nextLine().trim();

            try {
                return Integer.parseInt(input);

            } catch (NumberFormatException e) {
                System.out.println(
                        "Invalid input! Please enter a valid integer.");
            }
        }
    }

    private static double readDouble(String message) {

        while (true) {

            System.out.print(message);
            String input = scanner.nextLine().trim();

            try {
                return Double.parseDouble(input);

            } catch (NumberFormatException e) {
                System.out.println(
                        "Invalid input! Please enter a valid number.");
            }
        }
    }
}