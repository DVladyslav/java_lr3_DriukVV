package mt_lr3.main.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class SeasonPass extends SkiPass {

    public SeasonPass(LocalDateTime start, LocalDateTime end) {
        super(PassType.SEASON, start, end);
    }
    public SeasonPass(UUID id, LocalDateTime start, LocalDateTime end, boolean blocked) {
        super(id, PassType.SEASON, start, end, blocked);
    }

    @Override
    protected boolean extraValidityCheck(LocalDateTime now) {
        int hour = now.getHour();
        return hour >= 9 && hour <= 17;
    }

    @Override
    public boolean use(LocalDateTime now) {
        return isValidAt(now);
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
