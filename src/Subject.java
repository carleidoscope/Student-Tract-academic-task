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

    @Override
    public String toString() {
        return name + " (Teacher: " + teacher + ")";
    }
}