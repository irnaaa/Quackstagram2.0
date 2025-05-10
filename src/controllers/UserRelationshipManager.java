package controllers;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserRelationshipManager {

    private Connection conn;
    private Statement stmt;

    public UserRelationshipManager() {
        try{
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/quakstagram",
                    "root", "123456");
            stmt = conn.createStatement();
        }
        catch(SQLException e){
            e.printStackTrace();
        }
    }

    public List<Integer> getFollowers(int userID) {
        List<Integer> followers = new ArrayList<>();
        try {
            ResultSet rs = stmt.executeQuery("SELECT * FROM followers");
            while (rs.next()) {
                if (rs.getInt("followedID") == userID){
                    followers.add(rs.getInt("followerID"));
                }
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return followers;
    }

    public List<Integer> getFollowingIDs (int userID) {
        List<Integer> followees = new ArrayList<>();
        try {
            ResultSet rs = stmt.executeQuery("SELECT * FROM followers");
            while (rs.next()) {
                if (rs.getInt("followerID") == userID){
                    followees.add(rs.getInt("followedID"));
                }
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return followees;
    }

    public List<String> getFollowing (int userID) {
        List<String> following = new ArrayList<>();
        List<Integer> followingIDs = getFollowingIDs(userID);

        try {
            ResultSet rs = stmt.executeQuery("SELECT * FROM usernames");
            while (rs.next()) {
                if (followingIDs.contains(rs.getInt("userID"))) {
                    following.add(rs.getString("username"));
                }
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return following;
    }

    public void followUser (int followerID, int followedID) {
        String sql = "INSERT INTO followers (followedID, followerID) VALUES (?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, followedID);
            pstmt.setInt(2, followerID);
            pstmt.executeUpdate();
            System.out.println("Relationship added successfully.");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void unfollowUser(int followerID, int followedID) {
        String sql = "DELETE FROM followers WHERE followedID = ? AND followerID = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, followedID);
            pstmt.setInt(2, followerID);
            int rowsAffected = pstmt.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Relationship removed successfully.");
            } else {
                System.out.println("No such relationship found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean isAlreadyFollowing(int followerID, int followedID) {
        try {
            ResultSet rs = stmt.executeQuery("SELECT * FROM followers");
            while (rs.next()) {
                if (rs.getInt("followedID") == followedID &&
                        rs.getInt("followerID") == followerID) {
                    System.out.println("Relationship already followed.");
                    return true;
                }
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
        return false;
    }

}
