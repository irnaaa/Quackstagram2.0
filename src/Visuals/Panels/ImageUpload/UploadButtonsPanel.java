package Visuals.Panels.ImageUpload;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class UploadButtonsPanel extends JPanel {
    private final JButton uploadButton;

    public UploadButtonsPanel(ActionListener uploadAction, ActionListener saveCaptionAction) {
        setLayout(new FlowLayout());

        uploadButton = new JButton("Upload Image");
        uploadButton.addActionListener(uploadAction);
        add(uploadButton);

        JButton saveCaptionButton = new JButton("Save Caption");
        saveCaptionButton.addActionListener(saveCaptionAction);
        add(saveCaptionButton);
    }

    public JButton getUploadButton() {
        return uploadButton;
    }
}


