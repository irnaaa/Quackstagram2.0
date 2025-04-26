package controllers;

import Security.PasswordHasher;
import user.User;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Authenticate {
    private static final String CREDENTIALS_FILE = "src/data/credentials.txt";

    public static boolean verifyCredentials(String username, String password) {
        try (BufferedReader reader = new BufferedReader(new FileReader(CREDENTIALS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] credentials = line.split(":");
                if (credentials.length == 3 &&
                        credentials[0].equals(username) &&
                        PasswordHasher.verifyPassword(password, credentials[1])) {
                    return true;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }

    public static User getUser(String username, String password) {
        try (BufferedReader reader = new BufferedReader(new FileReader(CREDENTIALS_FILE))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] credentials = line.split(":");
                if (credentials.length == 3 &&
                        credentials[0].equals(username) &&
                        PasswordHasher.verifyPassword(password, credentials[1])) {
                    return new User(username, credentials[2], password);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }
}
