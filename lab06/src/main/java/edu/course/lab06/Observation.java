package edu.course.lab06;

public record Observation(
        int id,
        String status,
        String source,
        int featureCount
) {
}