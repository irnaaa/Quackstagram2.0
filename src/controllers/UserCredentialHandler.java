package controllers;

import Security.PasswordHasher;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import java.awt.image.BufferedImage;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import javax.imageio.ImageIO;

public class UserCredentialHandler {

    private final String credentialsFilePath = "src/data/credentials.txt";
    private final String profilePhotoStoragePath = "src/img/storage/profile/";

    public boolean doesUsernameExist(String usernameInput) {
        try (BufferedReader reader = new BufferedReader(new FileReader(credentialsFilePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith(usernameInput + ":")) {
                    return true;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }

    public void saveProfilePicture(File file, String usernameInput) {
        try {
            BufferedImage image = ImageIO.read(file);
            File outputFile = new File(profilePhotoStoragePath + usernameInput + ".png");
            ImageIO.write(image, "png", outputFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void saveCredentials(String username, String password, String bio) {
        try {
            String encodedPassword = PasswordHasher.encodePassword(password);
            String credentialLine = String.format("%s:%s:%s\n",
                    username,
                    encodedPassword,
                    bio
            );
            Files.writeString(
                    Paths.get("src/data/credentials.txt"),
                    credentialLine,
                    StandardOpenOption.APPEND
            );
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
