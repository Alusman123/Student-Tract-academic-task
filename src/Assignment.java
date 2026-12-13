// INHERITANCE & POLYMORPHISM
public class Assignment extends Task {
    private final String subject;

    public Assignment(String title, String subject, String dueDate) {
        super(title, dueDate);
        this.subject = subject;
    }

    @Override
    public void displayDetails() {
        String status = isDone() ? "[Done]" : "[Pending]";
        System.out
                .println(status + " Assignment: " + getTitle() + " | Subject: " + subject + " | Due: " + getDueDate());
    }
}