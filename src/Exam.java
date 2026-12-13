// INHERITANCE & POLYMORPHISM
public class Exam extends Task {
    private final String room;

    public Exam(String title, String room, String dueDate) {
        super(title, dueDate);
        this.room = room;
    }

    @Override
    public void displayDetails() {
        String status = isDone() ? "[Done]" : "[Pending]";
        System.out.println(status + " Exam: " + getTitle() + " | Room: " + room + " | Date: " + getDueDate());
    }
}