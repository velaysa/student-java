package edu.course.lab06;

import java.util.*;

public class ObservationAnalytics {

    public Map<String, Integer> countByStatus(
            List<Observation> observations) {

        Map<String, Integer> result = new HashMap<>();

        for (Observation observation : observations) {
            String status = observation.status();

            result.put(status,
                    result.getOrDefault(status, 0) + 1);
        }

        return result;
    }

    public Set<String> uniqueSources(
            List<Observation> observations) {

        Set<String> result = new HashSet<>();

        for (Observation observation : observations) {
            result.add(observation.source());
        }

        return result;
    }

    public List<Observation> sortedObservations(
            List<Observation> observations) {

        List<Observation> result = new ArrayList<>(observations);

        result.sort(
                Comparator.comparingInt(Observation::featureCount)
                        .thenComparingInt(Observation::id)
        );

        return result;
    }
}