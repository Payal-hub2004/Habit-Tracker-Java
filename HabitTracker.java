import java.util.ArrayList;

public class HabitTracker {

    ArrayList<Habit> habits = new ArrayList<>();

    public void addHabit(String name) {
        habits.add(new Habit(name));
    }

    public void removeHabit(int index) {
        habits.remove(index);
    }

    public void markCompleted(int index) {
        habits.get(index).markCompleted();
    }

    public ArrayList<Habit> getHabits() {
        return habits;
    }
}
