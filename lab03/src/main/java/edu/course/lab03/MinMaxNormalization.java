package edu.course.lab03;

public class MinMaxNormalization
        implements NormalizationStrategy {

    @Override
    public double[] normalize(double[] values) {
        if (values == null || values.length == 0) {
            throw new IllegalArgumentException("Invalid values");
        }

        double min = values[0];
        double max = values[0];

        for (double value : values) {
            if (!Double.isFinite(value)) {
                throw new IllegalArgumentException("Invalid value");
            }

            if (value < min) {
                min = value;
            }

            if (value > max) {
                max = value;
            }
        }

        double[] result = new double[values.length];

        if (max == min) {
            return result;
        }

        double range = max - min;

        for (int i = 0; i < values.length; i++) {
            if (Double.isFinite(range)) {
                result[i] = (values[i] - min) / range;
            } else {
                result[i] = (values[i] / 2 - min / 2)
                        / (max / 2 - min / 2);
            }
        }

        return result;
    }
}