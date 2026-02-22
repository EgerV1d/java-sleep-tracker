package ru.yandex.practicum.sleeptracker;

import java.util.List;

public class BadSessionsCountFunction implements SleepAnalysisFunction {

    @Override
    public SleepAnalysisResult apply(List<SleepingSession> sessions) {
        long badSessionsCount = sessions.stream()
                .filter(session -> session.getQuality() == SleepQuality.BAD)
                .count();
        return new SleepAnalysisResult("Количество ночей с плохим качеством сна", badSessionsCount);
    }
}

