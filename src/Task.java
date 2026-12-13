// ABSTRACTION & ENCAPSULATION
public abstract class Task {
    private final String title;
    private final String dueDate;
    private boolean isDone;

    public Task(String title, String dueDate) {
        this.title = title;
        this.dueDate = dueDate;
        this.isDone = false;
    }

    public String getTitle() {
        return title;
    }

    public String getDueDate() {
        return dueDate;
    }

    public boolean isDone() {
        return isDone;
    }

    public void markAsDone() {
        this.isDone = true;
    }

    public abstract void displayDetails();
}