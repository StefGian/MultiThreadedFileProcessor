package com.stef.fileprocessor.processor;

import com.stef.fileprocessor.task.FileTask;

import java.nio.file.Path;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class FileProcessor {

    public void processFiles (List<Path> filePaths, Integer threadPoolSize) {
        ExecutorService executor = Executors.newFixedThreadPool(threadPoolSize); //create a pool with fixed number of threads.

        //Submit a task per file path
        for (Path filePath: filePaths) {
            FileTask task = new FileTask(filePath);
            executor.submit(task);
        }

        executor.shutdown();
        try {
            if (!executor.awaitTermination(1, TimeUnit.MINUTES)) {
                executor.shutdownNow();
            }
        } catch (InterruptedException e) {
            executor.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }


}
