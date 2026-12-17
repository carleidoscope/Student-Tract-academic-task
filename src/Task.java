import java.time.LocalDate;

public abstract class Task implements Remindable {

    private static int nextId = 1;

    private int id;
    private String title;
    private LocalDate dueDate;
    private boolean done;

    public Task(String title, LocalDate dueDate) {
        setTitle(title);
        setDueDate(dueDate);
        this.done = false;
        this.id = nextId++;
    }

    public abstract String getType();

    public abstract int getReminderDays();

    public static int getTotalCreated() {
        return nextId - 1;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public boolean isDone() {
        return done;
    }

    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }
        this.title = title.trim();
    }

    public void setDueDate(LocalDate dueDate) {
        if (dueDate == null) {
            throw new IllegalArgumentException("Due date is required.");
        }
        this.dueDate = dueDate;
    }

    public void markDone() {
        this.done = true;
    }

    @Override
    public boolean isDueSoon() {
        return isDueSoon(getReminderDays());
    }

    @Override
    public boolean isDueSoon(int days) {
        return !done && DateUtil.daysLeft(dueDate) <= days;
    }

    @Override
    public String getReminderMessage() {
        return "!! " + getType() + ": " + title + " " + DateUtil.describeDeadline(dueDate);
    }

    @Override
    public String toString() {
        String status = done ? "[DONE]" : "[PENDING]";
        return "#" + id + " " + status + " " + getType() + ": " + title
                + " (due: " + DateUtil.format(dueDate) + ")";
    }
}