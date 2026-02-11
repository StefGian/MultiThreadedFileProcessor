package com.stef.fileprocessor.config;

import java.io.InputStream;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.Properties;
import java.util.stream.Collectors;

public class AppConfig {

    private final Properties properties = new Properties();

    public AppConfig() {
        try (InputStream inputStream = getClass()
                .getClassLoader()
                .getResourceAsStream("application.properties")) {

            if (inputStream == null) {
                throw new RuntimeException("application.properties not found in resources");
            }
            properties.load(inputStream);

        } catch (Exception e) {
            throw new RuntimeException("Failed to load application.properties", e);
        }
    }

    public List<Path> getInputFiles() {
        String files = properties.getProperty("input.files");

        if (files == null || files.isBlank()) {
            throw new RuntimeException("input.files are empty or not configured");
        }

        return Arrays.stream(files.split(","))
                .map(String::trim)
                .map(Path::of)
                .collect(Collectors.toList());
    }

    public Integer getThreadPoolSize() {
        String threadPool = properties.getProperty("thread.pool.size");

        if (threadPool == null || threadPool.isBlank()) {
            throw new RuntimeException("thread.pool.size is not configured");
        }

        return Integer.parseInt(threadPool);
    }
}
