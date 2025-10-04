import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

class TaskItem {
    private int id;
    private String description;
    private String assignedTo;
    private LocalDate dueDate;
    private boolean isCompleted;

    public TaskItem(int id, String description, String assignedTo, LocalDate dueDate) {
        this.id = id;
        this.description = description;
        this.assignedTo = assignedTo;
        this.dueDate = dueDate;
        this.isCompleted = false;
    }

    public int getId() {
        return id;
    }

    public String getDescription() {
        return description;
    }

    public String getAssignedTo() {
        return assignedTo;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean completed) {
        isCompleted = completed;
    }

    @Override
    public String toString() {
        return "[" + id + "] " + description +
                " | Assigned to: " + assignedTo +
                " | Due: " + dueDate.format(DateTimeFormatter.ISO_LOCAL_DATE) +
                " | Completed: " + isCompleted;
    }
}

public class TaskManager {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<TaskItem> tasks = new ArrayList<>();
        int nextId = 1;

        System.out.println("=== Project Task Management System ===");
        System.out.println("Press ENTER to start...");
        scanner.nextLine();

        while (true) {
            System.out.println("\nChoose an action:");
            System.out.println("1 - Add new task");
            System.out.println("2 - Mark task as completed");
            System.out.println("3 - View all tasks");
            System.out.println("4 - View overdue tasks");
            System.out.println("0 - Exit");
            System.out.print("Your choice: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "0":
                    System.out.println("Exiting system. Goodbye!");
                    return;

                case "1":
                    // Add new task
                    System.out.print("Enter task description: ");
                    String desc = scanner.nextLine();

                    System.out.print("Assign to (name): ");
                    String assigned = scanner.nextLine();

                    System.out.print("Enter due date (yyyy-mm-dd): ");
                    String dateInput = scanner.nextLine();
                    try {
                        LocalDate due = LocalDate.parse(dateInput, DateTimeFormatter.ISO_LOCAL_DATE);
                        tasks.add(new TaskItem(nextId++, desc, assigned, due));
                        System.out.println("Task added successfully.");
                    } catch (DateTimeParseException e) {
                        System.out.println("Invalid date format.");
                    }
                    break;

                case "2":
                    // Mark task as completed
                    System.out.print("Enter task ID to mark as completed: ");
                    try {
                        int id = Integer.parseInt(scanner.nextLine());
                        TaskItem task = tasks.stream()
                                .filter(t -> t.getId() == id)
                                .findFirst()
                                .orElse(null);
                        if (task != null) {
                            task.setCompleted(true);
                            System.out.println("Task marked as completed.");
                        } else {
                            System.out.println("Task not found.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid ID.");
                    }
                    break;

                case "3":
                    // View all tasks
                    if (tasks.isEmpty()) {
                        System.out.println("No tasks available.");
                    } else {
                        tasks.forEach(System.out::println);
                    }
                    break;

                case "4":
                    // View overdue tasks
                    List<TaskItem> overdue = tasks.stream()
                            .filter(t -> !t.isCompleted() && t.getDueDate().isBefore(LocalDate.now()))
                            .collect(Collectors.toList());
                    if (overdue.isEmpty()) {
                        System.out.println("No overdue tasks.");
                    } else {
                        System.out.println("Overdue tasks:");
                        overdue.forEach(t -> System.out.println(
                                "[" + t.getId() + "] " + t.getDescription() +
                                " | Assigned to: " + t.getAssignedTo() +
                                " | Due: " + t.getDueDate().format(DateTimeFormatter.ISO_LOCAL_DATE)
                        ));
                    }
                    break;

                default:
                    System.out.println("Invalid choice.");
                    break;
            }
        }
    }
}
