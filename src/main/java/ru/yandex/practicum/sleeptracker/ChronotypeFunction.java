package ru.yandex.practicum.sleeptracker;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ChronotypeFunction implements SleepAnalysisFunction {

    private static final LocalTime OWL_SLEEP = LocalTime.of(23, 0);
    private static final LocalTime OWL_WAKE = LocalTime.of(9, 0);
    private static final LocalTime LARK_SLEEP = LocalTime.of(22, 0);
    private static final LocalTime LARK_WAKE = LocalTime.of(7, 0);

    @Override
    public SleepAnalysisResult apply(List<SleepingSession> sessions) {

        if (sessions.isEmpty()) {
            return new SleepAnalysisResult("Хронотип не определен. ", "Нет данных");
        }

        List<Chronotype> chronotypes = sessions.stream()
                .filter(this::isNight)
                .map(this::determineChronotype)
                .toList();

        Map<Chronotype, Long> chronotypeCounts = chronotypes.stream()
                .collect(Collectors.groupingBy(chronotype -> chronotype, Collectors.counting()));

        Chronotype result = chronotypeCounts.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse(Chronotype.PIGEON);

        long maxCount = chronotypeCounts.getOrDefault(result, 0L);
        boolean hasTie = chronotypeCounts.values().stream()
                .filter(chronotypeCount -> chronotypeCount.equals(maxCount))
                .count() > 1;

        if (hasTie) {
            result = Chronotype.PIGEON;
        }
        return new SleepAnalysisResult("Хронотип пользователя", result.getDisplayName());
    }

    private boolean isNight(SleepingSession session) {
        LocalDateTime sleepTime = session.getSleepTime();
        LocalDateTime wakeTime = session.getWakeUpTime();

        List<LocalDate> datesToCheck = List.of(
                sleepTime.toLocalDate(),
                sleepTime.toLocalDate().plusDays(1)
        );
        return datesToCheck.stream()
                .map(date -> {
                    LocalDateTime nightStart = date.atTime(0, 0);
                    LocalDateTime nightEnd = date.atTime(6, 0);
                    return new Object[]{nightStart, nightEnd};
                })
                .anyMatch(nightInterval -> {
                    LocalDateTime nightStart = (LocalDateTime) nightInterval[0];
                    LocalDateTime nightEnd = (LocalDateTime) nightInterval[1];
                    return sleepTime.isBefore(nightEnd) && wakeTime.isAfter(nightStart);
                });
    }

    private Chronotype determineChronotype(SleepingSession session) {

        LocalTime sleepTime = session.getSleepTime().toLocalTime();
        LocalTime wakeUptime = session.getWakeUpTime().toLocalTime();

        if (sleepTime.isAfter(OWL_SLEEP) && wakeUptime.isAfter(OWL_WAKE)) {
            return Chronotype.OWL;
        } else if (sleepTime.isBefore(LARK_SLEEP) && wakeUptime.isBefore(LARK_WAKE)) {
            return Chronotype.LARK;
        } else {
            return Chronotype.PIGEON;
        }
    }
}
