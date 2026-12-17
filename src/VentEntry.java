import java.time.LocalDate;

public class VentEntry {

    private final String message;
    private final LocalDate date;

    public VentEntry(String message) {
        if (message == null || message.trim().isEmpty()) {
            throw new IllegalArgumentException("Entry cannot be empty.");
        }
        this.message = message.trim();
        this.date = LocalDate.now();
    }

    public String getMessage() {
        return message;
    }

    public LocalDate getDate() {
        return date;
    }

    @Override
    public String toString() {
        return "[" + DateUtil.format(date) + "] " + message;
    }
}