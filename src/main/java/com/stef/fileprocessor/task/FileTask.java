package com.stef.fileprocessor.task;

import com.stef.fileprocessor.service.FileAnalyzer;
import com.stef.fileprocessor.writer.ResultWriter;

import java.nio.file.Path;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.logging.Logger;

public class FileTask implements Callable<Map<String, Integer>> {

    private static final Logger logger = Logger.getLogger(FileTask.class.getName());

    private final Path filePath;

    public FileTask(Path filePath) {
        this.filePath = filePath;
    }

    @Override
    public Map<String, Integer> call() throws Exception {
        logger.info(() -> "Running Task " + filePath + " on " + Thread.currentThread().getName());

        FileAnalyzer fileAnalyzer = new FileAnalyzer();
        Map<String, Integer> linesPerFile = fileAnalyzer.analyze(filePath);

        ResultWriter writer = new ResultWriter();
        writer.writeToFile(filePath, linesPerFile);

        Thread.sleep(500);
        logger.info(() -> "Finished processing " + filePath + " on " + Thread.currentThread().getName());

        return linesPerFile;
    }
}
