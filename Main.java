package pythonProject2.fast_tracker;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        HashMap<String, HashMap<String, String>> todoList = new HashMap<>();

        System.out.println("Добро пожаловать в Fast Tracker!");

        while (true) {
            System.out.println("\n--- Меню ---");
            System.out.println("1. Посмотреть все задачи");
            System.out.println("2. Добавить новую задачу");
            System.out.println("3. Удалить задачу");
            System.out.println("4. Выйти");
            System.out.print("Выберите действие (1-4): ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            if (choice == 1) {
                if (todoList.isEmpty()) {
                    System.out.println("Ваш список задач пока пуст!");
                } else {
                    System.out.println("\n Ваши задачи:");
                    for (Map.Entry<String, HashMap<String, String>> categoryEntry : todoList.entrySet()) {
                        System.out.println("Категория: " + categoryEntry.getKey());
                        for (Map.Entry<String, String> taskEntry : categoryEntry.getValue().entrySet()) {
                            System.out
                                    .println("   [ ] " + taskEntry.getKey() + " | Приоритет: " + taskEntry.getValue());
                        }
                    }
                }

            } else if (choice == 2) {
                System.out.print("Введите название категории: ");
                String category = scanner.nextLine();

                System.out.print("Введите название задачи: ");
                String task = scanner.nextLine();

                System.out.print("Введите приоритет задачи: ");
                String priority = scanner.nextLine();

                if (!todoList.containsKey(category)) {
                    todoList.put(category, new HashMap<>());
                }

                todoList.get(category).put(task, priority);
                System.out.println("Задача успешно добавлена!");

            } else if (choice == 3) {
                System.out.print("Из какой категории удалить задачу?: ");
                String category = scanner.nextLine();

                if (todoList.containsKey(category)) {
                    System.out.print("Введите название задачи для удаления: ");
                    String taskName = scanner.nextLine();

                    todoList.get(category).remove(taskName);
                    System.out.println("Задача '" + taskName + "' успешно удалена!");
                } else {
                    System.out.println("Категория '" + category + "' не найдена!");
                }

            } else if (choice == 4) {
                System.out.println("Программа завершена, до свидания!");
                break;
            } else {
                System.out.println("Неверный выбор! Введите число от 1 до 4");
            }
        }
        scanner.close();
    }
}