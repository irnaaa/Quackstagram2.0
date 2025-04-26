package Visuals.Panels.Profile;

import user.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Stream;

public class ProfileContentPanel extends JPanel {

    private static final int WIDTH = 300;
    private static final int GRID_IMAGE_SIZE = WIDTH /3;
    private final User currentUser;

    public ProfileContentPanel(User currentUser) {
        this.currentUser = currentUser;
        setLayout(new GridLayout(0,3,5,5));

    }

    public void initializeImageGrid(){
        removeAll();

        Path imageDir = Paths.get("src/img", "uploaded");
        try (Stream<Path> paths = Files.list(imageDir)) {
            paths.filter(path -> path.getFileName().toString().startsWith(currentUser.getUsername() + "_"))

                    .forEach(path -> {
                        ImageIcon imageIcon = new ImageIcon(
                                new ImageIcon(path.toString())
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

                    });

        } catch (IOException e){
            e.printStackTrace();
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
