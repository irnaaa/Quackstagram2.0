package controllers;

import user.Picture;
import user.User;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PostManager {
    private User user;
    private static List<Picture> pictures;

    public PostManager(User user) {
        this.user = user;
        this.pictures = new ArrayList<>();
        readPicturesFromDB();
    }

    public List<Picture> getPictures() {
        return pictures;
    }



    private void readPicturesFromDB() {
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/quakstagram", "root", "123456");

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM images");

            while (rs.next()){
                if(rs.getString("username").equals(user.getUsername())) {
                    int imageId = rs.getInt("imageID");
                    String imagePath = "src/img/uploaded/" + imageId + ".png";
                    String caption = rs.getString("caption");
                    String timestamp = rs.getString("post_time_stamp");
                    int likesNumber = rs.getInt("likes_number");
                    Picture post = new Picture(imageId, imagePath, caption, timestamp, likesNumber);
                    this.pictures.add(post);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
