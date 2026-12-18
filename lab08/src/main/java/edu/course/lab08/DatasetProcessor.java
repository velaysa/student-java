package edu.course.lab08;

public class DatasetProcessor {

    public ArrayStatistics calculate(double[] values) {

        if (values == null || values.length == 0) {
            throw new IllegalArgumentException("Invalid dataset");
        }

        double sum = 0;

        for (double value : values) {
            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException("Invalid value");
            }

            sum += value;
        }

        if (!Double.isFinite(sum)) {
            throw new IllegalArgumentException("Sum overflow");
        }

        return new ArrayStatistics(sum, sum / values.length);
    }
}