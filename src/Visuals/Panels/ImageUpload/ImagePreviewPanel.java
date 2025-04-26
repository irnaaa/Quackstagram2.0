package Visuals.Panels.ImageUpload;

import javax.swing.*;
import java.awt.*;

public class ImagePreviewPanel extends JLabel {
    public ImagePreviewPanel() {
        setAlignmentX(Component.CENTER_ALIGNMENT);
        setPreferredSize(new Dimension(300, 150));
        setIcon(new ImageIcon());
    }
}

