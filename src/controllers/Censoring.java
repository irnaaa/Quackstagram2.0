package controllers;

import java.io.*;
import java.util.*;
import java.util.regex.*;

public class Censoring {
    private static final String CENSOR_FILE = "src/CensoringData/TermstoBlock.csv";
    private static final HashSet<String> censoredWords = new HashSet<>();

    static {
        loadCensoredWords();
    }

    private static void loadCensoredWords() {
        try (BufferedReader br = new BufferedReader(new FileReader(CENSOR_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String word = line.trim().toLowerCase();
                if (!word.isEmpty()) {
                    censoredWords.add(word);
                }
            }
        } catch (IOException e) {
            System.err.println("Error loading censored words: " + e.getMessage());
        }
    }

    public static boolean containsCensoredWord(String input) {
        if (input == null || input.isEmpty()) return false;

        String loweredInput = input.toLowerCase();

        for (String blockedWord : censoredWords) {

            Pattern pattern = Pattern.compile("\\b" + Pattern.quote(blockedWord) + "\\b", Pattern.CASE_INSENSITIVE);
            Matcher matcher = pattern.matcher(loweredInput);
            if (matcher.find()) {
                return true;
            }
        }
        return false;
    }
}


