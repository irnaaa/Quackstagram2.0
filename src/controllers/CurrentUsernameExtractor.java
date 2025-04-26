package controllers;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class CurrentUsernameExtractor {
    private static String username;

    public static String getUsername() {
        if (username == null) {
            username = readCurrentUsername();
        }
        return username;
    }

    private static String readCurrentUsername() {
        try (BufferedReader reader = Files.newBufferedReader(Paths.get("src/data", "users.txt"))) {
            String line = reader.readLine();
            if (line != null) {
                return line.split(":")[0].trim();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return "";
    }
}