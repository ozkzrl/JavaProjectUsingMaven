package ui;
import service.TaskService;
import java.time.LocalDate;
import java.util.Scanner;

public class TaskManagerApp {
    public static void main(String[] args) {
        TaskService taskService = new TaskService();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- TASK MANAGER ---");
            System.out.println("1. Görev Ekle");
            System.out.println("2. Görevleri Listele");
            System.out.println("3. Görev Tamamla");
            System.out.println("4. Görev Sil");
            System.out.println("5. Çıkış");
            System.out.print("Seçiminiz: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // buffer temizle

            switch (choice) {
                case 1:
                    System.out.print("Başlık: ");
                    String title = scanner.nextLine();
                    System.out.print("Açıklama: ");
                    String description = scanner.nextLine();
                    System.out.print("Bitiş tarihi (YYYY-MM-DD): ");
                    LocalDate dueDate = LocalDate.parse(scanner.nextLine());
                    taskService.addTask(title, description, dueDate);
                    break;
                case 2:
                    taskService.listTasks();
                    break;
                case 3:
                    System.out.print("Tamamlanacak görev ID: ");
                    int completeId = scanner.nextInt();
                    taskService.completeTask(completeId);
                    break;
                case 4:
                    System.out.print("Silinecek görev ID: ");
                    int deleteId = scanner.nextInt();
                    taskService.deleteTask(deleteId);
                    break;
                case 5:
                    System.out.println("Çıkılıyor...");
                    scanner.close();
                    return;
                default:
                    System.out.println("Geçersiz seçim!");
            }
        }
    }
}
