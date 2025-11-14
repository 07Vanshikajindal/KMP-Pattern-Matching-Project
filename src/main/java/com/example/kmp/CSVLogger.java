package com.example.kmp;

import java.io.FileWriter;
import java.io.IOException;

public class CSVLogger {

    // Path to the CSV file (append-only mode)
    private static final String FILE_PATH = "src/main/resources/results.csv";

    /**
     * Logs search results into a CSV file.
     * Format: text,pattern,time,matches
     *
     * FileWriter is used in append mode so nothing is overwritten.
     */
    public static void log(String text, String pattern, long time, int matches) {

        try (FileWriter writer = new FileWriter(FILE_PATH, true)) {

            // Write one result row
            writer.write(text + "," + pattern + "," + time + "," + matches + "\n");

        } catch (IOException e) {
            System.out.println("Error writing CSV: " + e.getMessage());
        }
    }
}
