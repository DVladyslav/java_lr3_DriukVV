package mt_lr3.main.model;

import java.time.*;
import java.util.UUID;

public class CountBasedPass extends SkiPass {
    private final DayType dayType;
    private int credits;

    public CountBasedPass(LocalDateTime start, LocalDateTime end, DayType dayType, int credits) {
        super(PassType.COUNT_BASED, start, end);
        validate(dayType, credits);
        this.dayType = dayType;
        this.credits = credits;
    }
    public CountBasedPass(UUID id, LocalDateTime start, LocalDateTime end, boolean blocked, DayType dayType, int credits) {
        super(id, PassType.COUNT_BASED, start, end, blocked);
        this.dayType = dayType;
        this.credits = credits;
    }

    private void validate(DayType dayType, int credits) {
        if (dayType == null) throw new IllegalArgumentException("dayType не може бути null");
        if (!(credits == 10 || credits == 20 || credits == 50 || credits == 100))
            throw new IllegalArgumentException("credits має бути 10, 20, 50 або 100");
    }

    @Override
    protected boolean extraValidityCheck(LocalDateTime now) {
        int hour = now.getHour();
        if (hour < 9 || hour > 17) return false;
        DayOfWeek dow = now.getDayOfWeek();
        boolean isWeekend = (dow == DayOfWeek.SATURDAY || dow == DayOfWeek.SUNDAY);
        if ((dayType == DayType.WORKDAY && isWeekend) || (dayType == DayType.WEEKEND && !isWeekend)) {
            return false;
        }
        return credits > 0;
    }

    @Override
    public boolean use(LocalDateTime now) {
        if (!isValidAt(now)) return false;
        credits--;
        return true;
    }

    public int getCredits() { return credits; }
    public DayType getDayType() { return dayType; }

    public String toString() {
        String base = super.toString();
        return base.substring(0, base.length() - 1) + String.format(", dayType=%s, credits=%d]", dayType, credits);
    }
}
