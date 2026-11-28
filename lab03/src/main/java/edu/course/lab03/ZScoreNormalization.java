package edu.course.lab03;

public class ZScoreNormalization
        implements NormalizationStrategy {

    @Override
    public double[] normalize(double[] values) {
        if (values == null || values.length == 0) {
            throw new IllegalArgumentException("Invalid values");
        }

        double scale = 0;

        for (double value : values) {
            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException("Invalid value");
            }

            scale = Math.max(scale, Math.abs(value));
        }

        double[] result = new double[values.length];

        if (scale == 0) {
            return result;
        }

        double mean = 0;

        for (double value : values) {
            mean += (value / scale) / values.length;
        }

        double variance = 0;

        for (double value : values) {
            double difference = value / scale - mean;
            variance += difference * difference / values.length;
        }

        double standardDeviation = Math.sqrt(variance);

        if (standardDeviation == 0) {
            return result;
        }

        for (int i = 0; i < values.length; i++) {
            result[i] = (values[i] / scale - mean)
                    / standardDeviation;
        }

        return result;
    }
}
