package com.stef.fileprocessor.service;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class FileAnalyzerTest {

    @TempDir
    Path tempDir;

    @Test
    void shouldCountLinesCorrectly() throws IOException {
        Path testFile = tempDir.resolve("test.txt");

        Files.writeString(testFile, """
                line 1
                line 2
                line 3
                """);

        FileAnalyzer analyzer = new FileAnalyzer();
        Map<String, Integer> result = analyzer.analyze(testFile);

        assertEquals(3, result.get("test.txt"));
    }
}
