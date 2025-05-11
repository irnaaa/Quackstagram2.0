package user;

import controllers.CurrentUserData;
import controllers.ImageLikesManager;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class Picture {
    private final String imagePath;
    private final String caption;
    private String timestamp;
    private int likesCount;
    private final List<String> comments;

    public Picture(int imageId, String imagePath, String caption, String timestamp, int likesCount) {
        this.imagePath = imagePath;
        this.caption = caption;
        this.timestamp = timestamp;
        this.likesCount = likesCount;
        this.comments = new ArrayList<>();
        User owner = null;
    }

    public void addComment(String comment) {
        comments.add(comment);
    }

    public void incrementLikesCount() {
        likesCount++;
    }

    public void decrementLikesCount() {
        if (likesCount > 0) {
            likesCount--;
        }
    }

    public boolean isLiked() {
        ImageLikesManager likesManager = new ImageLikesManager();
        String currentUser = CurrentUserData.getUsername();
        return likesManager.readLikes().getOrDefault(getImageID(), new ArrayList<>()).contains(currentUser);
    }


    public String getImagePath() { return imagePath; }
    public String getCaption() { return caption; }
    public int getLikesCount() { return likesCount; }
    public List<String> getComments() { return comments; }
    public String getTimestamp() { return timestamp; }


    public int getImageID() {
        try {
            String filename = new File(this.getImagePath()).getName().split("\\.")[0];
            return Integer.parseInt(filename);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Filename does not contain a valid integer ID", e);
        }
    }

    public User getOwner() {
        int imageId = getImageID();

        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/quakstagram", "root", "123456");
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT imageID, username FROM images");
            while (rs.next()) {
                if (rs.getInt("imageID") == imageId) {
                    String username = rs.getString("username");
                    return new User(username);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }
}
