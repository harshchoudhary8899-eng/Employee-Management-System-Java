package com.studentmanagement;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentDAO studentDAO = new StudentDAO();

    public static void main(String[] args) {
        System.out.println("==================================");
        System.out.println("     STUDENT MANAGEMENT SYSTEM");
        System.out.println("==================================");

        boolean running = true;
        while (running) {
            showMenu();
            int choice = readInt("Enter your choice: ");

            try {
                switch (choice) {
                    case 1 -> addStudent();
                    case 2 -> viewAllStudents();
                    case 3 -> searchStudent();
                    case 4 -> updateStudent();
                    case 5 -> deleteStudent();
                    case 0 -> {
                        running = false;
                        System.out.println("Thank you for using the system.");
                    }
                    default -> System.out.println("Invalid choice. Please try again.");
                }
            } catch (SQLException e) {
                System.out.println("Database operation failed: " + e.getMessage());
                System.out.println("Check your MySQL service and DBConnection settings.");
            }
        }
        scanner.close();
    }

    private static void showMenu() {
        System.out.println("\n1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by ID");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("0. Exit");
    }

    private static void addStudent() throws SQLException {
        String name = readRequired("Name: ");
        String email = readEmail();
        String course = readRequired("Course: ");
        double marks = readMarks();

        if (studentDAO.addStudent(new Student(name, email, course, marks))) {
            System.out.println("Student added successfully.");
        }
    }

    private static void viewAllStudents() throws SQLException {
        List<Student> students = studentDAO.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        students.forEach(System.out::println);
    }

    private static void searchStudent() throws SQLException {
        int id = readInt("Enter student ID: ");
        Student student = studentDAO.findStudentById(id);
        System.out.println(student == null ? "Student not found." : student);
    }

    private static void updateStudent() throws SQLException {
        int id = readInt("Enter student ID to update: ");
        if (studentDAO.findStudentById(id) == null) {
            System.out.println("Student not found.");
            return;
        }

        String name = readRequired("New name: ");
        String email = readEmail();
        String course = readRequired("New course: ");
        double marks = readMarks();

        boolean updated = studentDAO.updateStudent(
                new Student(id, name, email, course, marks));
        System.out.println(updated ? "Student updated successfully." : "Update failed.");
    }

    private static void deleteStudent() throws SQLException {
        int id = readInt("Enter student ID to delete: ");
        boolean deleted = studentDAO.deleteStudent(id);
        System.out.println(deleted ? "Student deleted successfully." : "Student not found.");
    }

    private static String readRequired(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) return value;
            System.out.println("This field cannot be empty.");
        }
    }

    private static String readEmail() {
        while (true) {
            String email = readRequired("Email: ");
            if (email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) return email;
            System.out.println("Please enter a valid email address.");
        }
    }

    private static double readMarks() {
        while (true) {
            System.out.print("Marks (0-100): ");
            try {
                double marks = Double.parseDouble(scanner.nextLine().trim());
                if (marks >= 0 && marks <= 100) return marks;
            } catch (NumberFormatException ignored) {
                // Ask again when input is not numeric.
            }
            System.out.println("Enter a numeric mark between 0 and 100.");
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid whole number.");
            }
        }
    }
}
