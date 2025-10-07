package mt_lr3.main.model;

import java.time.LocalDate;
import java.util.Map;

public record Statistics(
        LocalDate date,
        int allowed,
        int denied,
        Map<PassType, Integer> allowedByType,
        Map<PassType, Integer> deniedByType
) {}
