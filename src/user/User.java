package user;

import controllers.PostManager;
import controllers.UserRelationshipManager;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.sql.*;

public class User {
    private String username;
    private String bio;
    private String password;
    private final PostManager postManager;
    private final UserRelationshipManager userRelationshipManager;
    private int userID;

    public User(String username, String bio, String password) {
        this.username = username;
        this.bio = bio;
        this.password = password;
        this.postManager = new PostManager(this);
        this.userRelationshipManager = new UserRelationshipManager();
    }

    public User(String username) {
        this.username = username;
        this.postManager = new PostManager(this);
        this.userRelationshipManager = new UserRelationshipManager();
        readCredentialsFromFile();
    }

    public User(int userID){
        this.userID = userID;
        this.postManager = new PostManager(this);
        this.userRelationshipManager = new UserRelationshipManager();
        try{
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/quakstagram", "root", "");

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM USERNAMES");

            while (rs.next()){
                if (userID == rs.getInt("userID")){
                    this.username = rs.getString("username");
                    break;
                }
            }
            if (this.username == null){
                throw new SQLException("Username not found");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    public String getUsername() {
        return username;
    }

    public String getBio() {
        return bio;
    }

    public int getPostsCount() {
        return this.postManager.getPictures().size();
    }

    public int getFollowersCount() {
        return userRelationshipManager.getFollowers(username).size();
    }

    public int getFollowingCount() {
        return userRelationshipManager.getFollowing(this.username).size();
    }

    private void readCredentialsFromFile() {
        String filePath = "src/data/credentials.txt";
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(":", 3);
                if (parts.length == 3 && parts[0].equals(username)) {
                    this.password = parts[1];
                    this.bio = parts[2];
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    @Override
    public String toString() {
        return username + ":" + bio + ":" + password;
    }

}