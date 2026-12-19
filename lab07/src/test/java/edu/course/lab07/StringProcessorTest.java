package edu.course.lab07;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StringProcessorTest {

    @Test
    void testProcess() {
        List<String> input = new ArrayList<>(
                List.of("java", "", "git", "maven", "api")
        );

        List<String> copy = new ArrayList<>(input);

        List<String> result = StringProcessor.process(input);

        assertEquals(
                List.of("API", "GIT", "JAVA", "MAVEN"),
                result
        );

        assertEquals(copy, input);
    }
}