package com.example;

import java.nio.file.Paths;

public class GrepTest {
    public static void main(String[] args) throws Exception {
        System.out.println("=== Testing Grep with pattern 'hello' ===");
        Grep.run(Paths.get("c:\\GenAI-user"), "hello", true);
        
        System.out.println("\n=== Testing Grep with pattern 'test' ===");
        Grep.run(Paths.get("c:\\GenAI-user"), "test", true);
        
        System.out.println("\n=== Testing Grep with pattern 'aa' ===");
        Grep.run(Paths.get("c:\\GenAI-user"), "aa", true);
    }
}
