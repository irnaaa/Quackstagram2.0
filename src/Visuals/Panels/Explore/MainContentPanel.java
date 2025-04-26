package Visuals.Panels.Explore;


import Visuals.Images.DisplayDetailedImage;
import Visuals.UI.UI;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;

public class MainContentPanel extends JPanel {
    private final JPanel imageGridPanel;
    private final JScrollPane scrollPane;
    private final UI parentFrame;
    private final UserProfileOpener profileOpener;

    public MainContentPanel(UI parentFrame) {
        this.parentFrame = parentFrame;
        this.profileOpener = new UserProfileOpener(parentFrame);
        setLayout(new BorderLayout());

        SearchPanel searchPanel = new SearchPanel(profileOpener);
        add(searchPanel, BorderLayout.NORTH);


        imageGridPanel = new JPanel();
        imageGridPanel.setLayout(new GridLayout(0, 3, 5, 5));

        scrollPane = new JScrollPane(imageGridPanel);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        add(scrollPane, BorderLayout.CENTER);
        refreshGrid();
    }

    public void refreshGrid() {
        imageGridPanel.removeAll();
        int availableWidth = getWidth() / 3 - 10;

        File imageDir = new File("src/img/uploaded");
        if (imageDir.exists() && imageDir.isDirectory()) {
            File[] imageFiles = imageDir.listFiles((_, name) -> name.matches(".*\\.(png|jpg|jpeg)"));
            if (imageFiles != null && imageFiles.length > 0) {
                for (File imageFile : imageFiles) {
                    ImageIcon imageIcon = getScaledImageIcon(imageFile.getPath(), availableWidth);
                    JLabel imageLabel = new JLabel(imageIcon);
                    imageLabel.addMouseListener(new MouseAdapter() {
                        @Override
                        public void mouseClicked(MouseEvent e) {
                            showDetailedImage(imageFile.getPath());
                        }
                    });
                    imageGridPanel.add(imageLabel);
                }
            } else {
                imageGridPanel.add(new JLabel("No images available", SwingConstants.CENTER));
            }
        }
        revalidate();
        repaint();
    }

    private ImageIcon getScaledImageIcon(String imagePath, int size) {
        return new ImageIcon(new ImageIcon(imagePath).getImage().getScaledInstance(size, size, Image.SCALE_SMOOTH));
    }

    private void showDetailedImage(String imagePath) {
        removeAll();
        setLayout(new BorderLayout());

        JPanel backButtonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        JButton backButton = new JButton("Back");
        backButton.addActionListener(_ -> returnToGridView());
        backButtonPanel.add(backButton);

        DisplayDetailedImage detailedImage = new DisplayDetailedImage(parentFrame, imagePath);
        detailedImage.readImageDetails();

        JButton usernameButton = new JButton(detailedImage.getUsername());
        JLabel timeLabel = new JLabel(detailedImage.getTimeSincePosting());

        JPanel userInfoPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        userInfoPanel.add(usernameButton);
        userInfoPanel.add(timeLabel);

        usernameButton.addActionListener(_ -> profileOpener.openUserProfile(detailedImage.getUsername()));

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(backButtonPanel, BorderLayout.WEST);
        topPanel.add(userInfoPanel, BorderLayout.CENTER);

        JPanel metadataPanel = new JPanel();
        metadataPanel.setLayout(new BoxLayout(metadataPanel, BoxLayout.Y_AXIS));
        JLabel captionLabel = new JLabel("<html><b>" + detailedImage.getBio() + "</b></html>");
        JLabel likesLabel = new JLabel("Likes: " + detailedImage.getLikes());
        metadataPanel.add(captionLabel);
        metadataPanel.add(likesLabel);

        JLabel imageLabel = new JLabel();
        imageLabel.setHorizontalAlignment(JLabel.CENTER);

        imageLabel.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                int newWidth = imageLabel.getWidth();
                int newHeight = imageLabel.getHeight();
                imageLabel.setIcon(detailedImage.getScaledImageIcon(imagePath, newWidth, newHeight));
            }
        });

        add(topPanel, BorderLayout.NORTH);
        add(imageLabel, BorderLayout.CENTER);
        add(metadataPanel, BorderLayout.SOUTH);

        revalidate();
        repaint();
    }

    private void returnToGridView() {
        removeAll();
        setLayout(new BorderLayout());
        SearchPanel searchPanel = new SearchPanel(profileOpener);
        add(searchPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        refreshGrid();

        revalidate();
        repaint();
    }
}


