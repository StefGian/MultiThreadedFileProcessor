package com.stef.fileprocessor;


import com.stef.fileprocessor.config.AppConfig;
import com.stef.fileprocessor.processor.FileProcessor;

import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;

public class FileProcessorApp {
    public static void main(String[] args) {
        FileProcessor fileProcessor = new FileProcessor();
        AppConfig config = new AppConfig();

        List<Path> filePaths;
        int threadPoolSize = config.getThreadPoolSize();

        if (args.length == 0) {
            filePaths = config.getInputFiles();

            if (filePaths == null || filePaths.isEmpty()) {
                throw new RuntimeException("input files are not configured");
            }
        } else {
            filePaths = Arrays.stream(args)
                    .map(Path::of)
                    .toList();
        }

        fileProcessor.processFiles(filePaths, threadPoolSize);
    }
}