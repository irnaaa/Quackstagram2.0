package Visuals.Panels.Home;

import controllers.HomePostsManager;
import user.Picture;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class ContentPanelPopulator {
    private static final int IMAGE_WIDTH = 200;
    private static final int IMAGE_HEIGHT = 150;
    private static final Color LIKE_BUTTON_COLOR = new Color(255, 90, 95);

    public static void populateContentPanel(JPanel panel, String[][] sampleData, HomePostsManager homePostsManager) {
        for (String[] postData : sampleData) {
            JPanel itemPanel = new JPanel();
            itemPanel.setLayout(new BoxLayout(itemPanel, BoxLayout.Y_AXIS));
            itemPanel.setBackground(Color.WHITE);
            itemPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
            itemPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

            JLabel nameLabel = new JLabel(postData[0]);
            nameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

            JLabel imageLabel = new JLabel();
            imageLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            imageLabel.setPreferredSize(new Dimension(IMAGE_WIDTH, IMAGE_HEIGHT));
            imageLabel.setBorder(BorderFactory.createLineBorder(Color.BLACK));

            try {
                BufferedImage originalImage = ImageIO.read(new File(postData[3]));
                BufferedImage croppedImage = originalImage.getSubimage(0, 0,
                        Math.min(originalImage.getWidth(), IMAGE_WIDTH),
                        Math.min(originalImage.getHeight(), IMAGE_HEIGHT));
                ImageIcon imageIcon = new ImageIcon(croppedImage);
                imageLabel.setIcon(imageIcon);
            } catch (IOException ex) {
                imageLabel.setText("Image not found");
            }

            JLabel descriptionLabel = new JLabel(postData[1]);
            descriptionLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

            JLabel likesLabel = new JLabel(postData[2]);
            likesLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

            JButton likeButton = new JButton("❤");
            likeButton.setAlignmentX(Component.LEFT_ALIGNMENT);
            likeButton.setBackground(LIKE_BUTTON_COLOR);
            likeButton.setOpaque(true);
            likeButton.setBorderPainted(false);

            likeButton.addActionListener(_ -> {
                String imageId = new File(postData[3]).getName().split("\\.")[0];
                String imagePath = postData[3];
                String caption = postData[1];
                String timestamp = "";

                try (BufferedReader reader = Files.newBufferedReader(Paths.get("src/img", "image_details.txt"))) {
                    String line;
                    while ((line = reader.readLine()) != null) {
                        if (line.contains("ImageID: " + imageId)) {
                            String[] parts = line.split(", ");
                            timestamp = parts[3].split(", ")[1];
                            break;
                        }
                    }
                } catch (IOException ex) {
                    ex.printStackTrace();
                }

                int likesCount = Integer.parseInt(postData[2].replace("Likes: ", "")); //
                homePostsManager.handleLikeAction(new Picture(imageId, imagePath, caption, timestamp, likesCount));
            });

            itemPanel.add(nameLabel);
            itemPanel.add(imageLabel);
            itemPanel.add(descriptionLabel);
            itemPanel.add(likesLabel);
            itemPanel.add(likeButton);

            panel.add(itemPanel);

            imageLabel.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    homePostsManager.getPictureFromPostData(postData);
                }
            });

            JPanel spacingPanel = new JPanel();
            spacingPanel.setPreferredSize(new Dimension(IMAGE_WIDTH - 10, 5));
            spacingPanel.setBackground(new Color(230, 230, 230));
            panel.add(spacingPanel);
        }
    }
}
