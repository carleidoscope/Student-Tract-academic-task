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
            int dueCount = collectDueSoon().size();
            if (dueCount > 0) {
                System.out.println("!! " + dueCount + " item(s) due soon. Choose 7 to see them.");
            }
            System.out.println("1. Add a subject");
            System.out.println("2. Add a task to a subject");
            System.out.println("3. View subjects and tasks");
            System.out.println("4. Mark a task as done");
            System.out.println("5. View pending tasks");
            System.out.println("6. View finished tasks");
            System.out.println("7. Check reminders");
            System.out.println("8. Exit");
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
                    markTaskDone();
                    break;
                case "5":
                    viewTasks("PENDING TASKS", false);
                    break;
                case "6":
                    viewTasks("FINISHED TASKS", true);
                    break;
                case "7":
                    checkReminders();
                    break;
                case "8":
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
        System.out.println("Type: 1. Quiz  2. Performance Task  3. Activity");
        System.out.print("Choose type: ");
        String typeChoice = scanner.nextLine();

        try {
            LocalDate dueDate = LocalDate.parse(dateInput);
            Task task;
            switch (typeChoice) {
                case "1":
                    task = new Quiz(title, dueDate);
                    break;
                case "2":
                    task = new PerformanceTask(title, dueDate);
                    break;
                case "3":
                    task = new Activity(title, dueDate);
                    break;
                default:
                    System.out.println("Invalid type.");
                    return;
            }
            subject.addTask(task);
            System.out.println("Task added to " + subject.getName() + "!");
            System.out.println("Total tasks created so far: " + Task.getTotalCreated());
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

    private static void markTaskDone() {
        Subject subject = pickSubject();
        if (subject == null) {
            return;
        }

        ArrayList<Task> pending = subject.getPendingTasks();
        if (pending.isEmpty()) {
            System.out.println("No pending tasks in this subject.");
            return;
        }

        for (int i = 0; i < pending.size(); i++) {
            System.out.println((i + 1) + ". " + pending.get(i));
        }
        System.out.print("Which task is done? ");
        int index = readChoice(pending.size());
        if (index == -1) {
            return;
        }

        pending.get(index).markDone();
        System.out.println("Nice! Task marked as done.");
    }

    private static void viewTasks(String heading, boolean showDone) {
        System.out.println("\n--- " + heading + " ---");
        boolean any = false;
        for (Subject s : subjects) {
            ArrayList<Task> list = showDone ? s.getFinishedTasks() : s.getPendingTasks();
            if (!list.isEmpty()) {
                System.out.println(s.getName() + ":");
                for (Task t : list) {
                    System.out.println("  " + t);
                }
                any = true;
            }
        }
        if (!any) {
            System.out.println("Nothing here yet.");
        }
    }

    // Overloaded: default windows
    private static ArrayList<Remindable> collectDueSoon() {
        ArrayList<Remindable> all = new ArrayList<>();
        for (Subject s : subjects) {
            all.addAll(s.getDueSoon());
        }
        return all;
    }

    // Overloaded: custom window
    private static ArrayList<Remindable> collectDueSoon(int days) {
        ArrayList<Remindable> all = new ArrayList<>();
        for (Subject s : subjects) {
            all.addAll(s.getDueSoon(days));
        }
        return all;
    }

    private static void checkReminders() {
        System.out.print("Days window (press Enter to use each task's own window): ");
        String input = scanner.nextLine().trim();

        Integer days = null;
        if (!input.isEmpty()) {
            try {
                days = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
                return;
            }
        }

        ArrayList<Remindable> due = (days == null) ? collectDueSoon() : collectDueSoon(days);

        System.out.println("\n--- HEADS UP! ---");
        if (due.isEmpty()) {
            System.out.println("Nothing due soon. Nice!");
        } else {
            for (Remindable r : due) {
                System.out.println(r.getReminderMessage());
            }
        }
    }
}