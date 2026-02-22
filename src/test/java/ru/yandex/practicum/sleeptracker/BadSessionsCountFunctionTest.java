package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BadSessionsCountFunctionTest {

    private BadSessionsCountFunction badSessionsCountFunction;

    @BeforeEach
    void setUp() {
        badSessionsCountFunction = new BadSessionsCountFunction();
    }

    @Test
    void badSessionsEmpty() {
        SleepAnalysisResult res = badSessionsCountFunction.apply(Collections.emptyList());
        assertEquals(0L, res.getValue());
    }

    @Test
    void badSessionsZero() {
        List<SleepingSession> sessions = List.of(
                new SleepingSession(
                        LocalDateTime.of(2026, 2, 1, 23, 0),
                        LocalDateTime.of(2026, 2, 2, 7, 0),
                        SleepQuality.GOOD
                ),
                new SleepingSession(
                        LocalDateTime.of(2026, 2, 2, 23, 0),
                        LocalDateTime.of(2026, 2, 3, 6, 0),
                        SleepQuality.NORMAL
                )
        );
        SleepAnalysisResult res = badSessionsCountFunction.apply(sessions);
        assertEquals(0L, res.getValue());
    }

    @Test
    void badSessionsTwo() {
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
                        LocalDateTime.of(2026, 2, 2, 4, 0),
                        LocalDateTime.of(2026, 2, 3, 6, 0),
                        SleepQuality.BAD
                )
        );
        SleepAnalysisResult res = badSessionsCountFunction.apply(sessions);
        assertEquals(2L, res.getValue());
    }
}
