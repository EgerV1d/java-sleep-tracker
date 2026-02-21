package ru.yandex.practicum.sleeptracker;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TotalSessionsFunctionTest {

    private TotalSessionsFunction totalSessionsFunction;
    private static List<SleepingSession> sessions;
    private static final String FILE_PATH = "src/main/resources/sleep_log.txt";

    @BeforeAll
    static void loadSessions() throws IOException {

        assertTrue(Files.exists(Paths.get(FILE_PATH)), "Файл не найден");

        sessions = Files.lines(Paths.get(FILE_PATH))
                .map(SleepingSession::fromString)
                .toList();
    }

    @BeforeEach
    void setUp() {
        totalSessionsFunction = new TotalSessionsFunction();
    }

    @Test
    void applyTest() {
        SleepAnalysisResult result = totalSessionsFunction.apply(sessions);

        assertNotNull(result);
        assertTrue((Integer) result.getValue() > 0);
    }

    @Test
    void applyTestResultZero() {
        SleepAnalysisResult result = totalSessionsFunction.apply(List.of());
        assertEquals(0, result.getValue());
    }
}
