package edu.course.lab02;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DataSampleTest {

    @Test
    void validSample() {
        DataSample sample = new DataSample(
                "1", "cat", SampleStatus.NEW,
                new double[]{2, 4, 6});

        assertEquals("1", sample.getId());
        assertEquals("cat", sample.getLabel());
        assertEquals(SampleStatus.NEW, sample.getStatus());
        assertFalse(sample.isReady());
        assertArrayEquals(new double[]{2, 4, 6},
                sample.getFeatures(), 0.0001);
    }

    @Test
    void changeStatus() {
        DataSample sample = new DataSample(
                "1", "cat", SampleStatus.NEW,
                new double[]{2, 4, 6});

        sample.changeStatus(SampleStatus.READY);

        assertTrue(sample.isReady());
        assertEquals(SampleStatus.READY, sample.getStatus());
    }

    @Test
    void averageFeatures() {
        DataSample sample = new DataSample(
                "1", "cat", SampleStatus.NEW,
                new double[]{2, 4, 6});

        assertEquals(4.0, sample.averageFeatures(), 0.0001);
    }

    @Test
    void invalidId() {
        assertThrows(IllegalArgumentException.class,
                () -> new DataSample(
                        "", "cat", SampleStatus.NEW,
                        new double[]{1}));

        assertThrows(IllegalArgumentException.class,
                () -> new DataSample(
                        null, "cat", SampleStatus.NEW,
                        new double[]{1}));
    }

    @Test
    void invalidLabel() {
        assertThrows(IllegalArgumentException.class,
                () -> new DataSample(
                        "1", "", SampleStatus.NEW,
                        new double[]{1}));

        assertThrows(IllegalArgumentException.class,
                () -> new DataSample(
                        "1", null, SampleStatus.NEW,
                        new double[]{1}));
    }

    @Test
    void invalidStatus() {
        assertThrows(IllegalArgumentException.class,
                () -> new DataSample(
                        "1", "cat", null,
                        new double[]{1}));
    }

    @Test
    void invalidStatusChange() {
        DataSample sample = new DataSample(
                "1", "cat", SampleStatus.NEW,
                new double[]{1});

        assertThrows(IllegalArgumentException.class,
                () -> sample.changeStatus(null));

        assertEquals(SampleStatus.NEW, sample.getStatus());
    }

    @Test
    void invalidFeatures() {
        assertThrows(IllegalArgumentException.class,
                () -> new DataSample(
                        "1", "cat", SampleStatus.NEW,
                        new double[]{}));

        assertThrows(IllegalArgumentException.class,
                () -> new DataSample(
                        "1", "cat", SampleStatus.NEW, null));
    }

    @Test
    void invalidFeatureValues() {
        assertThrows(IllegalArgumentException.class,
                () -> new DataSample(
                        "1", "cat", SampleStatus.NEW,
                        new double[]{Double.NaN}));

        assertThrows(IllegalArgumentException.class,
                () -> new DataSample(
                        "1", "cat", SampleStatus.NEW,
                        new double[]{Double.POSITIVE_INFINITY}));
    }

    @Test
    void constructorCopiesArray() {
        double[] features = {2, 4, 6};

        DataSample sample = new DataSample(
                "1", "cat", SampleStatus.NEW, features);

        features[0] = 100;

        assertEquals(2.0, sample.getFeatures()[0], 0.0001);
    }

    @Test
    void getterCopiesArray() {
        DataSample sample = new DataSample(
                "1", "cat", SampleStatus.NEW,
                new double[]{2, 4, 6});

        double[] copy = sample.getFeatures();
        copy[0] = 100;

        assertEquals(2.0, sample.getFeatures()[0], 0.0001);
    }
    @Test
    void normalization() {
        DataSample sample = new DataSample(
                "1", "cat", SampleStatus.NEW,
                new double[]{2, 4, 6});

        DataSample normalized = sample.normalize();

        assertArrayEquals(new double[]{0, 0.5, 1},
                normalized.getFeatures(), 0.0001);

        assertArrayEquals(new double[]{2, 4, 6},
                sample.getFeatures(), 0.0001);

        assertNotSame(sample, normalized);
    }

    @Test
    void normalizationEqualFeatures() {
        DataSample sample = new DataSample(
                "1", "cat", SampleStatus.NEW,
                new double[]{5, 5, 5});

        assertArrayEquals(new double[]{0, 0, 0},
                sample.normalize().getFeatures(), 0.0001);
    }
}