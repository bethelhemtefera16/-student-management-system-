/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.studentmanagementsystemjava.java;

import java.util.ArrayList;
import java.util.Scanner;
import java.io.*; // For File I/O classes

// Student class to represent each student
class Student {
    private int id;
    private String name;
    private int age;
    private String grade;

    public Student(int id, String name, int age, String grade) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.grade = grade;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getGrade() { return grade; }

    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setGrade(String grade) { this.grade = grade; }

    public void displayInfo() {
        System.out.printf("| %-4d | %-15s | %-4d | %-6s |\n", id, name, age, grade);
    }

    public String toFileString() {
        return id + "," + name + "," + age + "," + grade;
    }

    public static Student fromFileString(String line) {
        String[] parts = line.split(",");
        int id = Integer.parseInt(parts[0]);
        String name = parts[1];
        int age = Integer.parseInt(parts[2]);
        String grade = parts[3];
        return new Student(id, name, age, grade);
    }
}

// Main class for the Student Management System
public class StudentManagementSystemJavaJava{
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);  // ✅ Scanner for user input
    static final String FILE_NAME = "students.txt";

    public static void main(String[] args) {
        loadStudentsFromFile();

        int choice;
        do {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            while (!scanner.hasNextInt()) {
                System.out.print("Please enter a valid number: ");
                scanner.next(); // clear wrong input
            }
            choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewStudents();
                case 3 -> updateStudent();
                case 4 -> deleteStudent();
                case 5 -> System.out.println("Exiting program. Goodbye!");
                default -> System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 5);
    }

    public static void addStudent() {
        System.out.print("Enter student ID: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter student Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter student Age: ");
        int age = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter student Grade: ");
        String grade = scanner.nextLine();

        students.add(new Student(id, name, age, grade));
        saveStudentsToFile();
        System.out.println("✅ Student added successfully!");
    }

    public static void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("⚠ No students to display.");
            return;
        }

        System.out.println("\n--- List of Students ---");
        System.out.printf("| %-4s | %-15s | %-4s | %-6s |\n", "ID", "Name", "Age", "Grade");
        System.out.println("----------------------------------------");
        for (Student s : students) {
            s.displayInfo();
        }
    }

    public static void updateStudent() {
        System.out.print("Enter student ID to update: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        for (Student s : students) {
            if (s.getId() == id) {
                System.out.print("Enter new Name: ");
                s.setName(scanner.nextLine());

                System.out.print("Enter new Age: ");
                s.setAge(scanner.nextInt());
                scanner.nextLine();

                System.out.print("Enter new Grade: ");
                s.setGrade(scanner.nextLine());

                saveStudentsToFile();
                System.out.println("✅ Student updated successfully!");
                return;
            }
        }
        System.out.println("❌ Student with ID " + id + " not found.");
    }

    public static void deleteStudent() {
        System.out.print("Enter student ID to delete: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        boolean removed = students.removeIf(s -> s.getId() == id);
        if (removed) {
            saveStudentsToFile();
            System.out.println("✅ Student deleted successfully!");
        } else {
            System.out.println("❌ Student with ID " + id + " not found.");
        }
    }

    public static void saveStudentsToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Student s : students) {
                writer.write(s.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error saving students: " + e.getMessage());
        }
    }

    public static void loadStudentsFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                students.add(Student.fromFileString(line));
            }
        } catch (FileNotFoundException e) {
            // No file yet, that's okay.
        } catch (IOException e) {
            System.out.println("Error loading students: " + e.getMessage());
        }
    }
}
