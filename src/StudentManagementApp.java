import java.sql.SQLException;
import java.util.*;

class StudentManagementApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentDAO dao = new StudentDAO();

        while (true) {
            System.out.println("\n--- Student Management Menu ---");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student Major");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();  // Clear buffer

            try {
                switch (choice) {
                    case 1 -> {
                        System.out.print("Name: ");
                        String name = scanner.nextLine();
                        System.out.print("Age: ");
                        int age = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("Major: ");
                        String major = scanner.nextLine();
                        dao.addStudent(new Student(name, age, major));
                    }
                    case 2 -> dao.getAllStudents().forEach(s -> System.out.println(s.getId() + ". " + s.getName() + ", Age: " + s.getAge() + ", Major: " + s.getMajor()));
                    case 3 -> {
                        System.out.print("Enter Student ID to update: ");
                        int id = scanner.nextInt();
                        scanner.nextLine();
                        System.out.print("New Major: ");
                        String newMajor = scanner.nextLine();
                        dao.updateStudentMajor(id, newMajor);
                    }
                    case 4 -> {
                        System.out.print("Enter Student ID to delete: ");
                        int id = scanner.nextInt();
                        dao.deleteStudent(id);
                    }
                    case 5 -> {
                        System.out.println("👋 Exiting...");
                        scanner.close();
                        return;
                    }
                    default -> System.out.println("⚠️ Invalid choice. Try again.");
                }
            } catch (SQLException e) {
                System.out.println("❌ Database error: " + e.getMessage());
            }
        }
    }
}
