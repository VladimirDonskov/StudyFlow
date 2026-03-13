import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TaskManager {
    private final List<Task> tasks = new ArrayList<Task>();

    public void addTask(String title, String subject, LocalDate deadline, Priority priority) {
        Task task = new Task(title, subject, deadline, priority);
        tasks.add(task);
    }

    public List<Task> getAllTasks() {
        return tasks;
    }

    public Task findTaskById(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                return task;
            }
        }
        return null;
    }

    public boolean deleteTask(int id) {
        Task task = findTaskById(id);
        if (task != null) {
            tasks.remove(task);
            return true;
        }
        return false;
    }

    public boolean markTaskAsDone(int id) {
        Task task = findTaskById(id);
        if (task != null) {
            task.setStatus(TaskStatus.DONE);
            return true;
        }
        return false;
    }

    public List<Task> getTasksBySubject(String subject) {
        List<Task> filteredTasks = new ArrayList<Task>();
        for (Task task : tasks) {
            if (task.getSubject().equalsIgnoreCase(subject)) {
                filteredTasks.add(task);
            }
        }
        return filteredTasks;
    }

    public List<Task> getTasksSortedByDeadline() {
        List<Task> sortedTasks = new ArrayList<Task>(tasks);
        sortedTasks.sort(new Comparator<Task>() {
            @Override
            public int compare(Task first, Task second) {
                return first.getDeadline().compareTo(second.getDeadline());
            }
        });
        return sortedTasks;
    }
}