package ru.yandex.practicum.sleeptracker;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.util.List;
import java.util.stream.IntStream;

public class SleeplessNightsFunction implements SleepAnalysisFunction {

    private static final LocalTime NIGHT_START = LocalTime.of(0, 0);
    private static final LocalTime NIGHT_END = LocalTime.of(6, 0);

    @Override
    public SleepAnalysisResult apply(List<SleepingSession> sessions) {

        if (sessions.isEmpty()) {
            return new SleepAnalysisResult("Количество бессонных ночей", 0L);
        }

        LocalDateTime firstSession = sessions.get(0).getSleepTime();
        LocalDateTime lastSession = sessions.get(sessions.size() - 1).getWakeUpTime();

        List<LocalDate> nights = getNightInPeriod(firstSession, lastSession);

        long nightsWithSleep = nights.stream()
                .filter(night -> hasSleepDuringNight(sessions, night))
                .count();

        long sleeplessNight = nights.size() - nightsWithSleep;
        return new SleepAnalysisResult("Количество бессонных ночей", sleeplessNight);
    }

    private List<LocalDate> getNightInPeriod(LocalDateTime start, LocalDateTime end) {

        LocalDate startDate = start.toLocalDate();
        LocalDate endDate = end.toLocalDate();

        if (start.toLocalTime().isAfter(LocalTime.NOON)) {
            startDate = startDate.plusDays(1);
        }

        if (end.toLocalTime().isBefore(LocalTime.NOON)) {
            endDate = endDate.minusDays(1);
        }

        Period period = Period.between(startDate, endDate.plusDays(1));
        int totalDays = period.getDays();

        return IntStream.range(0, totalDays)
                .mapToObj(startDate::plusDays)
                .toList();

    }

    private boolean hasSleepDuringNight(List<SleepingSession> sessions, LocalDate night) {

        LocalDateTime nightStart = night.atTime(NIGHT_START);
        LocalDateTime nightEnd = night.atTime(NIGHT_END);

        return sessions.stream().anyMatch(session -> isDuringNight(session, nightStart, nightEnd));
    }

    private boolean isDuringNight(SleepingSession session, LocalDateTime nightStart, LocalDateTime nightEnd) {

        LocalDateTime sessionStart = session.getSleepTime();
        LocalDateTime sessionEnd = session.getWakeUpTime();

        return (sessionStart.isBefore(nightEnd) && sessionEnd.isAfter(nightStart));
    }
}
