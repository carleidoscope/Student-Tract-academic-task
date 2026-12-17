public interface Remindable {

    boolean isDueSoon();

    boolean isDueSoon(int days);

    String getReminderMessage();
}