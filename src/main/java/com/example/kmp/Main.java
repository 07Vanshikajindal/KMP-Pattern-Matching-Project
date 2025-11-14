package com.example.kmp;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        KMPMatcher matcher = new KMPMatcher();

        System.out.println("===== KMP STRING MATCHING TOOL =====");

        // User enters the main text
        System.out.print("Enter the text: ");
        String text = sc.nextLine();

        // User enters the pattern to search
        System.out.print("Enter the pattern: ");
        String pattern = sc.nextLine();

        // Start measuring execution time
        long start = System.nanoTime();

        // Run KMP search algorithm
        List<Integer> result = matcher.search(text, pattern);

        // Stop time measurement
        long end = System.nanoTime();

        long time = end - start;

        // Output summary
        System.out.println("Total Matches: " + result.size());
        System.out.println("Time Taken: " + time + " ns");

        // Save results to CSV file
        CSVLogger.log(text, pattern, time, result.size());

        System.out.println("Results saved to results.csv");
    }
}
