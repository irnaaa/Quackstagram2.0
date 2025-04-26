package Visuals.Images;

import Visuals.UI.UI;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Stream;

public class DisplayDetailedImage {
    private final String imagePath;
    private String username = "";
    private String bio = "";
    private String timestampString = "";
    private int likes = 0;

    public DisplayDetailedImage(UI frame, String imagePath) {
        this.imagePath = imagePath;
    }


    public ImageIcon getScaledImageIcon(String imagePath, int width, int height) {
        try {
            BufferedImage originalImage = ImageIO.read(new File(imagePath));

            int originalWidth = originalImage.getWidth();
            int originalHeight = originalImage.getHeight();
            double aspectRatio = (double) originalWidth / originalHeight;

            int newWidth = width;
            int newHeight = (int) (width / aspectRatio);

            if (newHeight > height) {
                newHeight = height;
                newWidth = (int) (height * aspectRatio);
            }

            Image scaledImage = originalImage.getScaledInstance(newWidth, newHeight, Image.SCALE_SMOOTH);
            return new ImageIcon(scaledImage);
        } catch (IOException e) {
            return null;
        }
    }


    public String getTimeSincePosting() {
        if (timestampString.isEmpty()) {
            return "Unknown";
        }
        try {
            LocalDateTime timestamp = LocalDateTime.parse(timestampString, DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            LocalDateTime now = LocalDateTime.now();
            long days = ChronoUnit.DAYS.between(timestamp, now);
            return days + " day" + (days != 1 ? "s" : "") + " ago";
        } catch (Exception e) {
            return "Invalid Date";
        }
    }

    public void readImageDetails() {
        Path detailsPath = Paths.get("src/img", "image_details.txt");
        String imageId = new File(imagePath).getName().split("\\.")[0];

        try (Stream<String> lines = Files.lines(detailsPath)) {
            List<String> matchedLines = lines.filter(line -> line.contains("ImageID: " + imageId)).toList();
            if (!matchedLines.isEmpty()) {
                String details = matchedLines.get(0);
                String[] parts = details.split(", ");
                if (parts.length >= 5) {
                    username = parts[1].split(": ")[1];
                    bio = parts[2].split(": ")[1];
                    timestampString = parts[3].split(": ")[1];
                    likes = Integer.parseInt(parts[4].split(": ")[1]);
                }
            }
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public String getUsername() {
        return username;
    }

    public int getLikes() {
        return likes;
    }

    public String getBio() {
        return bio;
    }

}

