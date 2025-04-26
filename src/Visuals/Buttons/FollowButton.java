package Visuals.Buttons;

import controllers.CurrentUsernameExtractor;
import controllers.UserRelationshipManager;

import javax.swing.*;

public class FollowButton extends JButton {

    private final UserRelationshipManager userRelationshipManager;
    private final String targetUsername;
    private final String followerUsername;

    public FollowButton(UserRelationshipManager userRelationshipManager, String targetUsername) {
        this.userRelationshipManager = userRelationshipManager;
        this.targetUsername = targetUsername;
        followerUsername = CurrentUsernameExtractor.getUsername();

        updateButtonLabel();

        addActionListener(_ -> handleClick());

        setOpaque(true);
        setBorderPainted(false);

    }

    private void handleClick() {
        boolean isFollowing = userRelationshipManager.isAlreadyFollowing(followerUsername, targetUsername);

        if (isFollowing) {
            userRelationshipManager.unfollowUser(followerUsername, targetUsername);
        }else{
            userRelationshipManager.followUser(followerUsername, targetUsername);
        }
        updateButtonLabel();
    }

    private void updateButtonLabel() {
        boolean isFollowing = userRelationshipManager.isAlreadyFollowing(followerUsername, targetUsername);
        setText(isFollowing ? "Following" : "Follow");
    }
}
