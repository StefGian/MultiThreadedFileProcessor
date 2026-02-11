package com.stef.fileprocessor.writer;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.Map;

public class ResultWriter {

    //generate one result file per input file to avoid synchronization issues
    public void writeToFile(Path inputFile, Map<String, Integer> resultMap) {

        Path outputFile = inputFile.resolveSibling(inputFile.getFileName().toString().replace(".txt", "_result.txt"));

        StringBuilder content = new StringBuilder();

        for (Map.Entry<String, Integer> entry : resultMap.entrySet()) {
            content.append(entry.getKey())
                    .append(" -> ")
                    .append(entry.getValue())
                    .append(" lines\n");
        }

        try {
            Files.writeString(
                    outputFile,
                    content.toString(),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.TRUNCATE_EXISTING
            );
        } catch (IOException e) {
            throw new RuntimeException("Failed to write result file: " + outputFile, e);
        }
    }
}
