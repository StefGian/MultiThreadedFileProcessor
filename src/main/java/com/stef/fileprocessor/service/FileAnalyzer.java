package com.stef.fileprocessor.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Stream;

public class FileAnalyzer {

    //Counts lines of the given file
    public Map<String, Integer> analyze(Path filePath) {
        Map<String, Integer> numberLinesMap = new HashMap<>();

        try (Stream<String> fileStream = Files.lines(Paths.get(filePath.toUri()))) {
            long numberOfLines = fileStream.count();
            numberLinesMap.put(filePath.getFileName().toString(), Math.toIntExact(numberOfLines));

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return numberLinesMap;
    }
}
