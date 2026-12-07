package semester1.homework;

import java.util.*;

public class Homework_14_Task_1 {
    // Завдання 1. Дошка пріоритетів задач
    enum Priority { LOW, MEDIUM, HIGH, CRITICAL }

    private final EnumMap<Priority, ArrayList<String>> board = new EnumMap<>(Priority.class);

    public void addTask(Priority priority, String task) {
        board.computeIfAbsent(priority, k -> new ArrayList<>()).add(task);
    }

    public int getTasksCount(Priority priority) {
        return board.getOrDefault(priority, new ArrayList<>()).size();
    }

    // Видалення виконаних задач через Iterator
    public static int removeCompletedTasks(EnumMap<Priority, ArrayList<String>> board) {
        int count = 0;
        for (Map.Entry<Priority, ArrayList<String>> entry : board.entrySet()) {
            Iterator<String> it = entry.getValue().iterator();
            while (it.hasNext()) {
                String task = it.next();
                if (task.contains("[DONE]")) {
                    it.remove();
                    count++;
                    System.out.println("Видалено [" + entry.getKey() + "]: " + task);
                }
            }
        }
        return count;
    }

    private void printBoard() {
        int total = 0;
        for (Priority priority : Priority.values()) {
            int count = getTasksCount(priority);
            System.out.println(priority + " (" + count + "): " + board.getOrDefault(priority, new ArrayList<>()));
            total += count;
        }
        System.out.println("Загальна кількість задач: " + total);
    }

    public static void main(String[] args) {
        Homework_14_Task_1 tasks = new Homework_14_Task_1();
        tasks.addTask(Priority.LOW, "Оновити README проєкту");
        tasks.addTask(Priority.LOW, "Очистити старі логи [DONE]");
        tasks.addTask(Priority.MEDIUM, "Додати unit-тести для сервісу");
        tasks.addTask(Priority.MEDIUM, "Налаштувати GitHub Actions [DONE]");
        tasks.addTask(Priority.HIGH, "Оптимізувати SQL-запит");
        tasks.addTask(Priority.HIGH, "Виправити баг авторизації [DONE]");
        tasks.addTask(Priority.CRITICAL, "Усунути витік пам'яті на проді");
        tasks.addTask(Priority.CRITICAL, "Відновити резервну копію БД [DONE]");

        System.out.println("1. Початковий стан дошки");
        tasks.printBoard();
        System.out.println("\n2. Перевірка null-ключа");
        try {
            tasks.board.put(null, new ArrayList<>());
        } catch (NullPointerException e) {
            System.out.println("EnumMap не підтримує null-ключі: неможливо викликати ordinal().");
        }
        System.out.println("\n3. Очищення виконаних задач");
        System.out.println("Всього видалено: " + removeCompletedTasks(tasks.board));
        System.out.println("\n4. Оновлена дошка");
        tasks.printBoard();
    }
}
