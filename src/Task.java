import java.time.LocalDate;

public class Task {

    private String title;
    private LocalDate dueDate;
    private boolean done;
    private String type;

    public Task(String title, LocalDate dueDate, String type) {
        setTitle(title);
        setDueDate(dueDate);
        this.type = type;
        this.done = false;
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

    public String getType() {
        return type;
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
    public String toString() {
        String status = done ? "[DONE]" : "[PENDING]";
        return status + " " + type + ": " + title + " (due: " + dueDate + ")";
    }
}