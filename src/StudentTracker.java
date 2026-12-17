import java.util.ArrayList;

public class StudentTracker {

    private ArrayList<Subject> subjects = new ArrayList<>();
    private ArrayList<Goal> goals = new ArrayList<>();
    private ArrayList<VentEntry> vents = new ArrayList<>();

    // ---- Subjects ----
    public void addSubject(Subject subject) {
        subjects.add(subject);
    }

    public ArrayList<Subject> getSubjects() {
        return new ArrayList<>(subjects);
    }

    // ---- Goals ----
    public void addGoal(Goal goal) {
        goals.add(goal);
    }

    public ArrayList<Goal> getGoals() {
        return new ArrayList<>(goals);
    }

    public int countGoalsDone() {
        int count = 0;
        for (Goal g : goals) {
            if (g.isDone()) {
                count++;
            }
        }
        return count;
    }

    // ---- Vent space ----
    public void addVent(VentEntry entry) {
        vents.add(entry);
    }

    public ArrayList<VentEntry> getVents() {
        return new ArrayList<>(vents);
    }

    // ---- Reminders (overloaded) ----
    public ArrayList<Remindable> getAllDueSoon() {
        ArrayList<Remindable> all = new ArrayList<>();
        for (Subject s : subjects) {
            all.addAll(s.getDueSoon());
        }
        for (Goal g : goals) {
            if (g.isDueSoon()) {
                all.add(g);
            }
        }
        return all;
    }

    public ArrayList<Remindable> getAllDueSoon(int days) {
        ArrayList<Remindable> all = new ArrayList<>();
        for (Subject s : subjects) {
            all.addAll(s.getDueSoon(days));
        }
        for (Goal g : goals) {
            if (g.isDueSoon(days)) {
                all.add(g);
            }
        }
        return all;
    }
}