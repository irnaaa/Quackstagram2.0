package user;

import controllers.PostManager;
import controllers.UserRelationshipManager;

import java.sql.*;
import java.util.List;

public class User {
    private String username;
    private String bio;
    private String password;
    private final PostManager postManager;
    private final UserRelationshipManager userRelationshipManager;
    private int userID;

//    public User(String username, String bio, String password, int userID) {
//        this.username = username;
//        this.bio = bio;
//        this.password = password;
//        this.userID = userID;
//        this.postManager = new PostManager(this);
//        this.userRelationshipManager = new UserRelationshipManager();
//    }

    public User(String username) {
        this.username = username;
        try{
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/quakstagram", "root", "123456");

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM USERNAMES");

            while (rs.next()){
                if (username.equals(rs.getString("username"))){
                    this.userID = rs.getInt("userID");
                    break;
                }
            }
            if (this.userID == 0){
                throw new SQLException("User not found");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        readCredentialsFromDatabase();

        this.postManager = new PostManager(this);
        this.userRelationshipManager = new UserRelationshipManager();
    }

    public User(int userID){
        this.userID = userID;
        try{
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/quakstagram", "root", "123456");
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM USERNAMES");

            while (rs.next()){
                if (userID == rs.getInt("userID")){
                    this.username = rs.getString("username");
                    break;
                }
            }
            if (this.username == null){
                throw new SQLException("User not found");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        readCredentialsFromDatabase();

        this.postManager = new PostManager(this);
        this.userRelationshipManager = new UserRelationshipManager();
    }


    public String getUsername() {
        return username;
    }

    public String getBio() {
        return bio;
    }

    public List<Picture> getPosts() {
        return this.postManager.getPictures();
    }

    public int getPostsCount() {
        return this.postManager.getPictures().size();
    }

    public int getFollowersCount() {
        return userRelationshipManager.getFollowers(this.userID).size();
    }

    public int getFollowingCount() {
        return userRelationshipManager.getFollowing(this.userID).size();
    }


    public int getUserID() {
        return userID;
    }

    private void readCredentialsFromDatabase() {
        try{
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/quakstagram", "root", "123456");
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM ACCOUNTS");

            while (rs.next()){
                if (rs.getInt("userID") == this.userID){
                    this.password = rs.getString("passkey");
                    this.bio = rs.getString("bio");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }


    @Override
    public String toString() {
        return username + ":" + bio + ":" + password;
    }



}
