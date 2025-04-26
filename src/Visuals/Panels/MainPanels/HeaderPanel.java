package Visuals.Panels.MainPanels;

import Visuals.UI.UI;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class HeaderPanel extends JPanel {
        private BufferedImage backgroundImage;

    public HeaderPanel(String title, String imagePath) {
            setLayout(new BorderLayout());
            setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));

            if (imagePath != null) {
                try {
                    backgroundImage = ImageIO.read(new File(imagePath));
                    setOpaque(false);
                } catch (IOException e) {
                    e.printStackTrace();
                    System.err.println("Could not load header background image: " + e.getMessage());
                    setBackground(new Color(51, 51, 51));
                }
            } else {
                setBackground(new Color(51, 51, 51));
            }

            JLabel lblTitle = new JLabel(title, SwingConstants.CENTER) {
                @Override
                protected void paintComponent(Graphics g) {
                    Graphics2D g2d = (Graphics2D) g.create();

                    g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                    g2d.setColor(new Color(255, 255, 255, 235));

                    FontMetrics fm = g2d.getFontMetrics();
                    int textWidth = fm.stringWidth(getText());
                    int textHeight = fm.getHeight();

                    int ovalWidth = textWidth + 40;
                    int ovalHeight = textHeight + 20;

                    int x = (getWidth() - ovalWidth) / 2;
                    int y = (getHeight() - ovalHeight) / 2;

                    g2d.fillOval(x, y, ovalWidth, ovalHeight);

                    g2d.dispose();
                    super.paintComponent(g);
                }
            };

            lblTitle.setPreferredSize(new Dimension(150, 40));
            lblTitle.setFont(new Font("Dialog", Font.BOLD, 16));
            lblTitle.setForeground(Color.BLACK);
            lblTitle.setOpaque(false);

            add(lblTitle, BorderLayout.CENTER);
            setPreferredSize(new Dimension(UI.WIDTH, 40));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (backgroundImage != null) {
                Graphics2D g2d = (Graphics2D) g.create();

                g2d.drawImage(backgroundImage, 0, 0, getWidth(), getHeight(), this);

                g2d.dispose();
            }
        }
}

