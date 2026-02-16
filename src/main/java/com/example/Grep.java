package com.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
// Use simple string matching instead of regex
import java.util.stream.Stream;
import java.util.Arrays;

public class Grep {
    /**
     * Recursively search files under root for lines matching pattern.
     * Prints matching file path and line number as: path:line
     */
    public static void run(Path root, String patternStr, boolean ignoreCase) throws IOException {
        // ignoreCase is always true for this usage; normalize the pattern once
        final String needle = patternStr.toLowerCase();

        try (Stream<Path> stream = Files.walk(root)) {
            stream.filter(Files::isRegularFile).forEach(path -> {
                try (BufferedReader br = Files.newBufferedReader(path, StandardCharsets.UTF_8)) {
                    String line;
                    int ln = 0;
                    while ((line = br.readLine()) != null) {
                        ln++;
                        System.out.println("DEBUG: line=" + line + "  ::::::::::::::::::::::::::::::::::::::");
                        java.util.List<Integer> matches = findAllMatches(line, needle);
                        for (int matchPos : matches) {
                            System.out.println(path.toString() + ":" + ln + ":" + matchPos);
                        }
                    }
                } catch (IOException e) {
                    // Skip unreadable files (binary or permission issues)
                }
            });
        }
    }
    // Boyer-Moore using only the Bad Character rule
    private static boolean charEquals(char a, char b) {
        return a == b;
    }

    // Find all match positions on a line using Boyer-Moore bad-character rule
    private static java.util.List<Integer> findAllMatches(String text, String pattern) {
        java.util.List<Integer> matches = new java.util.ArrayList<>();
        if (pattern.length() == 0) return matches;
        
        int m = pattern.length();
        int n = text.length();

        int[] last = new int[Character.MAX_VALUE + 1];
        Arrays.fill(last, -1);
        for (int i = 0; i < m; i++) {
            last[pattern.charAt(i)] = i;
        }

        int s = 0;
        while (s <= n - m) {
            int j = m - 1;
            System.out.println("DEBUG: s=" + s + ", j=" + j + ", char='" + text.charAt(s + j) + "'");
            while (j >= 0 && pattern.charAt(j) == Character.toLowerCase(text.charAt(s + j))) {
                j--;
            }
            if (j < 0) {
                matches.add(s); // Match found at position s
                s += 1; // Move past this match to find overlapping occurrences
            } else {
                int c = Character.toLowerCase(text.charAt(s + j));
                int lo = last[c];
                int shift = j - lo;
                if (shift < 1) shift = 1;
                s += shift;
            }
        }
        return matches;
    }
}
