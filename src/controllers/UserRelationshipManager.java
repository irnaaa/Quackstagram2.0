package controllers;

import java.io.*;
import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserRelationshipManager {

    private final String followersFilePath = "src/data/followers.txt";

    private Connection conn;
    private Statement stmt;

    private Map<Integer, List<Integer>> followings = new HashMap<>();
    private Map<Integer, List<Integer>> followers;

//    public UserRelationshipManager() {
//        try{
//            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/quakstagram",
//                    "root", "");
//            stmt = conn.createStatement();
//
//            followers = readFollowers();
//            followings = readFollowings();
//        }
//        catch(SQLException e){
//            e.printStackTrace();
//        }
//    }

    private Map<Integer, List<Integer>> readFollowers() throws SQLException {
        Map<Integer, List<Integer>> followers = new HashMap<>();

        ResultSet rs = stmt.executeQuery("SELECT * FROM followers");
        while (rs.next()){
            followers.putIfAbsent(rs.getInt("followedID"), new ArrayList<>());
            followers.get(rs.getInt("followedID")).add(rs.getInt("followerID"));
        }
        return followers;
    }

    private Map<Integer, List<Integer>> readFollowings() throws SQLException {
        Map<Integer, List<Integer>> followings = new HashMap<>();

        ResultSet rs = stmt.executeQuery("SELECT * FROM followers");
        while (rs.next()){
            followings.putIfAbsent(rs.getInt("followerID"), new ArrayList<>());
            followings.get(rs.getInt("followerID")).add(rs.getInt("followedID"));
        }
        return followings;
    }

    private void followUser (int followedID, int followerID) {
        String sql = "INSERT INTO followers (followedID, followerID) VALUES (?, ?)";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, followedID);
            pstmt.setInt(2, followerID);
            pstmt.executeUpdate();
            System.out.println("Relationship added successfully.");

            // Optional: Update in-memory map
            followers.putIfAbsent(followedID, new ArrayList<>());
            followers.get(followedID).add(followerID);

            followings.putIfAbsent(followerID, new ArrayList<>());
            followings.get(followerID).add(followedID);

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void unfollowUser(int followedID, int followerID) {
        String sql = "DELETE FROM followers WHERE followedID = ? AND followerID = ?";
        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, followedID);
            pstmt.setInt(2, followerID);
            int rowsAffected = pstmt.executeUpdate();

            if (followers.containsKey(followedID)) {
                followers.get(followedID).remove(Integer.valueOf(followerID));
                if (followers.get(followedID).isEmpty()) {
                    followers.remove(followedID);
                }
            }

            if (followings.containsKey(followerID)) {
                followings.get(followerID).remove(Integer.valueOf(followedID));
                if (followings.get(followerID).isEmpty()) {
                    followings.remove(followerID);
                }
            }

            if (rowsAffected > 0) {
                System.out.println("Relationship removed successfully.");
            } else {
                System.out.println("No such relationship found.");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public void followUser(String follower, String followed) {
        if (!isAlreadyFollowing(follower, followed)) {
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(followersFilePath, true))) {
                writer.write(follower + ":" + followed);
                writer.newLine();
            }
            catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public void unfollowUser(String follower, String followed) {
        List<String> updatedLines = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(followersFilePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.equals(follower + ":" + followed)) {
                    updatedLines.add(line);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(followersFilePath))) {
            for (String line : updatedLines) {
                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public boolean isAlreadyFollowing(int followerID, int followedID) {
        if (followers.containsKey(followedID)) {
            if (followers.get(followedID).contains(followerID)) {
                return true;
            }
        }
        return false;
    }

    public List<Integer> getFollowers(int followedID) {
        return followers.get(followedID);
    }

    public List<Integer> getFollowing(int followerID) {
        return followings.get(followerID);
    }

    public boolean isAlreadyFollowing(String follower, String followed) {
        try (BufferedReader reader = new BufferedReader(new FileReader(followersFilePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.equals(follower + ":" + followed)) {
                    return true;
                }
            }
        }
        catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<String> getFollowers(String username) {
        List<String> followers = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(followersFilePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":");
                if (parts[1].equals(username)) {
                    followers.add(parts[0]);
                }
            }
        }
        catch (IOException e) {
            e.printStackTrace();
        }
        return followers;
    }

    public List<String> getFollowing(String username) {
        List<String> following = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(followersFilePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":");
                if (parts[0].equals(username)) {
                    following.add(parts[1]);
                }
            }
        }
        catch (IOException e) {
            e.printStackTrace();
        }
        return following;
    }
}
