package controllers;

import user.Picture;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class ImageLikesManager {
    private Connection conn;
    private Statement stmt;

    public ImageLikesManager() {
        try{
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/quakstagram",
                    "root", "123456");
            stmt = conn.createStatement();
        }
        catch(SQLException e){
            e.printStackTrace();
        }
    }

    public void likeImage(Picture post) throws SQLException {
        int imageId = post.getImageID2();
        String currentUser = CurrentUserData.getUsername();

        boolean hasLiked = false;

        String checkSql = "SELECT 1 FROM likes WHERE imageID = ? AND username = ?";
        try (PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {
            checkStmt.setInt(1, imageId);
            checkStmt.setString(2, currentUser);
            ResultSet rs = checkStmt.executeQuery();
            hasLiked = rs.next();
        }

        if (!hasLiked) {
            saveToLikesDB(imageId, currentUser);
            post.incrementLikesCount();
        } else {
            deleteFromLikesDB(imageId, currentUser);
            post.decrementLikesCount();
        }

        updateImagesDB(imageId, post.getLikesCount());
    }

    public Map<Integer, List<String>> readLikes() {
        Map<Integer, List<String>> likesMap = new HashMap<>();
        try{
            ResultSet rs = stmt.executeQuery("SELECT * FROM likes");

            while (rs.next()){
                likesMap.putIfAbsent(rs.getInt("imageID"), new ArrayList<>());
                likesMap.get(rs.getInt("imageID")).add(rs.getString("username"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return likesMap;
    }

    private void saveToLikesDB(int imageId, String username) throws SQLException{
        Timestamp timestamp = Timestamp.valueOf(LocalDateTime.now());
        String sql = "Insert into likes (imageID, username, timestamp) values (?, ?, ?)";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, imageId);
        pstmt.setString(2, username);
        pstmt.setTimestamp(3, timestamp);
        pstmt.executeUpdate();
    }

    private void deleteFromLikesDB(int imageId, String username) throws SQLException{
            String sql = "DELETE FROM likes WHERE imageID = ? AND username = ?";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, imageId);
            pstmt.setString(2, username);
            pstmt.executeUpdate();
            System.out.println("like deleted for " + username);
    }

    private void updateImagesDB(int imageId, int likesNumber) throws SQLException {
        String sql = "UPDATE images SET likes_number = ? WHERE imageID = ?";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, likesNumber);
        pstmt.setInt(2, imageId);
        pstmt.executeUpdate();
    }
}
