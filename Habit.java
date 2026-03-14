public class Habit {

    String name;
    boolean completed;

    public Habit(String name) {
        this.name = name;
        this.completed = false;
    }

    public void markCompleted() {
        completed = true;
    }

    public String getStatus() {
        if (completed)
            return "✔ " + name + " - Completed";
        else
            return "• " + name + " - Pending";
    }
}
