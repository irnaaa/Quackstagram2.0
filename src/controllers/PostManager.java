package controllers;

import user.Picture;
import user.User;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class PostManager {
    private User user;
    private static List<Picture> pictures;

    public PostManager(User user) {
        this.user = user;
        this.pictures = new ArrayList<>();
        readPicturesFromFile();
    }

    public List<Picture> getPictures() {
        return pictures;
    }

    private void readPicturesFromFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader("src/img/image_details.txt"))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(", ");

                if (parts.length >= 5 && parts[1].equals("Username: " + user.getUsername())) {
                    String imageID = parts[0].split(": ")[1];
                    String caption = parts[2].split(": ")[1];
                    String timestamp = parts[3].split(": ")[1];
                    int likesCount = Integer.parseInt(parts[4].split(": ")[1]);

                    String filePath = "img/uploaded/" + imageID + ".png";

                    Picture picture = new Picture(imageID, filePath, caption, timestamp, likesCount);

                    this.pictures.add(picture);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
