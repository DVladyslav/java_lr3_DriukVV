package mt_lr3.main.controller;

import mt_lr3.main.model.*;
import mt_lr3.main.utility.SkiPassFactory;
import mt_lr3.main.view.SkiPassView;
import mt_lr3.main.model.Statistics;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

public class SkiPassController {
    private final SkiPassRegistry registry;
    private final SkiPassView view;

    public SkiPassController(SkiPassRegistry registry, SkiPassView view) {
        this.registry = registry;
        this.view = view;
    }

    public void handleTestAccess(SkiPass pass) {
        if (pass == null) return;
        boolean allowed = registry.tryAccessWithStats(pass, LocalDateTime.now());
        view.showAccessResult(pass, allowed);
        try {
            List<String> logs = registry.getLogsForDate(LocalDate.now());
            view.showLogs(logs);
        } catch (Exception e) {
            view.showMessage("Помилка при читанні логів: " + e.getMessage());
        }
    }

    public void handleIssuePass() {
        int typeChoice = view.showSelectPassTypeMenu();
        if (typeChoice == 0 || typeChoice == 9) return;
        PassType type;
        switch (typeChoice) {
            case 1 -> type = PassType.TIME_BASED;
            case 2 -> type = PassType.COUNT_BASED;
            case 3 -> type = PassType.SEASON;
            default -> {
                view.showMessage("Невірний тип ski-pass.");
                return;
            }
        }
        SkiPass newPass = switch (type) {
            case TIME_BASED -> issueTimeBasedPass();
            case COUNT_BASED -> issueCountBasedPass();
            case SEASON -> issueSeasonPass();
            case UNKNOWN -> null;
        };
        if (newPass != null) {
            registry.issuePass(newPass);
            view.showMessage("Ski-pass успішно випущено: " + newPass);
        }
    }

//    private SkiPass issueTimeBasedPass() {
//        int dayChoice = view.showSelectDayTypeMenu();
//        if (dayChoice == 0 || dayChoice == 9) return null;
//        DayType dayType = dayChoice == 1 ? DayType.WORKDAY : DayType.WEEKEND;
//        LocalDate validFrom = view.inputDate("Дата початку терміну дії ski-pass:", null);
//        LocalDate validTo = view.inputDate("Дата кінця терміну дії ski-pass:", validFrom);
//        LocalDateTime start;
//        LocalDateTime end;
//        if (validFrom.equals(validTo)) {
//            int intervalChoice = view.showTimeIntervalMenu();
//            switch (intervalChoice) {
//                case 1 -> { start = validFrom.atTime(9, 0); end = validTo.atTime(13, 0); }
//                case 2 -> { start = validFrom.atTime(13, 0); end = validTo.atTime(17, 0); }
//                case 3 -> { start = validFrom.atTime(9, 0); end = validTo.atTime(17, 0); }
//                default -> {
//                    view.showMessage("Невірний вибір часового проміжку.");
//                    return null;
//                }
//            }
//        } else {
//            start = validFrom.atTime(9, 0);
//            end = validTo.atTime(17, 0);
//        }
//        try {
//            return new TimeBasedPass(start, end, dayType);
//        } catch (IllegalArgumentException e) {
//            view.showMessage("Неможливо створити TimeBasedPass: " + e.getMessage());
//            return null;
//        }
//    }
//
//    private SkiPass issueCountBasedPass() {
//        int dayChoice = view.showSelectDayTypeMenu();
//        if (dayChoice == 0 || dayChoice == 9) return null;
//        DayType dayType = dayChoice == 1 ? DayType.WORKDAY : DayType.WEEKEND;
//        LocalDate validFrom = view.inputDate("Дата початку терміну дії ski-pass:", null);
//        LocalDate validTo = view.inputDate("Дата кінця терміну дії ski-pass:", validFrom);
//        int credits = view.inputCredits();
//        LocalDateTime start = validFrom.atTime(9, 0);  // 09:00
//        LocalDateTime end = validTo.atTime(17, 0);     // 17:00
//        try {
//            return new CountBasedPass(start, end, dayType, credits);
//        } catch (IllegalArgumentException e) {
//            view.showMessage("Неможливо створити CountBasedPass: " + e.getMessage());
//            return null;
//        }
//    }
//
//    private SkiPass issueSeasonPass() {
//        LocalDate validFrom = view.inputDate("Дата початку сезону:", null);
//        LocalDate validTo = view.inputDate("Дата кінця сезону:", validFrom);
//        LocalDateTime start = validFrom.atTime(9, 0);  // 09:00
//        LocalDateTime end = validTo.atTime(17, 0);     // 17:00
//        try {
//            return new SeasonPass(start, end);
//        } catch (IllegalArgumentException e) {
//            view.showMessage("Неможливо створити SeasonPass: " + e.getMessage());
//            return null;
//        }
//    }


    private SkiPass issueTimeBasedPass() {
        int dayChoice = view.showSelectDayTypeMenu();
        if (dayChoice == 0 || dayChoice == 9) return null;
        DayType dayType = (dayChoice == 1) ? DayType.WORKDAY : DayType.WEEKEND;
        LocalDate validFrom = view.inputDate("Дата початку терміну дії ski-pass (dd.MM.yyyy):", null);
        LocalDate validTo = view.inputDate("Дата кінця терміну дії ski-pass (dd.MM.yyyy):", validFrom);
        int intervalChoice = 0;
        if (validFrom.equals(validTo)) {
            intervalChoice = view.showTimeIntervalMenu();
        }
        try {
            return SkiPassFactory.createTimeBased(validFrom, validTo, dayType, intervalChoice);
        } catch (IllegalArgumentException e) {
            view.showMessage("Неможливо створити TimeBasedPass: " + e.getMessage());
            return null;
        }
    }

    private SkiPass issueCountBasedPass() {
        int dayChoice = view.showSelectDayTypeMenu();
        if (dayChoice == 0 || dayChoice == 9) return null;
        DayType dayType = (dayChoice == 1) ? DayType.WORKDAY : DayType.WEEKEND;

        LocalDate validFrom = view.inputDate("Дата початку терміну дії ski-pass (dd.MM.yyyy):", null);
        LocalDate validTo = view.inputDate("Дата кінця терміну дії ski-pass (dd.MM.yyyy):", validFrom);
        int credits = view.inputCredits();

        try {
            return SkiPassFactory.createCountBased(validFrom, validTo, dayType, credits);
        } catch (IllegalArgumentException e) {
            view.showMessage("Неможливо створити CountBasedPass: " + e.getMessage());
            return null;
        }
    }

    private SkiPass issueSeasonPass() {
        LocalDate validFrom = view.inputDate("Дата початку сезону (dd.MM.yyyy):", null);
        LocalDate validTo = view.inputDate("Дата кінця сезону (dd.MM.yyyy):", validFrom);
        try {
            return SkiPassFactory.createSeasonPass(validFrom, validTo);
        } catch (IllegalArgumentException e) {
            view.showMessage("Неможливо створити SeasonPass: " + e.getMessage());
            return null;
        }
    }

    public void handleBlockPass() {
        UUID id = view.inputPassId();
        if (id != null) {
            registry.blockPass(id);
            view.showMessage("Ski-pass заблоковано.");
        }
    }

    public void handleUnblockPass() {
        UUID id = view.inputPassId();
        if (id != null) {
            registry.unblockPass(id);
            view.showMessage("Ski-pass розблоковано.");
        }
    }

    public void handleShowStatistics() {
        LocalDate date = view.inputDate("Введіть дату для статистики (dd.MM.yyyy):", null);
        try {
            Statistics stats = registry.calculateStatisticsForDate(date);
            view.displayStatistics(stats);
        } catch (Exception e) {
            view.showMessage("Помилка при читанні логів: " + e.getMessage());
        }
    }

    public List<SkiPass> getAllPasses() {
        return registry.getAllPasses().stream().toList();
    }
}
