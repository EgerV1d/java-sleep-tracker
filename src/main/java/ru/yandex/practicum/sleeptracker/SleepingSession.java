package ru.yandex.practicum.sleeptracker;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class SleepingSession {
    private final LocalDateTime sleepTime;
    private final LocalDateTime wakeUpTime;
    private final SleepQuality quality;

    private static final int EXPECTED_PARTS_COUNT = 3;

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("dd.MM.yy HH:mm");

    public SleepingSession(LocalDateTime sleepTime, LocalDateTime wakeUpTime, SleepQuality quality) {
        this.sleepTime = sleepTime;
        this.wakeUpTime = wakeUpTime;
        this.quality = quality;
    }

    public LocalDateTime getSleepTime() {
        return sleepTime;
    }

    public LocalDateTime getWakeUpTime() {
        return wakeUpTime;
    }

    public SleepQuality getQuality() {
        return quality;
    }

    public static SleepingSession fromString(String line) {
        try {
            String[] parts = line.split(";");
            if (parts.length != EXPECTED_PARTS_COUNT) {
                throw new IllegalStateException("Не правильный формат строки");
            }

            LocalDateTime sleepTime = LocalDateTime.parse(parts[0].trim(), FORMATTER);
            LocalDateTime wakeUpTime = LocalDateTime.parse(parts[1].trim(), FORMATTER);
            SleepQuality quality = SleepQuality.valueOf(parts[2].trim());

            if (wakeUpTime.isBefore(sleepTime)) {
                System.err.println("ПРЕДУПРЕЖДЕНИЕ: Время пробуждения раньше времени засыпания" + line);
            }

            return new SleepingSession(sleepTime, wakeUpTime, quality);
        } catch (Exception e) {
            throw new RuntimeException("Ошибка парсинга");
        }
    }
}
