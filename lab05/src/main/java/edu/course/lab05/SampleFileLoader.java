package edu.course.lab05;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public final class SampleFileLoader {

    private static final String HEADER =
            "id;label;source;featureCount;status";

    public LoadResult load(Path path) {

        List<DataSample> samples = new ArrayList<>();
        List<ValidationError> errors = new ArrayList<>();

        List<String> lines;

        // Чтение файла
        try {
            lines = Files.readAllLines(
                    path, StandardCharsets.UTF_8
            );
        } catch (IOException e) {
            throw new DataLoadingException(
                    "Cannot read " + path, e
            );
        }

        // Проверка заголовка
        if (lines.isEmpty() || !HEADER.equals(lines.get(0))) {
            errors.add(new ValidationError(
                    1, "header", "Invalid header"
            ));
            return new LoadResult(samples, errors);
        }

        // Обработка строк
        for (int i = 1; i < lines.size(); i++) {

            String line = lines.get(i);
            int lineNumber = i + 1;

            if (line.isBlank()) {
                continue;
            }

            String[] fields = line.split(";", -1);

            // Проверка количества полей
            if (fields.length != 5) {
                errors.add(new ValidationError(
                        lineNumber, "row",
                        "Invalid number of fields"
                ));
                continue;
            }

            String id = fields[0].trim();
            String label = fields[1].trim();
            String source = fields[2].trim();
            String count = fields[3].trim();
            String statusText = fields[4].trim();

            // Проверка пустых полей
            String[] names = {
                    "id", "label", "source",
                    "featureCount", "status"
            };

            boolean hasEmptyField = false;

            for (int j = 0; j < fields.length; j++) {
                if (fields[j].isBlank()) {
                    errors.add(new ValidationError(
                            lineNumber, names[j],
                            "Empty field"
                    ));
                    hasEmptyField = true;
                }
            }

            if (hasEmptyField) {
                continue;
            }

            // Проверка числа
            int featureCount;

            try {
                featureCount = Integer.parseInt(count);
            } catch (NumberFormatException e) {
                errors.add(new ValidationError(
                        lineNumber, "featureCount",
                        "Invalid number"
                ));
                continue;
            }

            // Проверка предметного ограничения
            if (featureCount <= 0) {
                errors.add(new ValidationError(
                        lineNumber, "featureCount",
                        "Must be positive"
                ));
                continue;
            }

            // Проверка статуса
            SampleStatus status;

            try {
                status = SampleStatus.valueOf(statusText);
            } catch (IllegalArgumentException e) {
                errors.add(new ValidationError(
                        lineNumber, "status",
                        "Unknown status"
                ));
                continue;
            }

            // Создание корректного объекта
            samples.add(new DataSample(
                    id, label, source,
                    featureCount, status
            ));
        }

        return new LoadResult(samples, errors);
    }
}