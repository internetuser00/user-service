package com.example;

import com.example.model.User;
import com.example.service.UserService;
import com.example.util.HibernateUtil;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class Main {

    private static final UserService userService = new UserService();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            while (true) {
                printMenu();
                int choice = readInt("Выберите действие: ");

                switch (choice) {
                    case 1 -> createUser();
                    case 2 -> findById();
                    case 3 -> findAll();
                    case 4 -> updateUser();
                    case 5 -> deleteUser();
                    case 0 -> {
                        System.out.println("Выход...");
                        HibernateUtil.shutdown();
                        return;
                    }
                    default -> System.out.println("Неверный выбор. Попробуйте снова.");
                }
            }
        } finally {
            scanner.close();
        }
    }

    private static void printMenu() {
        System.out.println("""

                === User Service ===
                1. Создать пользователя
                2. Найти по ID
                3. Показать всех
                4. Обновить пользователя
                5. Удалить пользователя
                0. Выход
                """);
    }

    private static void createUser() {
        String name = readString("Имя: ");
        String email = readString("Email: ");
        int age = readInt("Возраст: ");
        try {
            User created = userService.createUser(name, email, age);
            System.out.println("Создан: " + created);
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void findById() {
        long id = readLong("ID: ");
        Optional<User> user = userService.findById(id);
        user.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Пользователь не найден")
        );
    }

    private static void findAll() {
        List<User> users = userService.findAll();
        if (users.isEmpty()) {
            System.out.println("Список пуст");
        } else {
            users.forEach(System.out::println);
        }
    }

    private static void updateUser() {
        long id = readLong("ID пользователя: ");
        String name = readString("Новое имя: ");
        String email = readString("Новый email: ");
        int age = readInt("Новый возраст: ");
        try {
            User updated = userService.updateUser(id, name, email, age);
            System.out.println("Обновлён: " + updated);
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void deleteUser() {
        long id = readLong("ID пользователя: ");
        boolean deleted = userService.deleteUser(id);
        System.out.println(deleted ? "Удалён" : "Пользователь не найден");
    }

    private static String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(readString(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Введите число");
            }
        }
    }

    private static long readLong(String prompt) {
        while (true) {
            try {
                return Long.parseLong(readString(prompt));
            } catch (NumberFormatException e) {
                System.out.println("Введите число");
            }
        }
    }
}