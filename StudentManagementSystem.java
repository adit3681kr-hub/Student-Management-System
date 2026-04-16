import java.util.*;

public class StudentManagementSystem {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║   Welcome to Student Management      ║");
        System.out.println("║            System (SMS)              ║");
        System.out.println("╚══════════════════════════════════════╝\n");

        while (true) {
            displayMenu();
            int choice = getValidChoice();

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewStudents();
                    break;
                case 3:
                    deleteStudent();
                    break;
                case 4:
                    System.out.println("\n✓ Thank you for using SMS. Goodbye!");
                    System.exit(0);
                default:
                    System.out.println("✗ Invalid choice! Please try again.");
            }
        }
    }

    static void displayMenu() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║    STUDENT MANAGEMENT SYSTEM MENU    ║");
        System.out.println("╠══════════════════════════════════════╣");
        System.out.println("║ 1. Add Student                       ║");
        System.out.println("║ 2. View All Students                 ║");
        System.out.println("║ 3. Delete Student                    ║");
        System.out.println("║ 4. Exit                              ║");
        System.out.println("╚══════════════════════════════════════╝");
    }

    static int getValidChoice() {
        System.out.print("Enter your choice (1-4): ");
        try {
            int choice = sc.nextInt();
            sc.nextLine();
            return choice;
        } catch (InputMismatchException e) {
            sc.nextLine();
            return -1;
        }
    }

    static void addStudent() {
        System.out.println("\n--- Add New Student ---");

        System.out.print("Enter Student ID: ");
        int id;
        try {
            id = sc.nextInt();
            sc.nextLine();
        } catch (InputMismatchException e) {
            sc.nextLine();
            System.out.println("✗ Error: ID must be a number!");
            return;
        }

        if (isIdExists(id)) {
            System.out.println("✗ Error: Student with ID " + id + " already exists!");
            return;
        }

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        if (name.trim().isEmpty()) {
            System.out.println("✗ Error: Name cannot be empty!");
            return;
        }

        System.out.print("Enter Student Age: ");
        int age;
        try {
            age = sc.nextInt();
            sc.nextLine();
        } catch (InputMismatchException e) {
            sc.nextLine();
            System.out.println("✗ Error: Age must be a number!");
            return;
        }

        if (age < 5 || age > 100) {
            System.out.println("✗ Error: Age must be between 5 and 100!");
            return;
        }

        System.out.print("Enter Course: ");
        String course = sc.nextLine();

        if (course.trim().isEmpty()) {
            System.out.println("✗ Error: Course cannot be empty!");
            return;
        }

        students.add(new Student(id, name, age, course));
        System.out.println("\n✓ Student added successfully!");
    }

    static boolean isIdExists(int id) {
        return students.stream().anyMatch(s -> s.id == id);
    }

    static void viewStudents() {
        System.out.println("\n");
        if (students.isEmpty()) {
            System.out.println("✗ No student records found!");
        } else {
            System.out.println("╔══════════════════════════════════════╗");
            System.out.println("║         ALL STUDENT RECORDS          ║");
            System.out.println("╚══════════════════════════════════════╝");
            int count = 1;
            for (Student s : students) {
                System.out.println("\n[Record " + count + "]");
                s.display();
                count++;
            }
            System.out.println("\n✓ Total Students: " + students.size());
        }
    }

    static void deleteStudent() {
        System.out.println("\n--- Delete Student ---");
        System.out.print("Enter Student ID to delete: ");
        int id;
        try {
            id = sc.nextInt();
            sc.nextLine();
        } catch (InputMismatchException e) {
            sc.nextLine();
            System.out.println("✗ Error: ID must be a number!");
            return;
        }

        boolean removed = students.removeIf(s -> s.id == id);

        if (removed) {
            System.out.println("\n✓ Student with ID " + id + " deleted successfully!");
        } else {
            System.out.println("\n✗ Error: Student with ID " + id + " not found!");
        }
    }
}