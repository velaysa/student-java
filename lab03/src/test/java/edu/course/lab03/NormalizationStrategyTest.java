package edu.course.lab03;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NormalizationStrategyTest {

    @Test
    void minMaxNormalization() {
        NormalizationStrategy strategy =
                new MinMaxNormalization();

        assertArrayEquals(
                new double[]{0, 0.5, 1},
                strategy.normalize(new double[]{2, 4, 6}),
                0.0001
        );
    }

    @Test
    void minMaxEqualValues() {
        NormalizationStrategy strategy =
                new MinMaxNormalization();

        assertArrayEquals(
                new double[]{0, 0, 0},
                strategy.normalize(new double[]{5, 5, 5}),
                0.0001
        );
    }

    @Test
    void meanCenteringNormalization() {
        NormalizationStrategy strategy =
                new MeanCenteringNormalization();

        assertArrayEquals(
                new double[]{-2, 0, 2},
                strategy.normalize(new double[]{2, 4, 6}),
                0.0001
        );
    }

    @Test
    void meanCenteringEqualValues() {
        NormalizationStrategy strategy =
                new MeanCenteringNormalization();

        assertArrayEquals(
                new double[]{0, 0, 0},
                strategy.normalize(new double[]{5, 5, 5}),
                0.0001
        );
    }

    @Test
    void zScoreNormalization() {
        NormalizationStrategy strategy =
                new ZScoreNormalization();

        assertArrayEquals(
                new double[]{-1.224744871, 0, 1.224744871},
                strategy.normalize(new double[]{2, 4, 6}),
                0.0001
        );
    }

    @Test
    void zScoreEqualValues() {
        NormalizationStrategy strategy =
                new ZScoreNormalization();

        assertArrayEquals(
                new double[]{0, 0, 0},
                strategy.normalize(new double[]{5, 5, 5}),
                0.0001
        );
    }

    @Test
    void replaceStrategy() {
        double[] values = {2, 4, 6};

        FeatureProcessor processor =
                new FeatureProcessor(new MinMaxNormalization());

        assertArrayEquals(
                new double[]{0, 0.5, 1},
                processor.process(values),
                0.0001
        );

        processor = new FeatureProcessor(
                new MeanCenteringNormalization());

        assertArrayEquals(
                new double[]{-2, 0, 2},
                processor.process(values),
                0.0001
        );

        processor = new FeatureProcessor(
                new ZScoreNormalization());

        assertArrayEquals(
                new double[]{-1.224744871, 0, 1.224744871},
                processor.process(values),
                0.0001
        );
    }

    @Test
    void originalArrayDoesNotChange() {
        double[] values = {2, 4, 6};

        NormalizationStrategy[] strategies = {
                new MinMaxNormalization(),
                new MeanCenteringNormalization(),
                new ZScoreNormalization()
        };

        for (NormalizationStrategy strategy : strategies) {
            double[] result = strategy.normalize(values);

            assertNotSame(values, result);

            assertArrayEquals(
                    new double[]{2, 4, 6},
                    values,
                    0.0001
            );
        }
    }

    @Test
    void invalidValues() {
        NormalizationStrategy[] strategies = {
                new MinMaxNormalization(),
                new MeanCenteringNormalization(),
                new ZScoreNormalization()
        };

        for (NormalizationStrategy strategy : strategies) {
            assertThrows(IllegalArgumentException.class,
                    () -> strategy.normalize(null));

            assertThrows(IllegalArgumentException.class,
                    () -> strategy.normalize(new double[]{}));

            assertThrows(IllegalArgumentException.class,
                    () -> strategy.normalize(
                            new double[]{Double.NaN}));

            assertThrows(IllegalArgumentException.class,
                    () -> strategy.normalize(
                            new double[]{Double.POSITIVE_INFINITY}));
        }
    }

    @Test
    void invalidStrategy() {
        assertThrows(IllegalArgumentException.class,
                () -> new FeatureProcessor(null));
    }
}