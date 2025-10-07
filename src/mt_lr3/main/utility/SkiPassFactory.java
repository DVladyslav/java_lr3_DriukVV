package mt_lr3.main.utility;

import mt_lr3.main.model.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class SkiPassFactory {

    public static SkiPass createTimeBased(LocalDate validFrom, LocalDate validTo, DayType dayType, int intervalChoice) {
        LocalDateTime start;
        LocalDateTime end;

        if (validFrom.equals(validTo)) {
            switch (intervalChoice) {
                case 1 -> { start = validFrom.atTime(9, 0); end = validTo.atTime(13, 0); }
                case 2 -> { start = validFrom.atTime(13, 0); end = validTo.atTime(17, 0); }
                case 3 -> { start = validFrom.atTime(9, 0); end = validTo.atTime(17, 0); }
                default -> throw new IllegalArgumentException("Невірний вибір часового проміжку.");
            }
        } else {
            start = validFrom.atTime(9, 0);
            end = validTo.atTime(17, 0);
        }

        return new TimeBasedPass(start, end, dayType);
    }

    public static SkiPass createCountBased(LocalDate validFrom, LocalDate validTo, DayType dayType, int credits) {
        LocalDateTime start = validFrom.atTime(9, 0);
        LocalDateTime end = validTo.atTime(17, 0);
        return new CountBasedPass(start, end, dayType, credits);
    }

    public static SkiPass createSeasonPass(LocalDate validFrom, LocalDate validTo) {
        LocalDateTime start = validFrom.atTime(9, 0);
        LocalDateTime end = validTo.atTime(17, 0);
        return new SeasonPass(start, end);
    }
}
