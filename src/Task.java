import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Task {
    private static int counter = 1;

    private final int id;
    private String title;
    private String subject;
    private LocalDate deadline;
    private Priority priority;
    private TaskStatus status;

    public Task(String title, String subject, LocalDate deadline, Priority priority) {
        this.id = counter++;
        this.title = title;
        this.subject = subject;
        this.deadline = deadline;
        this.priority = priority;
        this.status = TaskStatus.TODO;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getSubject() {
        return subject;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public Priority getPriority() {
        return priority;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public void setDeadline(LocalDate deadline) {
        this.deadline = deadline;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        return "ID: " + id +
                " | Title: " + title +
                " | Subject: " + subject +
                " | Deadline: " + deadline.format(formatter) +
                " | Priority: " + priority +
                " | Status: " + status;
    }
}