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
import java.sql.*;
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
        int imageId = 0;
        try {
            String filename = new File(imagePath).getName().split("\\.")[0];
            imageId = Integer.parseInt(filename);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Filename does not contain a valid integer ID", e);
        }
        try{
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/quakstagram", "root", "123456");
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM images");
            while (rs.next()){
               if (rs.getInt("imageID") == imageId){
                   username = rs.getString("username");
                   bio = rs.getString("caption");
                   timestampString = rs.getString("post_time_stamp");
                   likes = rs.getInt("likes_number");
               }
            }
        } catch (SQLException e) {
            e.printStackTrace();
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

