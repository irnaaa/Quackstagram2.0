package Visuals.Buttons;

import controllers.CurrentUserData;
import controllers.UserRelationshipManager;

import javax.swing.*;
import java.sql.*;

public class FollowButton extends JButton {

    private final UserRelationshipManager userRelationshipManager;
    private String targetUsername;
    private String followerUsername;
    private int targetUserID;
    private int followerUserID;

//    public FollowButton(UserRelationshipManager userRelationshipManager, String targetUsername) {
//        this.userRelationshipManager = userRelationshipManager;
//        this.targetUsername = targetUsername;
//        followerUsername = CurrentUserData.getUsername();
//
//        updateButtonLabel();
//
//        addActionListener(_ -> handleClick());
//
//        setOpaque(true);
//        setBorderPainted(false);
//    }

    public FollowButton(UserRelationshipManager userRelationshipManager, int targetUserID) {
        this.userRelationshipManager = userRelationshipManager;
        this.targetUserID = targetUserID;
        this.followerUserID = CurrentUserData.getUserID();

        updateButtonLabel();
        addActionListener(_ -> handleClick2());
        setOpaque(true);
        setBorderPainted(false);
    }

//    private void handleClick() {
//        boolean isFollowing = userRelationshipManager.isAlreadyFollowing(followerUsername, targetUsername);
//
//        if (isFollowing) {
//            userRelationshipManager.unfollowUser(followerUsername, targetUsername);
//        }else{
//            userRelationshipManager.followUser(followerUsername, targetUsername);
//        }
//        updateButtonLabel();
//    }

    private void handleClick2() {
        boolean isFollowing = userRelationshipManager.isAlreadyFollowing(followerUserID, targetUserID);

        if (isFollowing) {
            userRelationshipManager.unfollowUser(followerUserID, targetUserID);
        }else{
            userRelationshipManager.followUser(followerUserID, targetUserID);
        }
        updateButtonLabel();
    }

    private void updateButtonLabel() {
        boolean isFollowing = userRelationshipManager.isAlreadyFollowing(followerUserID, targetUserID);
        setText(isFollowing ? "Following" : "Follow");
    }
}
