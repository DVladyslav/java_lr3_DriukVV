package mt_lr3.main.view;

import mt_lr3.main.model.*;
import mt_lr3.main.model.Statistics;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;

public class SkiPassView {
    private final Scanner scanner = new Scanner(System.in);
    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    public int showMainMenu() {
        System.out.println("\nВкажіть у якому режимі запустити систему турнікету:");
        System.out.println("0 - Зупинити роботу системи");
        System.out.println("1 - Тестовий режим");
        System.out.println("2 - Режим адміністратора");
        return inputInt();
    }

    public int showSelectTestPassMenu(List<SkiPass> passes) {
        System.out.println("\nОберіть тестовий ski-pass:");
        System.out.println("0 - Зупинити роботу системи");
        System.out.println("9 - Повернутися до головного меню");
        for (int i = 0; i < passes.size(); i++) {
            System.out.printf("%d - %s%n", i + 1, passes.get(i));
        }
        return inputInt();
    }

    public void showAccessResult(SkiPass pass, boolean allowed) {
        String result = allowed ? "успішно" : "відмова";
        System.out.println("Спроба проходу ski-pass: " + pass.getId() + " => " + result);
    }

    public void showLogs(List<String> logs) {
        System.out.println("\nЛоги поточного дня:");
        for (String line : logs) {
            System.out.println(line);
        }
    }

    public int showAdminMenu() {
        System.out.println("\nВведіть що необхідно виконати:");
        System.out.println("0 - Зупинити роботу системи");
        System.out.println("9 - Повернутися до головного меню");
        System.out.println("1 - Випустити ski-pass");
        System.out.println("2 - Заблокувати ski-pass");
        System.out.println("3 - Розблокувати ski-pass");
        System.out.println("4 - Вивести статистику за обраний день");
        return inputInt();
    }

    public int showSelectPassTypeMenu() {
        System.out.println("\nОберіть тип ski-pass для випуску:");
        System.out.println("0 - Зупинити роботу системи");
        System.out.println("9 - Повернутися до головного меню");
        System.out.println("1 - TIME_BASED");
        System.out.println("2 - COUNT_BASED");
        System.out.println("3 - SEASON");
        return inputInt();
    }

    public int showSelectDayTypeMenu() {
        System.out.println("\nОберіть тип за днями:");
        System.out.println("0 - Зупинити роботу системи");
        System.out.println("9 - Повернутися до головного меню");
        System.out.println("1 - WORKDAY");
        System.out.println("2 - WEEKEND");
        return inputInt();
    }

    public int showTimeIntervalMenu() {
        System.out.println("\nОберіть часовий проміжок для одноденного ski-pass:");
        System.out.println("1 - 09:00 — 13:00");
        System.out.println("2 - 13:00 — 17:00");
        System.out.println("3 - 09:00 — 17:00");

        int choice;
        while (true) {
            choice = inputInt();
            if (choice >= 1 && choice <= 3) return choice;
            System.out.println("Невірний вибір. Введіть 1, 2 або 3.");
        }
    }

    public void displayStatistics(Statistics stats) {
        showMessage("\nСумарна статистика за " + stats.date().format(DateTimeFormatter.ofPattern("dd.MM.yyyy")) + ":");
        showMessage("Дозволено проходів: " + stats.allowed());
        showMessage("Відмовлено проходів: " + stats.denied());
        showMessage("\nСтатистика за типами карток (дозволено):");
        stats.allowedByType().forEach((type, count) -> showMessage(type + ": " + count));
        showMessage("\nСтатистика за типами карток (відмовлено):");
        stats.deniedByType().forEach((type, count) -> showMessage(type + ": " + count));
    }

    public void showMessage(String message) {
        System.out.println(message);
    }

    public LocalDate inputDate(String prompt, LocalDate minDate) {
        while (true) {
            System.out.println(prompt);
            String input = scanner.nextLine();
            try {
                LocalDate date = LocalDate.parse(input, dateFormatter);
                if (minDate != null && date.isBefore(minDate)) {
                    System.out.println("Дата не може бути раніше " + dateFormatter.format(minDate) + ". Спробуйте ще раз.");
                } else {
                    return date;
                }
            } catch (DateTimeParseException e) {
                System.out.println("Невірний формат дати. Спробуйте ще раз (dd.MM.yyyy).");
            }
        }
    }

    public int inputCredits() {
        int credits = 0;
        boolean valid = false;
        while (!valid) {
            System.out.println("Введіть кількість поїздок для COUNT_BASED ski-pass (10, 20, 50, 100):");
            credits = inputInt(); // твій метод вводу int
            if (credits == 10 || credits == 20 || credits == 50 || credits == 100) {
                valid = true;
            } else {
                System.out.println("Помилка: credits має бути 10, 20, 50 або 100. Спробуйте ще раз.");
            }
        }
        return credits;
    }

    public UUID inputPassId() {
        System.out.println("Введіть UUID ski-pass:");
        String input = scanner.nextLine();
        try {
            return UUID.fromString(input);
        } catch (IllegalArgumentException e) {
            System.out.println("Невірний UUID.");
            return null;
        }
    }

    private int inputInt() {
        while (true) {
            String input = scanner.nextLine();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Невірний ввід. Спробуйте ще раз.");
            }
        }
    }

}
