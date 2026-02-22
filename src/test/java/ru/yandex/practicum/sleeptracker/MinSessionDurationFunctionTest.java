package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MinSessionDurationFunctionTest {

    private MinSessionDurationFunction minSessionDurationFunction;

    @BeforeEach
    void setUp() {
        minSessionDurationFunction = new MinSessionDurationFunction();
    }

    @Test
    void minDurationZero() {
        SleepAnalysisResult res = minSessionDurationFunction.apply(Collections.emptyList());
        assertEquals("0 минут", res.getValue());
    }

    @Test
    void minDurationThreeSessions() {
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
        SleepAnalysisResult res = minSessionDurationFunction.apply(sessions);
        assertEquals("60 минут", res.getValue());
    }

    @Test
    void minDurationSameSessions() {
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
        SleepAnalysisResult res = minSessionDurationFunction.apply(sessions);
        assertEquals("480 минут", res.getValue());
    }
}
