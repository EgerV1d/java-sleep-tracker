package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class MaxSessionDurationFunctionTest {

    private MaxSessionDurationFunction maxSessionDurationFunction;

    @BeforeEach
    void setUp() {
        maxSessionDurationFunction = new MaxSessionDurationFunction();
    }

    @Test
    void maxDurationZero() {
        SleepAnalysisResult res = maxSessionDurationFunction.apply(Collections.emptyList());
        assertEquals("0 минут", res.getValue());
    }

    @Test
    void maxDurationThreeSessions() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2026, 2, 1, 23, 0),
                        LocalDateTime.of(2026, 2, 2, 7, 0),
                        SleepQuality.GOOD
                ),
                new SleepingSession(
                        LocalDateTime.of(2026, 2, 2, 14, 0),
                        LocalDateTime.of(2026, 2, 2, 15, 0),
                        SleepQuality.BAD
                ),
                new SleepingSession(
                        LocalDateTime.of(2026, 2, 2, 23, 0),
                        LocalDateTime.of(2026, 2, 3, 6, 0),
                        SleepQuality.NORMAL
                )
        );
        SleepAnalysisResult res = maxSessionDurationFunction.apply(sessions);
        assertEquals("480 минут", res.getValue());
    }

    @Test
    void maxDurationSameSessions() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2026, 2, 1, 23, 0),
                        LocalDateTime.of(2026, 2, 2, 7, 0),
                        SleepQuality.GOOD
                ),
                new SleepingSession(
                        LocalDateTime.of(2026, 2, 2, 23, 0),
                        LocalDateTime.of(2026, 2, 3, 7, 0),
                        SleepQuality.GOOD
                )
        );
        SleepAnalysisResult res = maxSessionDurationFunction.apply(sessions);
        assertEquals("480 минут", res.getValue());
    }
}
