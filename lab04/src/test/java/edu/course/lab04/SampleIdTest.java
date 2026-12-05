package edu.course.lab04;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SampleIdTest {

    @Test
    void equalKeys() {
        SampleId id1 = new SampleId("Titanic", 1);
        SampleId id2 = new SampleId("Titanic", 1);

        assertNotSame(id1, id2);
        assertEquals(id1, id2);
        assertEquals(id1.hashCode(), id2.hashCode());
    }

    @Test
    void differentKeys() {
        SampleId id1 = new SampleId("Titanic", 1);

        assertNotEquals(id1, new SampleId("Titanic", 2));
        assertNotEquals(id1, new SampleId("Iris", 1));
    }

    @Test
    void nullAndDifferentType() {
        SampleId id = new SampleId("Titanic", 1);

        assertFalse(id.equals(null));
        assertFalse(id.equals("Titanic"));
    }
}