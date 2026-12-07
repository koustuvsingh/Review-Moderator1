package com.mycompany.testapp;

import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class QuarantineLogger implements AutoCloseable {

    private static final DateTimeFormatter TS = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private final BufferedWriter writer;

    public QuarantineLogger(Path logFile) throws IOException {
        // CREATE = make the file if missing, APPEND = keep old entries
        this.writer = Files.newBufferedWriter(logFile, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    public synchronized void log(ModerationResult r) throws IOException {
        writer.write(String.join(" | ",
                LocalDateTime.now().format(TS),
                "line " + r.lineNo(),
                r.label().name(),
                String.format("%.2f", r.confidence()),
                r.reason().replace("|", "/"),
                r.review().replace("|", "/")));
        writer.newLine();
        writer.flush();   // write to disk now, so the file updates live during the demo
    }

    @Override
    public synchronized void close() throws IOException {
        writer.close();
    }
}