package ru.yandex.practicum.sleeptracker;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class SleepTrackerApp {


    private final List<SleepAnalysisFunction> analysisFunctions = new ArrayList<>();

    public List<SleepAnalysisFunction> getAnalysisFunctions() {
        return analysisFunctions;
    }

    public SleepTrackerApp() {
        registerFunction();
    }

    private void registerFunction() {
        analysisFunctions.add(new TotalSessionsFunction());
        analysisFunctions.add(new MinSessionDurationFunction());
        analysisFunctions.add(new MaxSessionDurationFunction());
        analysisFunctions.add(new AverageSessionDurationFunction());
        analysisFunctions.add(new BadSessionsCountFunction());
        analysisFunctions.add(new SleeplessNightsFunction());
        analysisFunctions.add(new ChronotypeFunction());
    }

    public List<SleepingSession> loadSessions(String filePath) throws IOException {
        Path path = Paths.get(filePath);
        return Files.lines(path)
                .filter(line -> !line.trim().isEmpty())
                .map(SleepingSession::fromString)
                .toList();
    }

    public static void main(String[] args) {

        String filePath = args[0];
        SleepTrackerApp app = new SleepTrackerApp();

        try {
            List<SleepingSession> sessions = app.loadSessions(filePath);

            app.analysisFunctions.stream()
                    .map(f -> f.apply(sessions))
                    .forEach(System.out::println);
        } catch (IOException e) {
            System.err.println("Ошибка чтения файла " + e.getMessage());
        } catch (ArrayIndexOutOfBoundsException e) {
            System.err.println("Не указан путь к файлу");
        }
    }
}