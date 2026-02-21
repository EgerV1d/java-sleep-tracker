package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class ChronotypeFunctionTest {

    @Test
    void shouldIdentifyOwl() {
        SleepingSession session = new SleepingSession(
                LocalDateTime.of(2026, 2, 1, 23, 30),
                LocalDateTime.of(2026, 2, 2, 9, 30),
                SleepQuality.NORMAL
        );

        ChronotypeFunction chronotypeFunction = new ChronotypeFunction();
        SleepAnalysisResult res = chronotypeFunction.apply(List.of(session));
        assertEquals("сова", res.getValue());
    }

    @Test
    void shouldIdentifyLark() {
        SleepingSession session = new SleepingSession(
                LocalDateTime.of(2026, 2, 1, 21, 30),
                LocalDateTime.of(2026, 2, 2, 6, 30),
                SleepQuality.NORMAL
        );

        ChronotypeFunction chronotypeFunction = new ChronotypeFunction();
        SleepAnalysisResult res = chronotypeFunction.apply(List.of(session));
        assertEquals("жаворонок", res.getValue());
    }

    @Test
    void shouldReturnPigeonWhenTie() {
        SleepingSession session1 = new SleepingSession(
                LocalDateTime.of(2026, 2, 1, 23, 30),
                LocalDateTime.of(2026, 2, 2, 9, 30),
                SleepQuality.NORMAL
        );

        SleepingSession session2 = new SleepingSession(
                LocalDateTime.of(2026, 2, 2, 21, 30),
                LocalDateTime.of(2026, 2, 3, 6, 30),
                SleepQuality.NORMAL
        );

        ChronotypeFunction function = new ChronotypeFunction();
        SleepAnalysisResult result = function.apply(List.of(session1, session2));
        assertEquals("голубь", result.getValue());
    }
}
