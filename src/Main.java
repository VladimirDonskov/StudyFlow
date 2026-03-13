public class Main {
    public static void main(String[] args) {
        TaskManager taskManager = new TaskManager();
        ConsoleMenu consoleMenu = new ConsoleMenu(taskManager);
        consoleMenu.start();
    }
}