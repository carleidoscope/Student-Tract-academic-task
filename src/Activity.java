import java.time.LocalDate;

public class Activity extends Task {

    public Activity(String title, LocalDate dueDate) {
        super(title, dueDate, "Activity");
    }
}