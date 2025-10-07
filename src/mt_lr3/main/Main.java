package mt_lr3.main;

import mt_lr3.main.controller.SkiPassController;
import mt_lr3.main.model.*;
import mt_lr3.main.view.SkiPassView;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        SkiPassView view = new SkiPassView();
        SkiPassRegistry registry = new SkiPassRegistry();
        try {
            registry.loadRegistry();
        } catch (Exception e) {
            System.out.println("Помилка при завантаженні реєстру: " + e.getMessage());
        }
        SkiPassController controller = new SkiPassController(registry, view);
        boolean running = true;
        while (running) {
            int mainChoice = view.showMainMenu();
            switch (mainChoice) {
                case 0 -> {
                    System.out.println("Система зупинена.");
                    running = false;
                }
                case 1 -> runTestMode(controller, view);
                case 2 -> runAdminMode(controller, view);
            }
        }
    }

    private static void runTestMode(SkiPassController controller, SkiPassView view) {
        boolean testRunning = true;
        while (testRunning) {
            List<SkiPass> passes = controller.getAllPasses();
            int choice = view.showSelectTestPassMenu(passes);
            switch (choice) {
                case 0 -> {
                    System.out.println("Тестовий режим завершено.");
                    testRunning = false;
                }
                case 9 -> {
                    System.out.println("Повернення до головного меню...");
                    return;
                }
                default -> {
                    if (choice > 0 && choice <= passes.size()) {
                        SkiPass selectedPass = passes.get(choice - 1);
                        controller.handleTestAccess(selectedPass);
                    } else {
                        System.out.println("Невірний вибір. Спробуйте ще раз.");
                    }
                }
            }
        }
    }


    private static void runAdminMode(SkiPassController controller, SkiPassView view) {
        boolean adminRunning = true;
        while (adminRunning) {
            int choice = view.showAdminMenu();
            switch (choice) {
                case 0 -> {
                    System.out.println("Режим адміністратора завершено.");
                    adminRunning = false;
                }
                case 9 -> {
                    System.out.println("Повернення до головного меню...");
                    return;
                }
                case 1 -> controller.handleIssuePass();
                case 2 -> controller.handleBlockPass();
                case 3 -> controller.handleUnblockPass();
                case 4 -> controller.handleShowStatistics();
            }
        }
    }
}
