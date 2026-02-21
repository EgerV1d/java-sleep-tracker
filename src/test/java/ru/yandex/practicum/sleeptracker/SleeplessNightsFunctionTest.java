package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SleeplessNightsFunctionTest {

    private SleeplessNightsFunction sleeplessNightsFunction;

    @BeforeEach
    void setUp() {
        sleeplessNightsFunction = new SleeplessNightsFunction();
    }

    @Test
    void applyReturnZero() {
        SleepAnalysisResult res = sleeplessNightsFunction.apply(Collections.emptyList());
        assertEquals(0L, res.getValue());
    }

    @Test
    void applyRegularSleep() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2026, 2, 1, 23, 0),
                        LocalDateTime.of(2026, 2, 2, 7, 0),
                        SleepQuality.GOOD
                ),
                new SleepingSession(
                        LocalDateTime.of(2026, 2, 2, 22, 30),
                        LocalDateTime.of(2026, 2, 3, 6, 30),
                        SleepQuality.NORMAL
                ),
                new SleepingSession(
                        LocalDateTime.of(2026, 2, 3, 23, 15),
                        LocalDateTime.of(2026, 2, 4, 8, 0),
                        SleepQuality.GOOD
                )
        );

        SleepAnalysisResult res = sleeplessNightsFunction.apply(sessions);
        assertEquals(0L, res.getValue());
    }

    @Test
    void applyOneSleeplessNight() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2026, 2, 1, 23, 0),
                        LocalDateTime.of(2026, 2, 2, 7, 0),
                        SleepQuality.GOOD
                ),
                new SleepingSession(
                        LocalDateTime.of(2026, 2, 3, 22, 0),
                        LocalDateTime.of(2026, 2, 4, 6, 30),
                        SleepQuality.NORMAL
                )
        );

        SleepAnalysisResult res = sleeplessNightsFunction.apply(sessions);
        assertEquals(1L, res.getValue());
    }

    @Test
    void applyLateSleep() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2026, 2, 2, 2, 0),
                        LocalDateTime.of(2026, 2, 2, 7, 0),
                        SleepQuality.NORMAL
                )
        );

        SleepAnalysisResult res = sleeplessNightsFunction.apply(sessions);
        assertEquals(0L, res.getValue());
    }

    @Test
    void applySleepAfter6am() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2026, 2, 2, 7, 0),
                        LocalDateTime.of(2026, 2, 2, 15, 0),
                        SleepQuality.GOOD
                )
        );

        SleepAnalysisResult result = sleeplessNightsFunction.apply(sessions);
        assertEquals(1L, result.getValue());
    }
}
