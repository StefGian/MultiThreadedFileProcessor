# Multi-Threaded File Processor (Java)

A Java 17 application that processes multiple files concurrently using a fixed thread pool.
Each file is analyzed in parallel and the results are written to an output file.

This project demonstrates core Java concurrency, file I/O, configuration handling, and unit testing
— without using frameworks.

---

## Features

- Parallel file processing using `ExecutorService`
- Configurable input files via `application.properties`
- Configurable thread pool size
- Counts number of lines per file
- Writes results to output file
- Clean architecture:
    - `FileTask` – concurrent unit of work
    - `FileAnalyzer` – business logic
    - `ResultWriter` – output handling
    - `AppConfig` – configuration loading
- Graceful thread pool shutdown
- Unit tests with JUnit 5

---

## Tech Stack

- Java 17 (Corretto)
- Maven
- JUnit 5
- java.util.concurrent
- java.nio.file

---

### Configure inputs

Edit application.properties

Example:

```properties
input.files=C:/temp/file1.txt,C:/temp/file2.txt
thread.pool.size=4
