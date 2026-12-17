import java.time.LocalDate;

public class Task {

    private String title;
    private LocalDate dueDate;
    private boolean done;

    public Task(String title, LocalDate dueDate) {
        this.title = title;
        this.dueDate = dueDate;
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

    @Override
    public String toString() {
        String status = done ? "[DONE]" : "[PENDING]";
        return status + " " + title + " (due: " + dueDate + ")";
    }
}