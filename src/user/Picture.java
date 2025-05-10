package user;

import controllers.CurrentUserData;
import controllers.ImageLikesManager;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class Picture {
    private final String imagePath;
    private final String caption;
    private String timestamp;
    private int likesCount;
    private final List<String> comments;

    public Picture(String imageId, String imagePath, String caption, String timestamp, int likesCount) {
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
        return likesManager.readLikes().getOrDefault(getImageID2(), new ArrayList<>()).contains(currentUser);
    }


    public String getImagePath() { return imagePath; }
    public String getCaption() { return caption; }
    public int getLikesCount() { return likesCount; }
    public List<String> getComments() { return comments; }
    public String getTimestamp() { return timestamp; }


    public String getImageID() {
        return new File(this.getImagePath()).getName().split("\\.")[0];
    }

    public int getImageID2() {
        try {
            String filename = new File(this.getImagePath()).getName().split("\\.")[0];
            return Integer.parseInt(filename);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Filename does not contain a valid integer ID", e);
        }
    }

    public User getOwner() {
        String filePath = "src/img/image_details.txt";
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.contains("ImageID: " + this.getImageID() + ",")) {
                    String[] parts = line.split(", ");
                    for (String part : parts) {
                        if (part.startsWith("Username: ")) {
                            return new User(part.split(": ")[1]);
                        }
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
        return null;
    }

}
