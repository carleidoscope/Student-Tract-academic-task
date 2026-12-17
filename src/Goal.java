import java.time.LocalDate;

public class Goal implements Remindable {

    private String text;
    private LocalDate deadline; // can be null
    private boolean done;

    public Goal(String text) {
        this(text, null);
    }

    public Goal(String text, LocalDate deadline) {
        if (text == null || text.trim().isEmpty()) {
            throw new IllegalArgumentException("Goal cannot be empty.");
        }
        this.text = text.trim();
        this.deadline = deadline;
        this.done = false;
    }

    public String getText() {
        return text;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public boolean isDone() {
        return done;
    }

    public void markDone() {
        this.done = true;
    }

    @Override
    public boolean isDueSoon() {
        return isDueSoon(7);
    }

    @Override
    public boolean isDueSoon(int days) {
        return !done && deadline != null && DateUtil.daysLeft(deadline) <= days;
    }

    @Override
    public String getReminderMessage() {
        if (deadline == null) {
            return "!! Goal: " + text;
        }
        return "!! Goal: " + text + " " + DateUtil.describeDeadline(deadline);
    }

    @Override
    public String toString() {
        String box = done ? "[x] " : "[ ] ";
        String by = (deadline == null) ? "" : " (by " + DateUtil.format(deadline) + ")";
        return box + text + by;
    }
}