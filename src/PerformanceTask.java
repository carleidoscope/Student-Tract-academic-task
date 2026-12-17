import java.time.LocalDate;

public class PerformanceTask extends Task {

    public PerformanceTask(String title, LocalDate dueDate) {
        super(title, dueDate);
    }

    @Override
    public String getType() {
        return "Performance Task";
    }

    @Override
    public int getReminderDays() {
        return 5;
    }
}