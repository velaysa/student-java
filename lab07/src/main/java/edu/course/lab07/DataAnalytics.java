package edu.course.lab07;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class DataAnalytics {

    // 1. Фильтрация по статусу
    public List<Observation> filterByStatus(
            List<Observation> observations, String status) {

        return observations.stream()
                .filter(o -> o.status().equals(status))
                .toList();
    }

    // 2. Нормализация и сортировка меток
    public List<String> sortedLabels(
            List<Observation> observations) {

        return observations.stream()
                .map(o -> o.label().trim().toLowerCase(Locale.ROOT))
                .sorted()
                .toList();
    }

    // 3. Подсчёт наблюдений по источникам
    public Map<String, Long> countBySource(
            List<Observation> observations) {

        return observations.stream()
                .collect(Collectors.groupingBy(
                        Observation::source,
                        Collectors.counting()
                ));
    }

    // 4. Наблюдение с максимальным числом признаков
    public Optional<Observation> maxFeatureCount(
            List<Observation> observations) {

        return observations.stream()
                .max(Comparator.comparingInt(
                        Observation::featureCount
                ));
    }

    // 5. Сортировка по двум ключам
    public List<Observation> sortObservations(
            List<Observation> observations) {

        return observations.stream()
                .sorted(Comparator
                        .comparingInt(Observation::featureCount)
                        .thenComparing(Observation::label))
                .toList();
    }

    // Дополнительное задание
    public Map<String, Double> averageFeaturesBySource(
            List<Observation> observations) {

        return observations.stream()
                .collect(Collectors.groupingBy(
                        Observation::source,
                        Collectors.averagingInt(
                                Observation::featureCount
                        )
                ));
    }
}