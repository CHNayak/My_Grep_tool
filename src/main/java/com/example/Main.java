package com.example;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class Main {
    public static void main(String[] args) throws Exception {
        if (args.length < 2) {
            System.err.println("Usage: java -jar app.jar <folder> <pattern> [-i]");
            System.exit(1);
        }

        Path root = Paths.get(args[0]);
        String pattern = args[1];
        boolean ignoreCase = false;
        for (int i = 2; i < args.length; i++) {
            if ("-i".equals(args[i]) || "--ignore-case".equals(args[i])) {
                ignoreCase = true;
            }
        }

        if (!Files.exists(root) || !Files.isDirectory(root)) {
            System.err.println("Folder does not exist or is not a directory: " + root);
            System.exit(2);
        }

        Grep.run(root, pattern, ignoreCase);
    }
}
