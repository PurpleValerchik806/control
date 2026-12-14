import java.util.List;
import java.util.Map;
import java.util.Optional;

public class Main {
    public static void main(String[] args) {
        TaskBoard board = new TaskBoard();

        Task t1 = new Task(1, "Написать отчёт", "Анна", 5, false);
        Task t2 = new Task(2, "Проверить почту", "Анна", 2, false);
        Task t3 = new Task(3, "Исправить баг", "Борис", 4, true);
        Task t4 = new Task(4, "Обновить документацию", "Борис", 3, false);
        Task t5 = new Task(5, "Созвон с клиентом", "Виктор", 5, false);
        Task t6 = new Task(6, "Ревью кода", "Анна", 4, false);

        board.add(t1);
        board.add(t2);
        board.add(t3);
        board.add(t4);
        board.add(t5);
        board.add(t6);

        System.out.println("=== Все задачи ===");
        board.getAll().forEach(System.out::println);

        System.out.println("\n=== Поиск по id=3 ===");
        Optional<Task> found = board.findById(3);
        found.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Задача не найдена")
        );

        System.out.println("\n=== Поиск по id=99 ===");
        System.out.println(board.findById(99).orElse(null));

        System.out.println("\n=== Невыполненные задачи Анны (по приоритету) ===");
        System.out.println(board.openTitlesFor("Анна"));

        System.out.println("\n=== Группировка по исполнителям ===");
        Map<String, List<Task>> grouped = board.groupByAssignee();
        grouped.forEach((assignee, list) -> {
            System.out.println(assignee + ":");
            list.forEach(t -> System.out.println("   " + t));
        });

        System.out.println("\n=== Удаление id=2 ===");
        System.out.println("Удалено: " + board.remove(2));
        System.out.println("Повторное удаление id=2: " + board.remove(2));

        System.out.println("\n=== Ошибочная ситуация 1: некорректные данные ===");
        try {
            new Task(-1, "Плохой id", "Анна", 3, false);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        try {
            new Task(10, "", "Анна", 3, false);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        try {
            new Task(11, "Задача", "Анна", 6, false);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        System.out.println("\n=== Ошибочная ситуация 2: дубликат id ===");
        try {
            board.add(new Task(1, "Дубликат", "Кто-то", 1, false));
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}