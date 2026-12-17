import java.time.LocalDate;

public class Quiz extends Task {

    public Quiz(String title, LocalDate dueDate) {
        super(title, dueDate, "Quiz");
    }
}