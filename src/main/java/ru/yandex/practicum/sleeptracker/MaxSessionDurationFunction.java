package ru.yandex.practicum.sleeptracker;

import java.time.Duration;
import java.util.List;

public class MaxSessionDurationFunction implements SleepAnalysisFunction {

    @Override
    public SleepAnalysisResult apply(List<SleepingSession> sessions) {

        if (sessions.isEmpty()) {
            return new SleepAnalysisResult("Максимальная продолжительность сна ", "0 минут");
        }

        long maxDuration = sessions.stream()
                .mapToLong(session -> Duration.between(session.getSleepTime(),
                        session.getWakeUpTime()).toMinutes())
                .max()
                .orElse(0);
        return new SleepAnalysisResult("Максимальная продолжительность сна", maxDuration + " минут");
    }
}
