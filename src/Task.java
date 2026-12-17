import java.time.LocalDate;

public class Task {

    // Encapsulation: fields are private, so outside code can't touch them directly
    private String title;
    private LocalDate dueDate;
    private boolean done;

    // Constructor: runs when we create a new Task
    public Task(String title, LocalDate dueDate) {
        this.title = title;
        this.dueDate = dueDate;
        this.done = false; // every new task starts as not done
    }

    // Getters: the only way other classes can read the fields
    public String getTitle() {
        return title;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public boolean isDone() {
        return done;
    }

    // Controls how a Task looks when we print it
    @Override
    public String toString() {
        String status = done ? "[DONE]" : "[PENDING]";
        return status + " " + title + " (due: " + dueDate + ")";
    }
}