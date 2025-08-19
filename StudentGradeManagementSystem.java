import java.util.ArrayList;
import java.util.Collections;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Represents a single student with their name and a list of grades.
 */
class Student {
    private String name;
    private ArrayList<Integer> grades; // Stores grades as a list of integers

    public Student(String name) {
        this.name = name;
        this.grades = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public void addGrade(int grade) {
        grades.add(grade);
    }

    public double getAverageGrade() {
        if (grades.isEmpty()) return 0.0;
        double sum = 0;
        for (int grade : grades) sum += grade;
        return sum / grades.size();
    }

    public int getHighestGrade() {
        if (grades.isEmpty()) return 0;
        return Collections.max(grades);
    }

    public int getLowestGrade() {
        if (grades.isEmpty()) return 0;
        return Collections.min(grades);
    }
}

/**
 * Main system class that manages students and grades.
 */
public class StudentGradeManagementSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();

        System.out.println("=== Student Grade Management System ===");
        
        while (true) {
            System.out.println("\n1. Add Student");
            System.out.println("2. Add Grade");
            System.out.println("3. Show Student Report");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            int choice;
            try {
                choice = sc.nextInt();
                sc.nextLine(); // consume newline
            } catch (InputMismatchException e) {
                System.out.println("Invalid input! Please enter a number.");
                sc.nextLine();
                continue;
            }

            switch (choice) {
                case 1:
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();
                    students.add(new Student(name));
                    System.out.println("Student added successfully.");
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No students available. Add a student first.");
                        break;
                    }
                    System.out.print("Enter student name: ");
                    String sName = sc.nextLine();
                    Student found = null;
                    for (Student s : students) {
                        if (s.getName().equalsIgnoreCase(sName)) {
                            found = s;
                            break;
                        }
                    }
                    if (found == null) {
                        System.out.println("Student not found.");
                        break;
                    }
                    System.out.print("Enter grade: ");
                    try {
                        int grade = sc.nextInt();
                        found.addGrade(grade);
                        System.out.println("Grade added successfully.");
                    } catch (InputMismatchException e) {
                        System.out.println("Invalid grade input!");
                        sc.nextLine();
                    }
                    break;

                case 3:
                    if (students.isEmpty()) {
                        System.out.println("No students available.");
                        break;
                    }
                    for (Student s : students) {
                        System.out.println("\nStudent: " + s.getName());
                        System.out.println("Average Grade: " + s.getAverageGrade());
                        System.out.println("Highest Grade: " + s.getHighestGrade());
                        System.out.println("Lowest Grade: " + s.getLowestGrade());
                    }
                    break;

                case 4:
                    System.out.println("Exiting system...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}