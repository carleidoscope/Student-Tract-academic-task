
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

public class StudentTrackerApp {

    private final Scanner scanner = new Scanner(System.in);
    private final StudentTracker tracker = new StudentTracker();

    public void start() {
        System.out.println("Welcome to your Student Tracker!");
        boolean running = true;

        while (running) {
            System.out.println("\n=== STUDENT TRACKER ===");

            int dueCount = tracker.getAllDueSoon().size();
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
            System.out.println("8. Goals board");
            System.out.println("9. Vent space");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            String choice = scanner.nextLine().trim();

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
                    goalsBoard();
                    break;
                case "9":
                    ventSpace();
                    break;
                case "0":
                    running = false;
                    System.out.println("Goodbye, and good luck with your studies!");
                    break;
                default:
                    System.out.println("Invalid choice. Pick a number from the menu.");
            }
        }

        scanner.close();
    }

    // ---------- Input helpers ----------

    private int readChoice(int max) {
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

    private Subject pickSubject() {
        ArrayList<Subject> subjects = tracker.getSubjects();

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

    // ---------- Subjects and tasks ----------

    private void addSubject() {
        System.out.print("Subject name: ");
        String name = scanner.nextLine();

        System.out.print("Teacher (press Enter to skip): ");
        String teacher = scanner.nextLine();

        try {
            if (teacher.trim().isEmpty()) {
                tracker.addSubject(new Subject(name));
            } else {
                tracker.addSubject(new Subject(name, teacher));
            }

            System.out.println("Subject added!");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void addTask() {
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
        String typeChoice = scanner.nextLine().trim();

        try {
            LocalDate dueDate = LocalDate.parse(dateInput.trim());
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

    private void viewAll() {
        ArrayList<Subject> subjects = tracker.getSubjects();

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

    private void markTaskDone() {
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

    private void viewTasks(String heading, boolean showDone) {
        System.out.println("\n--- " + heading + " ---");

        boolean any = false;

        for (Subject s : tracker.getSubjects()) {
            ArrayList<Task> list = showDone
                    ? s.getFinishedTasks()
                    : s.getPendingTasks();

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

    // ---------- Reminders ----------

    private void checkReminders() {
        System.out.print("Days window (press Enter to use each item's own window): ");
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

        ArrayList<Remindable> due = (days == null)
                ? tracker.getAllDueSoon()
                : tracker.getAllDueSoon(days);

        System.out.println("\n--- HEADS UP! ---");

        if (due.isEmpty()) {
            System.out.println("Nothing due soon. Nice!");
        } else {
            for (Remindable r : due) {
                System.out.println(r.getReminderMessage());
            }
        }
    }

    // ---------- Goals board ----------

    private void goalsBoard() {
        boolean back = false;

        while (!back) {
            System.out.println("\n--- GOALS BOARD ---");
            showGoals();

            System.out.println("1. Add a goal");
            System.out.println("2. Tick off a goal");
            System.out.println("3. Back");
            System.out.print("Choose: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    addGoal();
                    break;
                case "2":
                    tickGoal();
                    break;
                case "3":
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private void showGoals() {
        ArrayList<Goal> goals = tracker.getGoals();

        if (goals.isEmpty()) {
            System.out.println("No goals yet. Set one!");
            return;
        }

        for (int i = 0; i < goals.size(); i++) {
            System.out.println((i + 1) + ". " + goals.get(i));
        }

        System.out.println("Progress: " + tracker.countGoalsDone()
                + " of " + goals.size() + " done");
    }

    private void addGoal() {
        System.out.print("Your goal (example: Get an average of 98 by December): ");
        String text = scanner.nextLine();

        System.out.print("Deadline yyyy-MM-dd (press Enter to skip): ");
        String dateInput = scanner.nextLine().trim();

        try {
            if (dateInput.isEmpty()) {
                tracker.addGoal(new Goal(text));
            } else {
                tracker.addGoal(new Goal(text, LocalDate.parse(dateInput)));
            }

            System.out.println("Goal added. You've got this!");

        } catch (DateTimeParseException e) {
            System.out.println("Invalid date. Use the format yyyy-MM-dd.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void tickGoal() {
        ArrayList<Goal> goals = tracker.getGoals();

        if (goals.isEmpty()) {
            System.out.println("No goals to tick off.");
            return;
        }

        System.out.print("Which goal number did you achieve? ");
        int index = readChoice(goals.size());

        if (index == -1) {
            return;
        }

        goals.get(index).markDone();

        System.out.println("Goal achieved. Great job!");
    }

    // ---------- Vent space ----------

    private void ventSpace() {
        System.out.println("\n--- VENT SPACE ---");
        System.out.println("This is your safe space. Nothing here is graded.");

        boolean back = false;

        while (!back) {
            System.out.println("\n1. Write something");
            System.out.println("2. Read my past entries");
            System.out.println("3. Back");
            System.out.print("Choose: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("What's on your mind? ");

                    try {
                        tracker.addVent(new VentEntry(scanner.nextLine()));
                        System.out.println("Saved. Thanks for letting it out.");

                    } catch (IllegalArgumentException e) {
                        System.out.println("Error: " + e.getMessage());
                    }
                    break;

                case "2":
                    ArrayList<VentEntry> entries = tracker.getVents();

                    if (entries.isEmpty()) {
                        System.out.println("No entries yet.");
                    } else {
                        for (VentEntry v : entries) {
                            System.out.println(v);
                        }
                    }
                    break;

                case "3":
                    back = true;
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
