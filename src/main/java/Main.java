import java.util.Scanner;

/**
 * Console interface for the Student Grade Manager.
 */
public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final GradeBook gradeBook = new GradeBook();

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    addStudent();
                    break;
                case "2":
                    addGrade();
                    break;
                case "3":
                    listStudents();
                    break;
                case "4":
                    showStudentReport();
                    break;
                case "0":
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Please choose a valid menu option.");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n=== Student Grade Manager ===");
        System.out.println("1. Add student");
        System.out.println("2. Add grade");
        System.out.println("3. List students");
        System.out.println("4. Show student report");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }

    private static void addStudent() {
        System.out.print("Student ID: ");
        String id = scanner.nextLine().trim();

        System.out.print("Student name: ");
        String name = scanner.nextLine().trim();

        try {
            gradeBook.addStudent(new Student(id, name));
            System.out.println("Student added successfully.");
        } catch (IllegalArgumentException exception) {
            System.out.println("Error: " + exception.getMessage());
        }
    }

    private static void addGrade() {
        System.out.print("Student ID: ");
        String id = scanner.nextLine().trim();
        Student student = gradeBook.findStudent(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Grade (0-100): ");
        try {
            double grade = Double.parseDouble(scanner.nextLine().trim());
            student.addGrade(grade);
            System.out.println("Grade added successfully.");
        } catch (NumberFormatException exception) {
            System.out.println("Please enter a valid number.");
        } catch (IllegalArgumentException exception) {
            System.out.println("Error: " + exception.getMessage());
        }
    }

    private static void listStudents() {
        if (gradeBook.isEmpty()) {
            System.out.println("No students have been added yet.");
            return;
        }

        System.out.println("\nStudents:");
        for (Student student : gradeBook.getAllStudents()) {
            System.out.println(student.getId() + " - " + student.getName());
        }
    }

    private static void showStudentReport() {
        System.out.print("Student ID: ");
        String id = scanner.nextLine().trim();
        Student student = gradeBook.findStudent(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("\nStudent: " + student.getName());
        System.out.println("ID: " + student.getId());

        if (!student.hasGrades()) {
            System.out.println("No grades recorded yet.");
            return;
        }

        double average = student.getAverage();
        System.out.printf("Average: %.2f%n", average);
        System.out.println("Status: " + (average >= 50 ? "Pass" : "Needs improvement"));
    }
}
