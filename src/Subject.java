import java.util.ArrayList;

public class Subject {

    private String name;
    private String teacher;
    private ArrayList<Task> tasks;

    public Subject(String name) {
        this(name, "N/A");
    }

    public Subject(String name, String teacher) {
        setName(name);
        this.teacher = (teacher == null || teacher.trim().isEmpty()) ? "N/A" : teacher.trim();
        this.tasks = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public String getTeacher() {
        return teacher;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Subject name cannot be empty.");
        }
        this.name = name.trim();
    }

    public void addTask(Task task) {
        tasks.add(task);
    }

    public ArrayList<Task> getTasks() {
        return new ArrayList<>(tasks);
    }

    public ArrayList<Task> getPendingTasks() {
        ArrayList<Task> result = new ArrayList<>();
        for (Task t : tasks) {
            if (!t.isDone()) {
                result.add(t);
            }
        }
        return result;
    }

    public ArrayList<Task> getFinishedTasks() {
        ArrayList<Task> result = new ArrayList<>();
        for (Task t : tasks) {
            if (t.isDone()) {
                result.add(t);
            }
        }
        return result;
    }

    public ArrayList<Remindable> getDueSoon() {
        ArrayList<Remindable> result = new ArrayList<>();
        for (Task t : tasks) {
            if (t.isDueSoon()) {
                result.add(t);
            }
        }
        return result;
    }

    public ArrayList<Remindable> getDueSoon(int days) {
        ArrayList<Remindable> result = new ArrayList<>();
        for (Task t : tasks) {
            if (t.isDueSoon(days)) {
                result.add(t);
            }
        }
        return result;
    }

    @Override
    public String toString() {
        return name + " (Teacher: " + teacher + ")";
    }
}