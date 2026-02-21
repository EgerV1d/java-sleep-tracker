package ru.yandex.practicum.sleeptracker;

import java.time.Duration;
import java.util.List;

public class MinSessionDurationFunction implements SleepAnalysisFunction {

    @Override
    public SleepAnalysisResult apply(List<SleepingSession> sessions) {

        if (sessions.isEmpty()) {
            return new SleepAnalysisResult("Минимальная продолжительность сна ", "0 минут");
        }

        long minDuration = sessions.stream()
                .mapToLong(session -> Duration.between(session.getSleepTime(),
                        session.getWakeUpTime()).toMinutes())
                .min()
                .orElse(0);
        return new SleepAnalysisResult("Минимальная продолжительность сна", minDuration + " минут");
    }
}
