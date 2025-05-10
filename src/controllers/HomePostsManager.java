package controllers;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.SQLException;
import java.util.*;

import Visuals.Images.DisplayImage;
import user.Picture;

public class HomePostsManager {
    private DisplayImage displayImage;

    public HomePostsManager(DisplayImage imageDisplay) {
        this.displayImage = displayImage;
    }

    public List<Picture> loadPosts() {
        List<Picture> postList = new ArrayList<>();
        List<String> followedUsers = new UserRelationshipManager().getFollowing(CurrentUserData.getUserID());
        System.out.println(followedUsers);

        try (BufferedReader reader = Files.newBufferedReader(Paths.get("src/img", "image_details.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] details = line.split(", ");
                if (details.length < 5) {
                    continue;
                }
                String imagePoster = details[1].split(": ")[1];
                if (followedUsers.contains(imagePoster)) {
                    String imageId = details[0].split(": ")[1];
                    String imagePath = "src/img/uploaded/" + details[0].split(": ")[1] + ".png"; // Assuming PNG format
                    String description = details[2].split(": ")[1];
                    String timestamp = details[3].split(": ")[1];
                    int likes = Integer.parseInt(details[4].split(": ")[1]);

                    Picture post = new Picture(imageId, imagePath, description, timestamp, likes);
                    postList.add(post);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        postList.sort(Comparator.comparing(Picture::getTimestamp).reversed());
        return postList;
    }

    public void handleLikeAction(Picture post) {
        ImageLikesManager imageLikesManager = new ImageLikesManager();
        String currentUsername = CurrentUserData.getUsername();
        if (currentUsername.isEmpty()) {
            System.err.println("Error: No logged-in user found.");
            return;
        }
        try {
            imageLikesManager.likeImage(post);
        } catch (SQLException e){
            e.printStackTrace();
        }
    }

    public Picture getPictureFromPostData(String[] postData) {
        String user = postData[0];
        String caption = postData[1];
        String likesCountString = postData[2].replace("Likes: ", "");
        int likesCount = Integer.parseInt(likesCountString);
        String imagePath = postData[3];
        String timestamp = postData[4];

        return new Picture(imagePath, user, caption, timestamp, likesCount);
    }
}
