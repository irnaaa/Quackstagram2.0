package Visuals.UI;

import Visuals.Panels.ImageUpload.CaptionInputPanel;
import Visuals.Panels.ImageUpload.ImagePreviewPanel;
import Visuals.Panels.ImageUpload.ImageUploadHeader;
import Visuals.Panels.ImageUpload.UploadButtonsPanel;
import Visuals.Panels.MainPanels.NavigationPanel;
import controllers.CurrentUserData;
import controllers.ImageUploadManager;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.sql.SQLException;

public class ImageUploadUI extends UI {
    private final ImageUploadManager uploadManager;
    private JLabel imagePreviewLabel;
    private JTextArea bioTextArea;
    private JButton uploadButton;

    public ImageUploadUI() {
        setTitle("Upload Image");
        uploadManager = new ImageUploadManager();
        initializeUI();
    }

    private void initializeUI() {
        setLayout(new BorderLayout());
        add(new ImageUploadHeader(), BorderLayout.NORTH);
        add(createContentPanel(), BorderLayout.CENTER);
        add(new NavigationPanel(this), BorderLayout.SOUTH);
    }

    private JPanel createContentPanel() {
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        imagePreviewLabel = new ImagePreviewPanel();
        contentPanel.add(imagePreviewLabel);

        bioTextArea = new CaptionInputPanel();
        contentPanel.add(bioTextArea);

        UploadButtonsPanel buttonsPanel = new UploadButtonsPanel(this::uploadAction, this::saveCaptionAction);
        this.uploadButton = buttonsPanel.getUploadButton();
        contentPanel.add(buttonsPanel);


        return contentPanel;
    }

    private void uploadAction(ActionEvent event) {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setDialogTitle("Select an image file");
        fileChooser.setAcceptAllFileFilterUsed(false);
        fileChooser.addChoosableFileFilter(new javax.swing.filechooser.FileNameExtensionFilter("Image files", "png", "jpg", "jpeg"));

        if (fileChooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
            try {
                File selectedFile = fileChooser.getSelectedFile();
                String username = CurrentUserData.getUsername();
                Path savedImagePath = uploadManager.saveImage(selectedFile, username);
                int imageId = Integer.parseInt(savedImagePath.getFileName().toString().replaceFirst("\\.[^.]+$", ""));
                uploadManager.saveImageMetadata(imageId, username, bioTextArea.getText());

                imagePreviewLabel.setIcon(new ImageIcon(savedImagePath.toString()));
                uploadButton.setText("Upload Another Image");
                JOptionPane.showMessageDialog(this, "Image uploaded successfully!");

            } catch (IOException e) {
                JOptionPane.showMessageDialog(this, "Error saving image: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            } catch(SQLException e){
                e.printStackTrace();
            } catch(Exception e){
                e.printStackTrace();
            }
        }
    }

    private void saveCaptionAction(ActionEvent event) {
        JOptionPane.showMessageDialog(this, "Caption saved: " + bioTextArea.getText());
    }
}
