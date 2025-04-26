package Visuals.Panels.Home;

import Visuals.Panels.Explore.UserProfileOpener;
import Visuals.UI.QuackstagramHomeUI;
import Visuals.UI.UI;
import controllers.HomePostsManager;
import user.Picture;
import user.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PostPanel extends JPanel{
    private final Picture post;
    private final User user;
    private JLabel likesLabel;
    private final HomePostsManager homePostsManager;
    private final UserProfileOpener profileOpener;

    public PostPanel(User user, Picture post, HomePostsManager homePostsManager, UI parentFrame) {
        this.post = post;
        this.user = user;
        this.homePostsManager = homePostsManager;
        this.profileOpener = new UserProfileOpener(parentFrame);
        initializeUI();
    }

    public void initializeUI() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));

        JPanel namePanel = new JPanel();
        namePanel.setLayout(new FlowLayout(FlowLayout.LEFT));
        namePanel.setOpaque(false);

        String nameLabel = user.getUsername();
        JButton nameButton = new JButton(nameLabel);
        nameButton.setPreferredSize(new Dimension(100, 30));
        nameButton.setMargin(new Insets(5, 5, 5, 5));

        JLabel imageLabel = createImageLabel(post.getImagePath());
        JLabel descriptionLabel = new JLabel(post.getCaption(), SwingConstants.CENTER);
        
        likesLabel = new JLabel("Likes: " + post.getLikesCount(), SwingConstants.CENTER);

        JPanel likePanel = new JPanel();
        likePanel.setLayout(new FlowLayout(FlowLayout.LEFT, 5, 0));
        likePanel.setMaximumSize(new Dimension(QuackstagramHomeUI.WIDTH / 2, 30));
        likePanel.setOpaque(false);

        JButton likeButton = new JButton("❤");
        updateLikeButtonDesign(likeButton, post.isLiked());

        likeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                homePostsManager.handleLikeAction(post);
                //post.like();
                likesLabel.setText("Likes: " + post.getLikesCount());
                updateLikeButtonDesign(likeButton, post.isLiked());
            }
        });

        nameButton.addActionListener(_ -> profileOpener.openUserProfile(nameLabel));
        namePanel.add(nameButton);

        likePanel.add(likeButton, BorderLayout.WEST);
        likePanel.add(likesLabel, BorderLayout.CENTER);

        add(namePanel, BorderLayout.NORTH);
        add(imageLabel, BorderLayout.CENTER);
        add(descriptionLabel, BorderLayout.SOUTH);
        add(likePanel, BorderLayout.SOUTH);
    }

    private JLabel createImageLabel(String imagePath) {
        JLabel imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        imageLabel.setVerticalAlignment(JLabel.CENTER);

        try {
            ImageIcon imageIcon = new ImageIcon(imagePath);
            Image image = imageIcon.getImage();
            Image scaledImage = image.getScaledInstance(QuackstagramHomeUI.IMAGE_WIDTH, -1, Image.SCALE_SMOOTH);
            imageLabel.setIcon(new ImageIcon(scaledImage));
        } catch (Exception ex) {
            imageLabel.setText("Image not found");
        }

        return imageLabel;
    }

    private void updateLikeButtonDesign(JButton likeButton, boolean isLiked) {
        if (isLiked) {
            likeButton.setOpaque(true);
            likeButton.setBorderPainted(false);
            likeButton.setBackground(Color.RED);
            likeButton.setForeground(Color.WHITE);
        } else {
            likeButton.setBackground(Color.WHITE);
            likeButton.setForeground(Color.BLACK);
        }
    }
}
