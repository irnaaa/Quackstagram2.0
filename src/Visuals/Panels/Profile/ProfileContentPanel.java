package Visuals.Panels.Profile;

import user.Picture;
import user.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class ProfileContentPanel extends JPanel {

    private static final int WIDTH = 300;
    private static final int GRID_IMAGE_SIZE = WIDTH /3;
    private final User user;

    public ProfileContentPanel(User user) {
        this.user = user;
        setLayout(new GridLayout(0,3,5,5));

    }

    public void initializeImageGrid () {
        removeAll();
        List<Picture> pictures = user.getPosts();

        for (Picture picture : pictures) {
            ImageIcon imageIcon = new ImageIcon(new ImageIcon(picture.getImagePath())
                    .getImage()
                    .getScaledInstance(GRID_IMAGE_SIZE, GRID_IMAGE_SIZE, Image.SCALE_SMOOTH)
            );

            JLabel imageLabel = new JLabel(imageIcon);
            imageLabel.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseClicked(MouseEvent e) {
                    displayImage(imageIcon);

                }
            });

            add(imageLabel);
        }
        revalidate();
        repaint();
    }

    private void displayImage(ImageIcon image){
        removeAll();
        setLayout(new BorderLayout());

        JPanel detailedViewPanel = new JPanel(new BorderLayout());

        JLabel imageLabel = new JLabel(image);
        imageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        detailedViewPanel.add(imageLabel, BorderLayout.CENTER);

        JButton backButton = new JButton("Back");
        backButton.addActionListener(_ -> {
            removeAll();
            setLayout(new GridLayout(0, 3, 5, 5));
            initializeImageGrid();
        });

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(backButton, BorderLayout.WEST);

        detailedViewPanel.add(bottomPanel, BorderLayout.SOUTH);
        add(detailedViewPanel, BorderLayout.CENTER);
        revalidate();
        repaint();

    }
}
