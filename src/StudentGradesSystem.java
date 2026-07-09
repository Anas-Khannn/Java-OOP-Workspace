import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.Scanner;

// Student class representing a student with multiple grades
class Student implements Comparable<Student> {
    private String name;
    private int rollNo;
    private LinkedList<Integer> grades;   // LinkedList to store grades

    // Constructor
    public Student(String name, int rollNo) {
        this.name   = name;
        this.rollNo = rollNo;
        this.grades = new LinkedList<>();
    }

    // Getters
    public String getName()             { return name; }
    public int getRollNo()              { return rollNo; }
    public LinkedList<Integer> getGrades() { return grades; }

    // ── Calculate average of all grades ──────────────────────────────────────
    public double calculateAverage() {
        if (grades.isEmpty()) return 0.0;
        int sum = 0;
        for (int g : grades) sum += g;
        return (double) sum / grades.size();
    }

    // ── Add a single grade ────────────────────────────────────────────────────
    public void addGrade(int grade) {
        grades.add(grade);
    }

    // ── Update grade at a specific index ─────────────────────────────────────
    public void updateGrade(int index, int newGrade) {
        if (index >= 0 && index < grades.size()) {
            grades.set(index, newGrade);
        } else {
            System.out.println("[!] Invalid grade index.");
        }
    }

    // ── CompareTo for natural sorting by average (descending) ─────────────────
    @Override
    public int compareTo(Student other) {
        return Double.compare(other.calculateAverage(), this.calculateAverage());
    }

    @Override
    public String toString() {
        return String.format("Roll: %03d | %-15s | Grades: %-25s | Avg: %.2f",
                rollNo, name, grades.toString(), calculateAverage());
    }
}

// Main Student Grades System class
public class StudentGradesSystem {

    private LinkedList<Student> students = new LinkedList<>();
    private Scanner scanner = new Scanner(System.in);

    // ── Helper: Find student by roll number ──────────────────────────────────
    private Student findStudentByRoll(int roll) {
        for (Student s : students) {
            if (s.getRollNo() == roll) return s;
        }
        return null;
    }

    // ── Method: Add a new student with grades ────────────────────────────────
    public void addStudent() {
        System.out.print("\nEnter student name    : ");
        String name = scanner.nextLine().trim();

        System.out.print("Enter roll number     : ");
        int roll = Integer.parseInt(scanner.nextLine().trim());

        if (findStudentByRoll(roll) != null) {
            System.out.println("[!] Student with Roll No. " + roll + " already exists.");
            return;
        }

        Student student = new Student(name, roll);

        System.out.print("How many grades to enter? ");
        int count = Integer.parseInt(scanner.nextLine().trim());

        for (int i = 1; i <= count; i++) {
            System.out.print("  Grade " + i + " (0-100): ");
            int grade = Integer.parseInt(scanner.nextLine().trim());
            student.addGrade(grade);
        }

        students.add(student);
        System.out.println("[✓] Student '" + name + "' added successfully.");
    }

    // ── Method: Update a specific grade of a student ─────────────────────────
    public void updateGrade() {
        System.out.print("\nEnter roll number of student: ");
        int roll = Integer.parseInt(scanner.nextLine().trim());
        Student student = findStudentByRoll(roll);

        if (student == null) {
            System.out.println("[!] Student not found.");
            return;
        }

        System.out.println("Current grades: " + student.getGrades());
        System.out.print("Enter grade index to update (0-based): ");
        int index = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Enter new grade value: ");
        int newGrade = Integer.parseInt(scanner.nextLine().trim());

        student.updateGrade(index, newGrade);
        System.out.println("[✓] Grade updated successfully.");
    }

    // ── Method: Remove a student ─────────────────────────────────────────────
    public void removeStudent() {
        System.out.print("\nEnter roll number of student to remove: ");
        int roll = Integer.parseInt(scanner.nextLine().trim());
        Student student = findStudentByRoll(roll);

        if (student == null) {
            System.out.println("[!] Student not found.");
            return;
        }

        students.remove(student);
        System.out.println("[✓] Student '" + student.getName() + "' removed.");
    }

    // ── Method: Display average of a student ─────────────────────────────────
    public void calculateAverage() {
        System.out.print("\nEnter roll number: ");
        int roll = Integer.parseInt(scanner.nextLine().trim());
        Student student = findStudentByRoll(roll);

        if (student == null) {
            System.out.println("[!] Student not found.");
            return;
        }

        System.out.printf("[Result] %s's average grade: %.2f%n",
                student.getName(), student.calculateAverage());
    }

    // ── Method: Sort and display all students by average ─────────────────────
    public void sortStudentsByAverage() {
        if (students.isEmpty()) {
            System.out.println("\n[!] No students available.");
            return;
        }
        Collections.sort(students);   // Uses Student's compareTo (descending avg)
        System.out.println("\n===== Students Sorted by Average (High to Low) =====");
        System.out.println(String.format("%-5s | %-15s | %-25s | %s",
                "Roll", "Name", "Grades", "Average"));
        System.out.println("-".repeat(65));
        for (Student s : students) {
            System.out.println(s);
        }
    }

    // ── Method: Display all students ─────────────────────────────────────────
    public void displayAll() {
        if (students.isEmpty()) {
            System.out.println("\n[!] No students in the system.");
            return;
        }
        System.out.println("\n===== All Students =====");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    // ── Menu-Driven Main Loop ─────────────────────────────────────────────────
    public void run() {
        int choice;
        do {
            System.out.println("\n╔══════════════════════════════════════╗");
            System.out.println("║       STUDENT GRADES SYSTEM          ║");
            System.out.println("╠══════════════════════════════════════╣");
            System.out.println("║  1. Add Student                      ║");
            System.out.println("║  2. Update Grade                     ║");
            System.out.println("║  3. Remove Student                   ║");
            System.out.println("║  4. Calculate Student Average        ║");
            System.out.println("║  5. Sort Students by Average         ║");
            System.out.println("║  6. Display All Students             ║");
            System.out.println("║  0. Exit                             ║");
            System.out.println("╚══════════════════════════════════════╝");
            System.out.print("Enter your choice: ");

            choice = Integer.parseInt(scanner.nextLine().trim());

            switch (choice) {
                case 1: addStudent();          break;
                case 2: updateGrade();         break;
                case 3: removeStudent();       break;
                case 4: calculateAverage();    break;
                case 5: sortStudentsByAverage(); break;
                case 6: displayAll();          break;
                case 0: System.out.println("Exiting... Goodbye!"); break;
                default: System.out.println("[!] Invalid choice. Try again.");
            }
        } while (choice != 0);
    }

    // ── Entry Point ───────────────────────────────────────────────────────────
    public static void main(String[] args) {
        new StudentGradesSystem().run();
    }
}
