package mt_lr3.main.model;

import java.time.LocalDateTime;
import java.util.UUID;

public abstract class SkiPass {
    protected final UUID id;
    protected final PassType passType;
    protected final LocalDateTime validFrom;
    protected final LocalDateTime validTo;
    protected boolean blocked;

    public SkiPass(PassType passType, LocalDateTime validFrom, LocalDateTime validTo) {
        this(UUID.randomUUID(), passType, validFrom, validTo, false);
    }

    public SkiPass(UUID id, PassType passType, LocalDateTime validFrom, LocalDateTime validTo, boolean blocked) {
        if (id == null) throw new IllegalArgumentException("id не може бути null");
        if (passType == null) throw new IllegalArgumentException("passType не може бути null");
        if (validFrom == null || validTo == null) throw new IllegalArgumentException("validFrom і validTo не можуть бути null");
        if (validTo.isBefore(validFrom)) throw new IllegalArgumentException("validTo не може бути раніше validFrom");
        this.id = id;
        this.passType = passType;
        this.validFrom = validFrom;
        this.validTo = validTo;
        this.blocked = blocked;
    }

    public UUID getId() { return id; }
    public PassType getPassType() { return passType; }
    public LocalDateTime getValidFrom() { return validFrom; }
    public LocalDateTime getValidTo() { return validTo; }
    public boolean isBlocked() { return blocked; }

    public void block() { this.blocked = true; }
    public void unblock() { this.blocked = false; }

    public final boolean isValidAt(LocalDateTime now) {
        if (now == null) throw new IllegalArgumentException("now не може бути null");
        if (blocked) return false;
        if (now.isBefore(validFrom) || now.isAfter(validTo)) return false;
        return extraValidityCheck(now);
    }

    protected abstract boolean extraValidityCheck(LocalDateTime now);
    public abstract boolean use(LocalDateTime now);

    @Override
    public String toString() {
        return String.format("%s[id=%s, type=%s, validFrom=%s, validTo=%s, blocked=%s]",
                this.getClass().getSimpleName(),
                id, passType, validFrom, validTo, blocked);
    }
}

