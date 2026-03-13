import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class ConsoleMenu {
    private final TaskManager taskManager;
    private final Scanner scanner;

    public ConsoleMenu(TaskManager taskManager) {
        this.taskManager = taskManager;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        boolean isRunning = true;

        while (isRunning) {
            printMenu();
            int choice = readInt();

            switch (choice) {
                case 1:
                    addTask();
                    break;
                case 2:
                    showAllTasks();
                    break;
                case 3:
                    markTaskAsDone();
                    break;
                case 4:
                    deleteTask();
                    break;
                case 5:
                    filterBySubject();
                    break;
                case 6:
                    sortByDeadline();
                    break;
                case 0:
                    isRunning = false;
                    System.out.println("Exiting StudyFlow...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }

            System.out.println();
        }
    }

    private void printMenu() {
        System.out.println("===== StudyFlow =====");
        System.out.println("1. Add task");
        System.out.println("2. Show all tasks");
        System.out.println("3. Mark task as done");
        System.out.println("4. Delete task");
        System.out.println("5. Filter tasks by subject");
        System.out.println("6. Sort tasks by deadline");
        System.out.println("0. Exit");
        System.out.print("Choose an option: ");
    }

    private void addTask() {
        System.out.print("Enter task title: ");
        String title = scanner.nextLine();

        System.out.print("Enter subject: ");
        String subject = scanner.nextLine();

        LocalDate deadline = readDate();

        Priority priority = readPriority();

        taskManager.addTask(title, subject, deadline, priority);
        System.out.println("Task added successfully.");
    }

    private void showAllTasks() {
        List<Task> tasks = taskManager.getAllTasks();

        if (tasks.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }

        for (Task task : tasks) {
            System.out.println(task);
        }
    }

    private void markTaskAsDone() {
        System.out.print("Enter task ID to mark as done: ");
        int id = readInt();

        boolean updated = taskManager.markTaskAsDone(id);
        if (updated) {
            System.out.println("Task marked as done.");
        } else {
            System.out.println("Task not found.");
        }
    }

    private void deleteTask() {
        System.out.print("Enter task ID to delete: ");
        int id = readInt();

        boolean deleted = taskManager.deleteTask(id);
        if (deleted) {
            System.out.println("Task deleted successfully.");
        } else {
            System.out.println("Task not found.");
        }
    }

    private void filterBySubject() {
        System.out.print("Enter subject: ");
        String subject = scanner.nextLine();

        List<Task> filteredTasks = taskManager.getTasksBySubject(subject);

        if (filteredTasks.isEmpty()) {
            System.out.println("No tasks found for this subject.");
            return;
        }

        for (Task task : filteredTasks) {
            System.out.println(task);
        }
    }

    private void sortByDeadline() {
        List<Task> sortedTasks = taskManager.getTasksSortedByDeadline();

        if (sortedTasks.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }

        for (Task task : sortedTasks) {
            System.out.println(task);
        }
    }

    private int readInt() {
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            scanner.nextLine();
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    private LocalDate readDate() {
        while (true) {
            try {
                System.out.print("Enter deadline (YYYY-MM-DD): ");
                String input = scanner.nextLine();
                return LocalDate.parse(input);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Please use YYYY-MM-DD.");
            }
        }
    }

    private Priority readPriority() {
        while (true) {
            System.out.print("Enter priority (LOW, MEDIUM, HIGH): ");
            String input = scanner.nextLine().toUpperCase();

            try {
                return Priority.valueOf(input);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid priority. Please enter LOW, MEDIUM, or HIGH.");
            }
        }
    }
}