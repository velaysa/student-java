package edu.course.lab02;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SampleIdTest {

    @Test
    void validId() {
        SampleId id = new SampleId("123");
        assertEquals("123", id.value());
    }

    @Test
    void equalIds() {
        assertEquals(
                new SampleId("123"),
                new SampleId("123"));
    }

    @Test
    void invalidId() {
        assertThrows(IllegalArgumentException.class,
                () -> new SampleId(""));

        assertThrows(IllegalArgumentException.class,
                () -> new SampleId(null));

        assertThrows(IllegalArgumentException.class,
                () -> new SampleId(" "));
    }
}