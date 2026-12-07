
package com.mycompany.testapp;

import java.io.BufferedWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Testapp {

    private static final int THREADS = 3;
    private static final String MODEL = "gemini-3.5-flash-lite";
    private static final int REQUESTS_PER_MINUTE = 10;

    public static void main(String[] args) throws Exception {

        // 1. Input file
        Path input = Path.of(args.length > 0 ? args[0] : "reviews.txt");

        if (!Files.exists(input)) {
            System.out.println("Input file not found: " + input.toAbsolutePath());
            return;
        }

        // 2. API key
        String apiKey = System.getenv("LLM_API_KEY");

        if (apiKey == null || apiKey.isBlank()) {
            System.out.println("LLM_API_KEY is not set. Set it, then restart NetBeans.");
            return;
        }

        ReviewClassifier classifier =
                new LlmClassifier(apiKey, MODEL, REQUESTS_PER_MINUTE);

        // 3. Read reviews
        List<String> lines =
                Files.readAllLines(input, StandardCharsets.UTF_8);

        long startTime = System.currentTimeMillis();

        ExecutorService pool =
                Executors.newFixedThreadPool(THREADS);

        List<Future<ModerationResult>> futures = new ArrayList<>();

        for (int i = 0; i < lines.size(); i++) {

            String review = lines.get(i).trim();

            if (review.isEmpty()) {
                continue;
            }

            int lineNo = i + 1;

            futures.add(
                    pool.submit(() -> classifier.classify(lineNo, review))
            );
        }

        System.out.println("Classifier: " + classifier.name());
        System.out.println("Loaded " + futures.size()
                + " reviews from " + input + "\n");

        // 4. Initialize counts
        Map<Label, Integer> counts = new EnumMap<>(Label.class);

        for (Label l : Label.values()) {
            counts.put(l, 0);
        }

        // 5. Process and save results
        try (QuarantineLogger logger =
                     new QuarantineLogger(Path.of("quarantine.log"));

             BufferedWriter approved =
                     Files.newBufferedWriter(
                             Path.of("approved.txt"),
                             StandardCharsets.UTF_8)) {

            for (Future<ModerationResult> f : futures) {

                ModerationResult r = f.get();

                // Save every classified review to MySQL
                ReviewDAO.saveReview(r);

                counts.merge(r.label(), 1, Integer::sum);

                System.out.printf(
                        "Line %-3d %-8s %.2f  %s%n",
                        r.lineNo(),
                        r.label(),
                        r.confidence(),
                        r.reason()
                );

                if (r.label().isFlagged()) {

                    logger.log(r);

                } else {

                    approved.write(r.review());
                    approved.newLine();
                }
            }

        } finally {

            pool.shutdown();
        }

        // 6. Summary
        double seconds =
                (System.currentTimeMillis() - startTime) / 1000.0;

        System.out.println("\n===== Summary =====");

        counts.forEach((label, n) ->
                System.out.printf("%-8s %d%n", label, n));

        System.out.printf(
                "Total: %d reviews in %.1f s (%.1f reviews/s)%n",
                futures.size(),
                seconds,
                futures.size() / seconds
        );

        System.out.println("Flagged reviews -> quarantine.log");
        System.out.println("Safe reviews    -> approved.txt");
        System.out.println("All results saved to MySQL database!");
    }
}
