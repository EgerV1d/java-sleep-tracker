package ru.yandex.practicum.sleeptracker;

import java.time.Duration;
import java.util.List;

public class AverageSessionDurationFunction implements SleepAnalysisFunction {
    @Override
    public SleepAnalysisResult apply(List<SleepingSession> sessions) {

        if (sessions.isEmpty()) {
            return new SleepAnalysisResult("Средняя продолжительность сна ", "0 минут");
        }

        double avgDuration = sessions.stream()
                .mapToLong(session -> Duration.between(session.getSleepTime(),
                        session.getWakeUpTime()).toMinutes())
                .average()
                .orElse(0);
        long roundedAvg = Math.round(avgDuration);
        return new SleepAnalysisResult("Средняя продолжительность сна", roundedAvg + " минут");
    }
}
