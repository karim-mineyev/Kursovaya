import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static Scanner sc = new Scanner(System.in);
    private static List<User> users = new ArrayList<>();
    private static Admin admin = new Admin("admin", "123");

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n1. Регистрация\n2. Вход пользователя\n3. Вход администратора\n0. Выход");
            String choice = sc.nextLine();
            switch (choice) {
                case "1": registracia(); break;
                case "2": loginUser(); break;
                case "3": loginAdmin(); break;
                case "0": System.exit(0);
                default: System.out.println("Некорректный выбор.");
            }
        }
    }

    private static void registracia() {
        System.out.print("Введите имя пользователя: ");
        String name = sc.nextLine();
        System.out.print("Введите пароль: ");
        String pwd = sc.nextLine();
        users.add(new User(name, pwd));
        System.out.println("Пользователь зарегистрирован!");
    }

    private static void loginUser() {
        System.out.print("Имя пользователя: ");
        String name = sc.nextLine();
        System.out.print("Пароль: ");
        String pwd = sc.nextLine();

        User user = users.stream()
                .filter(u -> u.getUsername().equals(name) && u.checkPassword(pwd))
                .findFirst()
                .orElse(null);

        if (user == null) {
            System.out.println("Неверные данные.");
            return;
        }

        System.out.println("Вход выполнен!");
        Reminder reminder = new Reminder();
        reminder.startReminders(user);

        userMenu(user, reminder);
    }

    private static void userMenu(User user, Reminder reminder) {
        while (true) {
            System.out.println("\n1. Добавить лекарство\n2. Показать лекарства\n0. Выйти");
            String choice = sc.nextLine();
            switch (choice) {
                case "1": addMedicine(user, reminder); break;
                case "2": showMedicines(user); break;
                case "0": return;
                default: System.out.println("Некорректный выбор.");
            }
        }
    }

    private static void addMedicine(User user, Reminder reminder) {
        System.out.print("Название лекарства: ");
        String name = sc.nextLine();
        System.out.print("Дозировка: ");
        String dosage = sc.nextLine();
        System.out.print("Время приема (HH:MM): ");
        LocalTime time = LocalTime.parse(sc.nextLine());

        Lekarstva med = new Lekarstva(name, dosage, time);
        user.addMedicine(med);
        System.out.println("Лекарство добавлено!");
        reminder.startReminders(user);
    }

    private static void showMedicines(User user) {
        if (user.getMedicines().isEmpty()) {
            System.out.println("Список лекарств пуст.");
        } else {
            for (int i = 0; i < user.getMedicines().size(); i++) {
                System.out.println((i + 1) + ". " + user.getMedicines().get(i));
            }
        }
    }

    private static void loginAdmin() {
        System.out.print("Имя администратора: ");
        String name = sc.nextLine();
        System.out.print("Пароль: ");
        String pwd = sc.nextLine();

        if (!admin.checkPassword(pwd) || !name.equals("admin")) {
            System.out.println("Неверные данные.");
            return;
        }

        System.out.println("Вход как администратор выполнен!");
        adminMenu();
    }

    private static void adminMenu() {
        while (true) {
            System.out.println("\n1. Просмотреть всех пользователей\n2. Просмотреть/редактировать лекарства пользователя\n0. Выйти");
            String choice = sc.nextLine();
            switch (choice) {
                case "1":
                    if (users.isEmpty()) System.out.println("Нет пользователей.");
                    else users.forEach(u -> System.out.println(u.getUsername()));
                    break;
                case "2": manageUserMedicines(); break;
                case "0": return;
                default: System.out.println("Некорректный выбор.");
            }
        }
    }

    private static void manageUserMedicines() {
        System.out.print("Введите имя пользователя: ");
        String uname = sc.nextLine();
        User user = users.stream()
                .filter(u -> u.getUsername().equals(uname))
                .findFirst()
                .orElse(null);
        if (user == null) {
            System.out.println("Пользователь не найден.");
            return;
        }

        while (true) {
            System.out.println("\nЛекарства пользователя " + user.getUsername() + ":");
            showMedicines(user);
            System.out.println("1. Удалить лекарство\n2. Редактировать лекарство\n0. Назад");
            String choice = sc.nextLine();
            switch (choice) {
                case "1":
                    System.out.print("Введите номер лекарства для удаления: ");
                    int del = Integer.parseInt(sc.nextLine()) - 1;
                    if (del >= 0 && del < user.getMedicines().size()) {
                        user.getMedicines().remove(del);
                        System.out.println("Лекарство удалено.");
                    } else System.out.println("Некорректный номер.");
                    break;
                case "2":
                    System.out.print("Введите номер лекарства для редактирования: ");
                    int edit = Integer.parseInt(sc.nextLine()) - 1;
                    if (edit >= 0 && edit < user.getMedicines().size()) {
                        Lekarstva med = user.getMedicines().get(edit);
                        System.out.print("Новое название (" + med.getName() + "): ");
                        String newName = sc.nextLine();

                        if (!newName.isEmpty()) med.setName(newName);
                        System.out.print("Новая дозировка (" + med.getDosage() + "): ");
                        String newDosage = sc.nextLine();

                        if (!newDosage.isEmpty()) med.setDosage(newDosage);
                        System.out.print("Новое время (HH:MM) (" + med.getTime() + "): ");
                        String newTimeStr = sc.nextLine();

                        if (!newTimeStr.isEmpty()) med.setTime(LocalTime.parse(newTimeStr));
                        System.out.println("Лекарство обновлено.");
                    }
                    else System.out.println("Некорректный номер.");
                    break;
                case "0": return;
                default: System.out.println("Некорректный выбор.");
            }
        }
    }
}