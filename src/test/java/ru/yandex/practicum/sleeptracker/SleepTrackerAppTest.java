package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SleepTrackerAppTest {

    @Test
    void registerFunctionTest() {
        SleepTrackerApp sleepTrackerApp = new SleepTrackerApp();
        assertEquals(7, sleepTrackerApp.getAnalysisFunctions().size());

        List<String> expectedFunctions = List.of(
                "TotalSessionsFunction",
                "MinSessionDurationFunction",
                "MaxSessionDurationFunction",
                "AverageSessionDurationFunction",
                "BadSessionsCountFunction",
                "SleeplessNightsFunction",
                "ChronotypeFunction"
        );

        List<String> actualFunctions = sleepTrackerApp.getAnalysisFunctions().stream()
                .map(f -> f.getClass().getSimpleName())
                .toList();
        assertTrue(actualFunctions.containsAll(expectedFunctions));
    }
}