package edu.course.lab06;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class ObservationAnalyticsTest {

    private final ObservationAnalytics analytics =
            new ObservationAnalytics();

    private final List<Observation> observations = List.of(
            new Observation(3, "READY", "CSV", 10),
            new Observation(2, "NEW", "API", 5),
            new Observation(1, "READY", "CSV", 5)
    );

    @Test
    void testCountByStatus() {
        assertEquals(
                Map.of("READY", 2, "NEW", 1),
                analytics.countByStatus(observations)
        );
    }

    @Test
    void testUniqueSources() {
        assertEquals(
                Set.of("CSV", "API"),
                analytics.uniqueSources(observations)
        );
    }

    @Test
    void testSorting() {
        List<Observation> sorted =
                analytics.sortedObservations(observations);

        assertEquals(1, sorted.get(0).id());
        assertEquals(2, sorted.get(1).id());
        assertEquals(3, sorted.get(2).id());

        assertEquals(3, observations.get(0).id());
        assertNotSame(observations, sorted);
    }
}