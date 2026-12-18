package edu.course.lab08;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DatasetProcessorTest {

    private final DatasetProcessor processor = new DatasetProcessor();

    @Test
    void calculatesSumAndAverage() {
        ArrayStatistics result =
                processor.calculate(new double[]{10, 20, 30});

        assertEquals(60.0, result.sum());
        assertEquals(20.0, result.average());
    }

    @Test
    void rejectsEmptyArray() {
        assertThrows(IllegalArgumentException.class,
                () -> processor.calculate(new double[]{}));
    }

    @Test
    void rejectsNull() {
        assertThrows(IllegalArgumentException.class,
                () -> processor.calculate(null));
    }

    @Test
    void rejectsInvalidNumber() {
        assertThrows(IllegalArgumentException.class,
                () -> processor.calculate(new double[]{10, Double.NaN}));
    }
}