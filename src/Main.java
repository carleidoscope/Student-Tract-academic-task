import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Task> tasks = new ArrayList<>();
        boolean running = true;

        while (running) {
            System.out.println("\n=== STUDENT TRACKER ===");
            System.out.println("1. Add a task");
            System.out.println("2. View all tasks");
            System.out.println("3. Exit");
            System.out.print("Choose: ");
            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.print("Task title: ");
                    String title = scanner.nextLine();

                    System.out.print("Due date (yyyy-MM-dd): ");
                    String dateInput = scanner.nextLine();

                    try {
                        LocalDate dueDate = LocalDate.parse(dateInput);
                        tasks.add(new Task(title, dueDate));
                        System.out.println("Task added!");
                    } catch (DateTimeParseException e) {
                        System.out.println("Invalid date. Use the format yyyy-MM-dd, like 2026-12-31.");
                    }
                    break;

                case "2":
                    if (tasks.isEmpty()) {
                        System.out.println("No tasks yet.");
                    } else {
                        for (int i = 0; i < tasks.size(); i++) {
                            System.out.println((i + 1) + ". " + tasks.get(i));
                        }
                    }
                    break;

                case "3":
                    running = false;
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Pick 1, 2, or 3.");
            }
        }

        scanner.close();
    }
}