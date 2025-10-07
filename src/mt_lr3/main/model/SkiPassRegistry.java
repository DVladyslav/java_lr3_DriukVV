package mt_lr3.main.model;

import java.io.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class SkiPassRegistry {
    private static final Logger logger = Logger.getLogger(SkiPassRegistry.class.getName());
    private final Map<UUID, SkiPass> registry = new HashMap<>();
    private int allowedCount = 0;
    private int deniedCount = 0;
    private final Map<PassType, Integer> allowedByType = new HashMap<>();
    private final Map<PassType, Integer> deniedByType = new HashMap<>();
    private final File registryDir = new File("registry");
    private final File passesFile = new File(registryDir, "passes.txt");
    private final File logDir = new File(registryDir, "logs");
    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd.MM.yyyy");
    private final DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");

    public SkiPassRegistry() {
        if (!registryDir.exists() && !registryDir.mkdirs())
            logger.warning("Не вдалося створити директорію: " + registryDir.getAbsolutePath());
        if (!logDir.exists() && !logDir.mkdirs())
            logger.warning("Не вдалося створити директорію: " + logDir.getAbsolutePath());
        try {
            if (!passesFile.exists()) passesFile.createNewFile();
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Помилка створення passes.txt", e);
        }
    }

    public void loadRegistry() throws IOException {
        try (BufferedReader br = new BufferedReader(new FileReader(passesFile))) {
            String line = br.readLine();
            if (line == null || !line.contains("UUID")) return;

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length < 7) continue;

                UUID id = UUID.fromString(parts[0]);
                PassType type = PassType.valueOf(parts[1]);

                LocalDateTime validFrom = parseDateTime(parts[2]);
                LocalDateTime validTo = parseDateTime(parts[3]);

                boolean blocked = Boolean.parseBoolean(parts[4]);
                DayType dayType = parts[5].isEmpty() ? null : DayType.valueOf(parts[5]);
                int credits = parts[6].isEmpty() ? 0 : Integer.parseInt(parts[6]);

                SkiPass pass;
                switch (type) {
                    case TIME_BASED -> pass = new TimeBasedPass(id, validFrom, validTo, blocked, dayType);
                    case COUNT_BASED -> pass = new CountBasedPass(id, validFrom, validTo, blocked, dayType, credits);
                    case SEASON -> pass = new SeasonPass(id, validFrom, validTo, blocked);
                    default -> throw new IllegalArgumentException("Unknown type");
                }

                registry.put(id, pass);
            }
        }
    }

    public void saveRegistry() throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(passesFile))) {
            bw.write("UUID,PassType,ValidFrom,ValidTo,Blocked,DayType,Credits");
            bw.newLine();
            for (SkiPass pass : registry.values()) {
                String dayType = pass instanceof TimeBasedPass tbp ? tbp.getDayType().name()
                        : pass instanceof CountBasedPass cbp ? cbp.getDayType().name() : "";
                int credits = pass instanceof CountBasedPass cbp ? cbp.getCredits() : 0;
                bw.write(String.format("%s,%s,%s,%s,%s,%s,%d",
                        pass.getId(), pass.getPassType(), pass.getValidFrom(), pass.getValidTo(),
                        pass.isBlocked(), dayType, credits));
                bw.newLine();
            }
        }
    }

    public void issuePass(SkiPass pass) {
        registry.put(pass.getId(), pass);
        try {
            saveRegistry();
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Помилка під час оновлення реєстру", e);
        }
    }

    public void blockPass(UUID id) {
        SkiPass pass = registry.get(id);
        if (pass != null) {
            pass.block();
            try {
                saveRegistry();
                loadRegistry();
            } catch (IOException e) {
                logger.log(Level.SEVERE, "Помилка під час оновлення реєстру", e);
            }
        }
    }

    public void unblockPass(UUID id) {
        SkiPass pass = registry.get(id);
        if (pass != null) {
            pass.unblock();
            try {
                saveRegistry();
                loadRegistry();
            } catch (IOException e) {
                logger.log(Level.SEVERE, "Помилка під час оновлення реєстру", e);
            }
        }
    }

    public boolean tryAccessWithStats(SkiPass pass, LocalDateTime now) {
        if (pass == null) return false;
        boolean allowed = tryAccess(pass.getId(), now);
        logAccess(pass.getId(), pass.getPassType(), allowed, pass, now);
        if (allowed) {
            allowedCount++;
            allowedByType.put(pass.getPassType(), allowedByType.getOrDefault(pass.getPassType(), 0) + 1);
        } else {
            deniedCount++;
            deniedByType.put(pass.getPassType(), deniedByType.getOrDefault(pass.getPassType(), 0) + 1);
        }
        return allowed;
    }

    public boolean tryAccess(UUID id, LocalDateTime now) {
        SkiPass pass = registry.get(id);
        if (pass == null) return false;
        return pass.use(now);
    }

    private void logAccess(UUID id, PassType type, boolean allowed, SkiPass pass, LocalDateTime now) {
        String filename = dateFormatter.format(now.toLocalDate()) + ".txt";
        File logFile = new File(logDir, filename);
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(logFile, true))) {
            String time = timeFormatter.format(now);
            String result = allowed ? "===УСПІШНО===" : "===ВІДМОВА===";
            String typeStr = type != null ? type.name() : "UNKNOWN";
            String extraInfo = "";
            if (pass instanceof CountBasedPass cbp) extraInfo = " credits=" + cbp.getCredits() + " dayType=" + cbp.getDayType();
            else if (pass instanceof TimeBasedPass tbp) extraInfo = " dayType=" + tbp.getDayType();
            bw.write(String.format("%s %s %s %s %s", time, id, typeStr, extraInfo, result));
            bw.newLine();
        } catch (IOException e) {
            logger.log(Level.SEVERE, "Помилка під час запису логу доступу до ski-pass", e);
        }
    }
    public Statistics calculateStatisticsForDate(LocalDate date) throws IOException {
        List<String> logs = getLogsForDate(date);
        int allowed = 0;
        int denied = 0;
        Map<PassType, Integer> allowedByType = new HashMap<>();
        Map<PassType, Integer> deniedByType = new HashMap<>();

        for (String line : logs) {
            boolean isAllowed = line.contains("===УСПІШНО===");
            PassType type = PassType.UNKNOWN;
            for (PassType t : PassType.values()) {
                if (line.contains(t.name())) {
                    type = t;
                    break;
                }
            }
            if (isAllowed) {
                allowed++;
                allowedByType.put(type, allowedByType.getOrDefault(type, 0) + 1);
            } else {
                denied++;
                deniedByType.put(type, deniedByType.getOrDefault(type, 0) + 1);
            }
        }

        return new Statistics(date, allowed, denied, allowedByType, deniedByType);
    }

    public List<String> getLogsForDate(LocalDate date) throws IOException {
        File logFile = new File(logDir, dateFormatter.format(date) + ".txt");
        if (!logFile.exists()) return Collections.emptyList();
        try (BufferedReader br = new BufferedReader(new FileReader(logFile))) {
            List<String> lines = new ArrayList<>();
            String line;
            while ((line = br.readLine()) != null) lines.add(line);
            return lines;
        }
    }

    public Collection<SkiPass> getAllPasses() {
        return registry.values();
    }

    private LocalDateTime parseDateTime(String text) {
        try {
            return text.contains("T")
                    ? LocalDateTime.parse(text)
                    : LocalDate.parse(text).atStartOfDay();
        } catch (Exception e) {
            logger.log(Level.WARNING, "Помилка при парсингу дати: " + text, e);
            return LocalDateTime.MIN;
        }
    }
}
