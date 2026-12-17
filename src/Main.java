import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static Scanner scanner = new Scanner(System.in);
    private static ArrayList<Subject> subjects = new ArrayList<>();

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            System.out.println("\n=== STUDENT TRACKER ===");
            System.out.println("1. Add a subject");
            System.out.println("2. Add a task to a subject");
            System.out.println("3. View subjects and tasks");
            System.out.println("4. Exit");
            System.out.print("Choose: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    addSubject();
                    break;
                case "2":
                    addTask();
                    break;
                case "3":
                    viewAll();
                    break;
                case "4":
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }

        scanner.close();
    }

    private static int readChoice(int max) {
        try {
            int number = Integer.parseInt(scanner.nextLine().trim());
            if (number >= 1 && number <= max) {
                return number - 1;
            }
        } catch (NumberFormatException e) {
            // falls through to the message below
        }
        System.out.println("Invalid number.");
        return -1;
    }

    private static Subject pickSubject() {
        if (subjects.isEmpty()) {
            System.out.println("No subjects yet. Add one first.");
            return null;
        }
        for (int i = 0; i < subjects.size(); i++) {
            System.out.println((i + 1) + ". " + subjects.get(i));
        }
        System.out.print("Choose subject number: ");
        int index = readChoice(subjects.size());
        return index == -1 ? null : subjects.get(index);
    }

    private static void addSubject() {
        System.out.print("Subject name: ");
        String name = scanner.nextLine();
        System.out.print("Teacher (press Enter to skip): ");
        String teacher = scanner.nextLine();

        try {
            if (teacher.trim().isEmpty()) {
                subjects.add(new Subject(name));
            } else {
                subjects.add(new Subject(name, teacher));
            }
            System.out.println("Subject added!");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void addTask() {
        Subject subject = pickSubject();
        if (subject == null) {
            return;
        }

        System.out.print("Task title: ");
        String title = scanner.nextLine();
        System.out.print("Due date (yyyy-MM-dd): ");
        String dateInput = scanner.nextLine();

        try {
            LocalDate dueDate = LocalDate.parse(dateInput);
            subject.addTask(new Task(title, dueDate));
            System.out.println("Task added to " + subject.getName() + "!");
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date. Use the format yyyy-MM-dd.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewAll() {
        if (subjects.isEmpty()) {
            System.out.println("No subjects yet.");
            return;
        }
        for (Subject s : subjects) {
            System.out.println("\n" + s);
            ArrayList<Task> tasks = s.getTasks();
            if (tasks.isEmpty()) {
                System.out.println("  (no tasks)");
            } else {
                for (Task t : tasks) {
                    System.out.println("  " + t);
                }
            }
        }
    }
}