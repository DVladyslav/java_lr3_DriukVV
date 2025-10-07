package mt_lr3.main.model;

import java.time.*;
import java.util.UUID;

public class TimeBasedPass extends SkiPass {
    private final DayType dayType;

    public TimeBasedPass(LocalDateTime validFrom, LocalDateTime validTo, DayType dayType) {
        super(PassType.TIME_BASED, validFrom, validTo);
        this.dayType = requireDayType(dayType);
        validateAllowedRange(validFrom, validTo);
        if (!isDayTypeConsistent(validFrom.toLocalDate(), validTo.toLocalDate(), dayType)) {
            throw new IllegalArgumentException("Дати проміжку не відповідають вибраному типу дня (" + dayType + ")");
        }
    }
    public TimeBasedPass(UUID id, LocalDateTime validFrom, LocalDateTime validTo, boolean blocked, DayType dayType) {
        super(id, PassType.TIME_BASED, validFrom, validTo, blocked);
        this.dayType = requireDayType(dayType);
    }

    private static DayType requireDayType(DayType type) {
        if (type == null) throw new IllegalArgumentException("dayType не може бути null");
        return type;
    }
    private boolean isDayTypeConsistent(LocalDate from, LocalDate to, DayType dayType) {
        for (LocalDate date = from; !date.isAfter(to); date = date.plusDays(1)) {
            DayOfWeek dow = date.getDayOfWeek();
            boolean isWeekend = (dow == DayOfWeek.SATURDAY || dow == DayOfWeek.SUNDAY);
            if ((dayType == DayType.WORKDAY && isWeekend) || (dayType == DayType.WEEKEND && !isWeekend)) {
                return false;
            }
        }
        return true;
    }
    private void validateAllowedRange(LocalDateTime from, LocalDateTime to) {
        DayOfWeek startDay = from.getDayOfWeek();
        DayOfWeek endDay = to.getDayOfWeek();
        if (to.isBefore(from))
            throw new IllegalArgumentException("validTo не може бути раніше validFrom");
        int startHour = from.getHour();
        int endHour = to.getHour();
        if (!isAllowedInterval(startDay, startHour, endDay, endHour)) {
            throw new IllegalArgumentException("Недопустимий часовий проміжок для " + startDay + " → " + endDay);
        }
    }
    private boolean isAllowedInterval(DayOfWeek startDay, int startHour, DayOfWeek endDay, int endHour) {
        if (startHour < 9 || endHour > 17) return false;
        boolean halfOrFullDay = (
                startDay == endDay && (
                        (startHour == 9 && endHour == 13) ||
                                (startHour == 13 && endHour == 17) ||
                                (startHour == 9 && endHour == 17)
                )
        );
        return switch (startDay) {
            case MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY ->
                    isValidWorkInterval(startDay, startHour, endDay, endHour, halfOrFullDay);
            case SATURDAY, SUNDAY ->
                    isValidWeekendInterval(startDay, startHour, endDay, endHour, halfOrFullDay);
        };
    }
    private boolean isValidWorkInterval(DayOfWeek startDay, int startHour, DayOfWeek endDay, int endHour, boolean halfOrFullDay) {
        boolean twoDays = (endDay == startDay.plus(1) && startHour == 9 && endHour == 17);
        boolean fiveDays = (endDay == DayOfWeek.FRIDAY && startHour == 9 && endHour == 17);
        return switch (startDay) {
            case MONDAY -> halfOrFullDay || twoDays || fiveDays;
            case TUESDAY, WEDNESDAY, THURSDAY -> halfOrFullDay || twoDays;
            case FRIDAY -> halfOrFullDay;
            default -> false;
        };
    }
    private boolean isValidWeekendInterval(DayOfWeek startDay, int startHour, DayOfWeek endDay, int endHour, boolean halfOrFullDay) {
        boolean twoDays = (startDay == DayOfWeek.SATURDAY && endDay == DayOfWeek.SUNDAY && startHour == 9 && endHour == 17);
        return switch (startDay) {
            case SATURDAY -> halfOrFullDay || twoDays;
            case SUNDAY -> halfOrFullDay;
            default -> false;
        };
    }

    @Override
    protected boolean extraValidityCheck(LocalDateTime now) {
        int hour = now.getHour();
        if (hour < 9 || hour > 17) return false;
        DayOfWeek dow = now.getDayOfWeek();
        boolean isWeekend = (dow == DayOfWeek.SATURDAY || dow == DayOfWeek.SUNDAY);
        return (dayType != DayType.WORKDAY || !isWeekend) && (dayType != DayType.WEEKEND || isWeekend);
    }

    public DayType getDayType() {
        return dayType;
    }

    @Override
    public boolean use(LocalDateTime now) {
        return isValidAt(now);
    }

    @Override
    public String toString() {
        String base = super.toString();
        return base.substring(0, base.length() - 1) + String.format(", dayType=%s]", dayType);
    }
}
