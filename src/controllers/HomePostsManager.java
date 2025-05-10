package controllers;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.*;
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

        try{
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/quakstagram", "root", "123456");

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM images");

            while (rs.next()){
                if(followedUsers.contains(rs.getString("username"))){
                    int imageId = rs.getInt("imageID");
                    String imagePath = "src/img/uploaded/" + imageId + ".png";
                    String caption = rs.getString("caption");
                    String timestamp = rs.getString("post_time_stamp");
                    int likesNumber = rs.getInt("likes_number");
                    Picture post = new Picture(imageId, imagePath, caption, timestamp, likesNumber);
                    postList.add(post);
                }
            }
        } catch (SQLException e) {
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
}
