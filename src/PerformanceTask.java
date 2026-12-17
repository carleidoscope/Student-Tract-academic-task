import java.time.LocalDate;

public class PerformanceTask extends Task {

    public PerformanceTask(String title, LocalDate dueDate) {
        super(title, dueDate, "Performance Task");
    }
}