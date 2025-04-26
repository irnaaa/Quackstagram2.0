package Visuals.Panels.Profile;

import Visuals.Buttons.FollowButton;
import controllers.CurrentUsernameExtractor;
import controllers.UserRelationshipManager;
import user.User;

import javax.swing.*;
import java.awt.*;

public class ProfileHeaderPanel extends JPanel {

    private static final int PROFILE_IMAGE_SIZE = 60;

    private final User userToDisplay;
    private final boolean isCurrentUser;

    public ProfileHeaderPanel(User user) {
        setLayout(new BorderLayout(0, 0));

        DefaultProfileHeaderPanel headerPanel = new DefaultProfileHeaderPanel();
        add(headerPanel, BorderLayout.NORTH);

        JPanel profileContentPanel = new JPanel();
        profileContentPanel.setLayout(new BoxLayout(profileContentPanel, BoxLayout.Y_AXIS));
        profileContentPanel.setBackground(Color.LIGHT_GRAY);

        this.userToDisplay = user;

        String currentUsername = CurrentUsernameExtractor.getUsername();
        isCurrentUser = currentUsername.equals(userToDisplay.getUsername());

        JPanel topHeaderPanel = buildTopHeaderPanel();
        profileContentPanel.add(topHeaderPanel);

        JPanel profileNamePanel = buildPersonalProfilePanel();
        profileContentPanel.add(profileNamePanel);

        add(profileContentPanel, BorderLayout.CENTER);
    }


    private JPanel buildTopHeaderPanel() {
        JPanel topHeaderPanel = new JPanel(new BorderLayout(10,0));
        topHeaderPanel.setBackground(new Color(249, 249, 249));

        ImageIcon profileImage = new ImageIcon(
                new ImageIcon("src/img/storage/profile/" + userToDisplay.getUsername() + ".png")
                        .getImage().getScaledInstance(PROFILE_IMAGE_SIZE, PROFILE_IMAGE_SIZE, Image.SCALE_SMOOTH)
        );

        JLabel profileImageLabel = new JLabel(profileImage);
        profileImageLabel.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));
        topHeaderPanel.add(profileImageLabel, BorderLayout.WEST);

        JPanel statsPanel = buildStatsPanel();

        topHeaderPanel.add(statsPanel, BorderLayout.EAST);

        return topHeaderPanel;
    }

    private JPanel buildStatsPanel () {
        JPanel statsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10,0));
        statsPanel.setBackground(new Color(249, 249, 249));
        statsPanel.setBorder(BorderFactory.createEmptyBorder(25,0,10,0));

        statsPanel.add(createStatLabel(String.valueOf(userToDisplay.getPostsCount()),"Posts"));
        statsPanel.add(createStatLabel(String.valueOf(userToDisplay.getFollowersCount()),"Followers"));
        statsPanel.add(createStatLabel(String.valueOf(userToDisplay.getFollowingCount()),"Following"));

        return statsPanel;
    }

    private JPanel buildPersonalProfilePanel() {
        JPanel personalProfilePanel = new JPanel(new BorderLayout());
        personalProfilePanel.setBackground(new Color(249, 249, 249));

        JLabel userNameLabel = new JLabel(userToDisplay.getUsername());
        userNameLabel.setFont(new Font("Arial", Font.BOLD, 14));
        userNameLabel.setBorder(BorderFactory.createEmptyBorder(10,10,0,10));

        JTextArea profileBio = new JTextArea(userToDisplay.getBio());
        profileBio.setEditable(false);
        profileBio.setFont(new Font("Arial", Font.BOLD, 12));
        profileBio.setBackground(new Color(249, 249, 249));
        profileBio.setBorder(BorderFactory.createEmptyBorder(0,10,10,10));

        personalProfilePanel.add(userNameLabel, BorderLayout.NORTH);
        personalProfilePanel.add(profileBio, BorderLayout.CENTER);

        JButton followEditButton = configureFollowButton();
        personalProfilePanel.add(followEditButton, BorderLayout.SOUTH);

        return personalProfilePanel;
    }

    private JLabel createStatLabel (String number, String text){
        JLabel label = new JLabel(
                "<html><div style='text-align: center;'>" + number + "<br/>" + text + "</div></html>",
                SwingConstants.CENTER
        );
        label.setFont(new Font("Arial", Font.BOLD, 12));
        label.setForeground(Color.BLACK);
        return label;
    }

    private JButton configureFollowButton() {
        JButton followButton;
        if (isCurrentUser) {
            followButton = new JButton("Edit Profile");
        }
        else {
            UserRelationshipManager manager = new UserRelationshipManager();
            followButton = new FollowButton(manager, userToDisplay.getUsername());
        }
        return followButton;
    }
}
