package edu.course.lab05;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SampleFileLoaderTest {

    @TempDir
    Path tempDir;

    private final SampleFileLoader loader =
            new SampleFileLoader();

    private Path createFile(String... rows)
            throws IOException {

        Path file = tempDir.resolve("samples.txt");

        List<String> lines = new ArrayList<>();
        lines.add("id;label;source;featureCount;status");
        lines.addAll(List.of(rows));

        Files.write(file, lines, StandardCharsets.UTF_8);

        return file;
    }

    // 1. Корректный файл
    @Test
    void validFile() throws IOException {
        Path file = createFile(
                "S-101;cat;camera-1;128;READY"
        );

        LoadResult result = loader.load(file);

        assertEquals(1, result.getSamples().size());
        assertTrue(result.getErrors().isEmpty());

        DataSample sample = result.getSamples().get(0);

        assertEquals("S-101", sample.getId());
        assertEquals("cat", sample.getLabel());
        assertEquals("camera-1", sample.getSource());
        assertEquals(128, sample.getFeatureCount());
        assertEquals(SampleStatus.READY, sample.getStatus());
    }

    // 2. Кириллица
    @Test
    void unicodeText() throws IOException {
        Path file = createFile(
                "S-102;кошка;камера-1;64;READY"
        );

        LoadResult result = loader.load(file);

        assertEquals(1, result.getSamples().size());
        assertEquals("кошка",
                result.getSamples().get(0).getLabel());
        assertTrue(result.getErrors().isEmpty());
    }

    // 3. Пустое поле
    @Test
    void emptyField() throws IOException {
        Path file = createFile(
                "S-103;;camera-1;128;READY"
        );

        LoadResult result = loader.load(file);

        assertTrue(result.getSamples().isEmpty());
        assertEquals(1, result.getErrors().size());
        assertEquals("label",
                result.getErrors().get(0).getField());
        assertEquals(2,
                result.getErrors().get(0).getLineNumber());
    }

    // 4. Неправильное число
    @Test
    void invalidNumber() throws IOException {
        Path file = createFile(
                "S-104;cat;camera-1;bad;READY"
        );

        LoadResult result = loader.load(file);

        assertTrue(result.getSamples().isEmpty());
        assertEquals(1, result.getErrors().size());
        assertEquals("featureCount",
                result.getErrors().get(0).getField());
    }

    // 5. Неизвестный статус
    @Test
    void unknownStatus() throws IOException {
        Path file = createFile(
                "S-105;cat;camera-1;128;UNKNOWN"
        );

        LoadResult result = loader.load(file);

        assertTrue(result.getSamples().isEmpty());
        assertEquals(1, result.getErrors().size());
        assertEquals("status",
                result.getErrors().get(0).getField());
    }

    // 6. Неправильное число столбцов
    @Test
    void invalidColumnCount() throws IOException {
        Path file = createFile(
                "S-106;cat;camera-1"
        );

        LoadResult result = loader.load(file);

        assertTrue(result.getSamples().isEmpty());
        assertEquals(1, result.getErrors().size());
        assertEquals("row",
                result.getErrors().get(0).getField());
    }

    // 7. Корректные и ошибочные строки вместе
    @Test
    void mixedRows() throws IOException {
        Path file = createFile(
                "S-101;cat;camera-1;128;READY",
                "S-102;dog;camera-2;bad;READY",
                "S-103;bird;camera-3;64;READY",
                "S-104;fish;camera-4;32;UNKNOWN"
        );

        LoadResult result = loader.load(file);

        assertEquals(2, result.getSamples().size());
        assertEquals(2, result.getErrors().size());

        assertEquals("S-101",
                result.getSamples().get(0).getId());
        assertEquals("S-103",
                result.getSamples().get(1).getId());

        assertEquals(3,
                result.getErrors().get(0).getLineNumber());
        assertEquals(5,
                result.getErrors().get(1).getLineNumber());
    }

    // 8. Отсутствующий файл
    @Test
    void missingFile() {
        Path file = tempDir.resolve("missing.txt");

        DataLoadingException exception = assertThrows(
                DataLoadingException.class,
                () -> loader.load(file)
        );

        assertNotNull(exception.getCause());
        assertInstanceOf(
                IOException.class, exception.getCause()
        );
    }

    // 9. Неправильный заголовок
    @Test
    void invalidHeader() throws IOException {
        Path file = tempDir.resolve("wrong.txt");

        Files.write(
                file,
                List.of("wrong;header"),
                StandardCharsets.UTF_8
        );

        LoadResult result = loader.load(file);

        assertTrue(result.getSamples().isEmpty());
        assertEquals(1, result.getErrors().size());
        assertEquals("header",
                result.getErrors().get(0).getField());
    }

    // 10. Отрицательное количество признаков
    @Test
    void negativeFeatureCount() throws IOException {
        Path file = createFile(
                "S-107;cat;camera-1;-10;READY"
        );

        LoadResult result = loader.load(file);

        assertTrue(result.getSamples().isEmpty());
        assertEquals(1, result.getErrors().size());
        assertEquals("featureCount",
                result.getErrors().get(0).getField());
    }
}