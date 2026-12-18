import java.util.ArrayList;

public class TaskManager {
    private final ArrayList<Task> tasks;
    private int nextId;

    public TaskManager() {
        tasks = new ArrayList<>();
        nextId = 1;
    }

    public Task addTask(String title, String priority) {
        Task task = new Task(nextId, title, priority);
        tasks.add(task);
        nextId++;
        return task;
    }

    public void deleteTask(int id) {
        tasks.removeIf(task -> task.getId() == id);
    }

    public void markTaskCompleted(int id, boolean completed) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                task.setCompleted(completed);
                return;
            }
        }
    }

    public ArrayList<Task> getAllTasks() {
        return new ArrayList<>(tasks);
    }

    public int getTotalTasks() {
        return tasks.size();
    }

    public int getCompletedTasks() {
        int count = 0;
        for (Task task : tasks) {
            if (task.isCompleted()) {
                count++;
            }
        }
        return count;
    }

    public int getPendingTasks() {
        return getTotalTasks() - getCompletedTasks();
    }

    public void clearCompletedTasks() {
        tasks.removeIf(Task::isCompleted);
    }
}
