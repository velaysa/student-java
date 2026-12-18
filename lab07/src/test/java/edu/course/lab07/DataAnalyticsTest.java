package edu.course.lab07;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class DataAnalyticsTest {

    private final DataAnalytics analytics = new DataAnalytics();

    private final Observation a =
            new Observation("ACTIVE", "CSV", "Dog", 10);

    private final Observation b =
            new Observation("INACTIVE", "API", "Cat", 5);

    private final Observation c =
            new Observation("ACTIVE", "CSV", "Bird", 10);

    private final Observation d =
            new Observation("ACTIVE", "API", "Fish", 20);

    private final List<Observation> data =
            List.of(a, b, c, d);

    @Test
    void testFilterByStatus() {
        assertEquals(
                List.of(a, c, d),
                analytics.filterByStatus(data, "ACTIVE")
        );
    }

    @Test
    void testEmptyFilterResult() {
        assertTrue(
                analytics.filterByStatus(data, "UNKNOWN").isEmpty()
        );
    }

    @Test
    void testSortedLabels() {
        assertEquals(
                List.of("bird", "cat", "dog", "fish"),
                analytics.sortedLabels(data)
        );
    }

    @Test
    void testCountBySource() {
        assertEquals(
                Map.of("CSV", 2L, "API", 2L),
                analytics.countBySource(data)
        );
    }

    @Test
    void testMaxFeatureCount() {
        assertEquals(
                Optional.of(d),
                analytics.maxFeatureCount(data)
        );
    }

    @Test
    void testSortObservations() {
        assertEquals(
                List.of(b, c, a, d),
                analytics.sortObservations(data)
        );
    }

    @Test
    void testAverageFeaturesBySource() {
        assertEquals(
                Map.of("CSV", 10.0, "API", 12.5),
                analytics.averageFeaturesBySource(data)
        );
    }

    @Test
    void testEmptyList() {
        List<Observation> empty = List.of();

        assertTrue(
                analytics.filterByStatus(empty, "ACTIVE").isEmpty()
        );
        assertTrue(analytics.sortedLabels(empty).isEmpty());
        assertTrue(analytics.countBySource(empty).isEmpty());
        assertTrue(analytics.maxFeatureCount(empty).isEmpty());
        assertTrue(analytics.sortObservations(empty).isEmpty());
        assertTrue(analytics.averageFeaturesBySource(empty).isEmpty());
    }

    @Test
    void testSingleElement() {
        List<Observation> single = List.of(a);

        assertEquals(single,
                analytics.filterByStatus(single, "ACTIVE"));

        assertEquals(List.of("dog"),
                analytics.sortedLabels(single));

        assertEquals(Map.of("CSV", 1L),
                analytics.countBySource(single));

        assertEquals(Optional.of(a),
                analytics.maxFeatureCount(single));

        assertEquals(single,
                analytics.sortObservations(single));

        assertEquals(Map.of("CSV", 10.0),
                analytics.averageFeaturesBySource(single));
    }

    @Test
    void testInputNotModified() {
        List<Observation> input = new ArrayList<>(data);
        List<Observation> copy = new ArrayList<>(input);

        analytics.filterByStatus(input, "ACTIVE");
        analytics.sortedLabels(input);
        analytics.countBySource(input);
        analytics.maxFeatureCount(input);
        analytics.sortObservations(input);
        analytics.averageFeaturesBySource(input);

        assertEquals(copy, input);
    }
}