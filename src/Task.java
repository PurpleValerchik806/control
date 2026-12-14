import java.util.Objects;

public final class Task {
    private final int id;
    private final String title;
    private final String assignee;
    private final int priority;
    private final boolean done;

    public Task(int id, String title, String assignee, int priority, boolean done) {
        if (id <= 0) {
            throw new IllegalArgumentException("id должен быть больше 0, получено: " + id);
        }
        if (title == null || title.isEmpty()) {
            throw new IllegalArgumentException("title не может быть пустой строкой или null");
        }
        if (assignee == null || assignee.isEmpty()) {
            throw new IllegalArgumentException("assignee не может быть пустой строкой или null");
        }
        if (priority < 1 || priority > 5) {
            throw new IllegalArgumentException("priority должна быть от 1 до 5, получено: " + priority);
        }
        this.id = id;
        this.title = title;
        this.assignee = assignee;
        this.priority = priority;
        this.done = done;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAssignee() {
        return assignee;
    }

    public int getPriority() {
        return priority;
    }

    public boolean isDone() {
        return done;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Task task = (Task) o;
        return id == task.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Task{id=" + id + ", title='" + title + "', assignee='" + assignee
                + "', priority=" + priority + ", done=" + done + "}";
    }
}