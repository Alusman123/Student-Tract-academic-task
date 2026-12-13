import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            ArrayList<Task> tasks = new ArrayList<>();
            int choice = 0;

            while (choice != 5) {
                System.out.println("\n--- STUDENT ACADEMIC TASK TRACKER ---");
                System.out.println("1. Add Assignment");
                System.out.println("2. Add Exam");
                System.out.println("3. View All Tasks");
                System.out.println("4. Mark Task as Done");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                sc.nextLine(); // Clear buffer

                switch (choice) {
                    case 1 -> {
                        System.out.print("Assignment Title: ");
                        String title = sc.nextLine();
                        System.out.print("Subject: ");
                        String subject = sc.nextLine();
                        System.out.print("Due Date: ");
                        String date = sc.nextLine();

                        tasks.add(new Assignment(title, subject, date));
                        System.out.println("Assignment added!");
                    }

                    case 2 -> {
                        System.out.print("Exam Name: ");
                        String examTitle = sc.nextLine();
                        System.out.print("Room/Platform: ");
                        String room = sc.nextLine();
                        System.out.print("Exam Date: ");
                        String examDate = sc.nextLine();

                        tasks.add(new Exam(examTitle, room, examDate));
                        System.out.println("Exam added!");
                    }

                    case 3 -> {
                        System.out.println("\n--- YOUR TASKS ---");
                        if (tasks.isEmpty()) {
                            System.out.println("No tasks recorded yet.");
                        } else {
                            for (int i = 0; i < tasks.size(); i++) {
                                System.out.print((i + 1) + ". ");
                                tasks.get(i).displayDetails();
                            }
                        }
                    }

                    case 4 -> {
                        System.out.print("Enter task number to mark as done: ");
                        int num = sc.nextInt();
                        if (num > 0 && num <= tasks.size()) {
                            tasks.get(num - 1).markAsDone();
                            System.out.println("Task updated!");
                        } else {
                            System.out.println("Task done.");
                        }
                    }

                    case 5 -> System.out.println("Exiting program...");

                    default -> System.out.println("Invalid choice. Try again.");
                }
            }
        }
    }
}