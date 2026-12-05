package edu.course.lab04;

import org.junit.jupiter.api.Test;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

class SampleRegistryTest {

    @Test
    void findByEqualKey() {
        SampleRegistry registry = new SampleRegistry();

        SampleId id1 = new SampleId("Titanic", 1);
        SampleId id2 = new SampleId("Titanic", 1);

        DataSample sample = new DataSample(23.0);

        registry.put(id1, sample);

        assertSame(sample, registry.get(id2));
        assertTrue(registry.containsKey(id2));
    }

    @Test
    void replaceValue() {
        SampleRegistry registry = new SampleRegistry();

        registry.put(
                new SampleId("Titanic", 1),
                new DataSample(23.0)
        );

        registry.put(
                new SampleId("Titanic", 1),
                new DataSample(35.0)
        );

        assertEquals(1, registry.size());

        assertEquals(35.0,
                registry.get(new SampleId("Titanic", 1))
                        .getValue());
    }

    @Test
    void removeValue() {
        SampleRegistry registry = new SampleRegistry();

        SampleId id = new SampleId("Titanic", 1);
        DataSample sample = new DataSample(23.0);

        registry.put(id, sample);

        assertSame(sample, registry.remove(id));
        assertFalse(registry.containsKey(id));
        assertNull(registry.get(id));
        assertEquals(0, registry.size());
    }

    @Test
    void hashCollision() {
        SampleRegistry registry = new SampleRegistry();

        SampleId id1 = new SampleId("Aa", 1);
        SampleId id2 = new SampleId("BB", 1);

        assertNotEquals(id1, id2);
        assertEquals(id1.hashCode(), id2.hashCode());

        registry.put(id1, new DataSample(10.0));
        registry.put(id2, new DataSample(20.0));

        assertEquals(2, registry.size());
        assertEquals(10.0, registry.get(id1).getValue());
        assertEquals(20.0, registry.get(id2).getValue());
    }

    @Test
    void mutableKeyProblem() {
        HashMap<MutableKey, String> map = new HashMap<>();

        MutableKey key = new MutableKey(1);

        map.put(key, "Sample");

        assertEquals("Sample", map.get(key));

        key.number = 2;

        assertNull(map.get(key));
        assertEquals(1, map.size());
    }

    private static class MutableKey {
        private int number;

        MutableKey(int number) {
            this.number = number;
        }

        @Override
        public boolean equals(Object obj) {
            if (!(obj instanceof MutableKey)) {
                return false;
            }

            MutableKey other = (MutableKey) obj;
            return number == other.number;
        }

        @Override
        public int hashCode() {
            return Integer.hashCode(number);
        }
    }
}