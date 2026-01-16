package com.student.ui;

import com.student.model.Student;
import com.student.service.StudentService;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class ConsoleUI {
    private final StudentService studentService;
    private final Scanner scanner;

    public ConsoleUI() {
        this.studentService = new StudentService();
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        while (true) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            try {
                switch (choice) {
                    case 1:
                        addStudent();
                        break;
                    case 2:
                        viewAllStudents();
                        break;
                    case 3:
                        searchStudent();
                        break;
                    case 4:
                        updateStudent();
                        break;
                    case 5:
                        deleteStudent();
                        break;
                    case 6:
                        System.out.println("Exiting... Goodbye!");
                        return;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
            } catch (IOException e) {
                System.err.println("Error: " + e.getMessage());
            }
            System.out.println(); // Empty line for readability
        }
    }

    private void printMenu() {
        System.out.println("=== Smart Student Management System ===");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
    }

    private void addStudent() throws IOException {
        System.out.println("\n-- Add New Student --");
        System.out.print("Enter ID: ");
        String id = scanner.nextLine();
        
        // Check if ID exists (optional simple validation)
        if (studentService.getStudentById(id) != null) {
            System.out.println("Student with this ID already exists.");
            return;
        }

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        int age = readInt("Enter Age: ");

        System.out.print("Enter Course: ");
        String course = scanner.nextLine();

        double grade = readDouble("Enter Grade: ");

        Student student = new Student(id, name, age, course, grade);
        studentService.addStudent(student);
        System.out.println("Student added successfully!");
    }

    private void viewAllStudents() throws IOException {
        System.out.println("\n-- All Students --");
        List<Student> students = studentService.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
        } else {
            for (Student s : students) {
                System.out.println(s);
            }
        }
    }

    private void searchStudent() throws IOException {
        System.out.println("\n-- Search Student --");
        System.out.print("Enter Student ID to search: ");
        String id = scanner.nextLine();
        Student student = studentService.getStudentById(id);
        if (student != null) {
            System.out.println("Student found: " + student);
        } else {
            System.out.println("Student not found.");
        }
    }

    private void updateStudent() throws IOException {
        System.out.println("\n-- Update Student --");
        System.out.print("Enter Student ID to update: ");
        String id = scanner.nextLine();
        Student existingStudent = studentService.getStudentById(id);

        if (existingStudent == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("Updating details for: " + existingStudent);
        System.out.println("Press Enter to keep current value.");

        System.out.print("New Name (" + existingStudent.getName() + "): ");
        String name = scanner.nextLine();
        if (name.isEmpty()) name = existingStudent.getName();

        System.out.print("New Age (" + existingStudent.getAge() + "): ");
        String ageStr = scanner.nextLine();
        int age;
        if (ageStr.isEmpty()) {
            age = existingStudent.getAge();
        } else {
            try {
                age = Integer.parseInt(ageStr);
            } catch (NumberFormatException e) {
                System.out.println("Invalid age format. Keeping old value.");
                age = existingStudent.getAge();
            }
        }

        System.out.print("New Course (" + existingStudent.getCourse() + "): ");
        String course = scanner.nextLine();
        if (course.isEmpty()) course = existingStudent.getCourse();

        System.out.print("New Grade (" + existingStudent.getGrade() + "): ");
        String gradeStr = scanner.nextLine();
        double grade;
        if (gradeStr.isEmpty()) {
            grade = existingStudent.getGrade();
        } else {
             try {
                grade = Double.parseDouble(gradeStr);
            } catch (NumberFormatException e) {
                System.out.println("Invalid grade format. Keeping old value.");
                grade = existingStudent.getGrade();
            }
        }

        Student updatedStudent = new Student(id, name, age, course, grade);
        boolean success = studentService.updateStudent(updatedStudent);
        if (success) {
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Failed to update student.");
        }
    }

    private void deleteStudent() throws IOException {
        System.out.println("\n-- Delete Student --");
        System.out.print("Enter Student ID to delete: ");
        String id = scanner.nextLine();
        boolean success = studentService.deleteStudent(id);
        if (success) {
            System.out.println("Student deleted successfully.");
        } else {
            System.out.println("Student not found or deletion failed.");
        }
    }
    
    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid integer number.");
            }
        }
    }

    private double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number (e.g. 85.5).");
            }
        }
    }
}
