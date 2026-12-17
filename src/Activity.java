import java.time.LocalDate;

public class Activity extends Task {

    public Activity(String title, LocalDate dueDate) {
        super(title, dueDate);
    }

    @Override
    public String getType() {
        return "Activity";
    }

    @Override
    public int getReminderDays() {
        return 3;
    }
}