import java.util.ArrayList;
import java.util.Scanner;

// ============================================================
//  Base Class: Person
// ============================================================
class Person {
    protected String name;
    protected int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() { return name; }
    public int getAge() { return age; }
}

// ============================================================
//  Subclass: Student  (extends Person)
// ============================================================
class StudentData extends Person {

    private String studentID;
    private String course;
    private double gpa;

    private static int totalStudents = 0;

    public StudentData(String name, int age, String studentID, String course, double gpa) {
        super(name, age);
        this.studentID = studentID;
        this.course = course;
        this.gpa = gpa;
        totalStudents++;
    }

    public String getStudentID() { return studentID; }
    public String getCourse() { return course; }
    public double getGpa() { return gpa; }

    public static int getTotalStudents() { return totalStudents; }

    @Override
    public String toString() {
        return "╔══════════════════════════════════════╗\n"
                + "║         STUDENT RECORD               ║\n"
                + "╠══════════════════════════════════════╣\n"
                + "║  Name       : " + String.format("%-23s", name) + "║\n"
                + "║  Age        : " + String.format("%-23s", age) + "║\n"
                + "║  Student ID : " + String.format("%-23s", studentID) + "║\n"
                + "║  Course     : " + String.format("%-23s", course) + "║\n"
                + "║  GPA        : " + String.format("%-23s", gpa) + "║\n"
                + "╚══════════════════════════════════════╝";
    }
}

// ============================================================
//  Main Class
// ============================================================
class StudentInformationSystem {

    static ArrayList<StudentData> studentList = new ArrayList<>();

    static void addStudent(Scanner sc) {
        System.out.println("\n--- Enter Student Details ---");

        System.out.print("  Name       : ");
        String name = sc.nextLine().trim();

        System.out.print("  Age        : ");
        int age = Integer.parseInt(sc.nextLine().trim());

        System.out.print("  Student ID : ");
        String id = sc.nextLine().trim();

        System.out.print("  Course     : ");
        String course = sc.nextLine().trim();

        System.out.print("  GPA (0.0 - 4.0) : ");
        double gpa = Double.parseDouble(sc.nextLine().trim());

        studentList.add(new StudentData(name, age, id, course, gpa));
        System.out.println("  ✔ Student added successfully!\n");
    }

    static void displayAll() {
        if (studentList.isEmpty()) {
            System.out.println("  No students to display.");
            return;
        }
        System.out.println("\n========== ALL STUDENT RECORDS ==========");
        for (StudentData s : studentList) {
            System.out.println(s);
            System.out.println();
        }
        System.out.println("Total Students Enrolled : " + StudentData.getTotalStudents());
        System.out.println("=========================================\n");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║    STUDENT INFORMATION SYSTEM          ║");
        System.out.println("║    U    ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        System.out.println(">> Adding 3 pre-loaded students...\n");
        studentList.add(new StudentData("Ali Hassan", 20, "BF25PWCS001", "BS Computer Science", 3.85));
        studentList.add(new StudentData("Sara Ahmed", 21, "BF25PWCS002", "BS Software Eng", 3.60));
        studentList.add(new StudentData("Usman Khan", 19, "BF25PWCS003", "BS Information Tech", 3.45));

        int choice = 0;
        do {
            System.out.println("─────────────── MENU ───────────────────");
            System.out.println("  1. Add a new student");
            System.out.println("  2. Display all student records");
            System.out.println("  3. Exit");
            System.out.println("─────────────────────────────────────────");
            System.out.print("  Your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("  Invalid input. Please enter 1, 2, or 3.\n");
                continue;
            }

            switch (choice) {
                case 1: addStudent(sc); break;
                case 2: displayAll(); break;
                case 3:
                    System.out.println("\n  Thank you for using the Student Information System!");
                    System.out.println("  Total students registered: " + StudentData.getTotalStudents());
                    break;
                default:
                    System.out.println("  Invalid choice. Try again.\n");
            }

        } while (choice != 3);

        sc.close();
    }
}