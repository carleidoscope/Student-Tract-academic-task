import java.time.LocalDate;

public class Quiz extends Task {

    public Quiz(String title, LocalDate dueDate) {
        super(title, dueDate);
    }

    @Override
    public String getType() {
        return "Quiz";
    }

    @Override
    public int getReminderDays() {
        return 2;
    }
}