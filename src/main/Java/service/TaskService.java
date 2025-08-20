package service;

import model.Task;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TaskService {
    private List<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    public void addTask(String title, String description, LocalDate dueDate) {
        Task task = new Task(nextId++, title, description, dueDate);
        tasks.add(task);
        System.out.println("Görev eklendi: " + task);
    }

    public void listTasks() {
        if (tasks.isEmpty()) {
            System.out.println("Görev listesi boş.");
            return;
        }
        for (Task task : tasks) {
            System.out.println(task);
        }
    }

    public void completeTask(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                task.setCompleted(true);
                System.out.println("Görev tamamlandı: " + task);
                return;
            }
        }
        System.out.println("Görev bulunamadı.");
    }

    public void deleteTask(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                tasks.remove(task);
                System.out.println("Görev silindi: " + task);
                return;
            }
        }
        System.out.println("Görev bulunamadı.");
    }
}
