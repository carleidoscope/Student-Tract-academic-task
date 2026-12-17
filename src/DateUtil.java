import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class DateUtil {

    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("MMM dd, yyyy");

    // Nobody should create a DateUtil object, it only holds static helpers
    private DateUtil() {
    }

    public static long daysLeft(LocalDate date) {
        return ChronoUnit.DAYS.between(LocalDate.now(), date);
    }

    public static String format(LocalDate date) {
        return date.format(FORMAT);
    }

    public static String describeDeadline(LocalDate date) {
        long days = daysLeft(date);
        if (days < 0) {
            return "is OVERDUE by " + (-days) + " day(s)";
        }
        if (days == 0) {
            return "is due TODAY";
        }
        return "is due in " + days + " day(s)";
    }
}