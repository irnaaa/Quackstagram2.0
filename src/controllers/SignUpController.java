package controllers;
import Visuals.UI.SignInUI;
import Visuals.UI.SignUpUI;

import javax.imageio.ImageIO;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;

import java.io.File;

public class SignUpController {
    private final UserCredentialHandler userCredentialHandler;
    private final SignUpUI signUpUI;

    public SignUpController(UserCredentialHandler userCredentialHandler, SignUpUI signUpUI) {
        this.userCredentialHandler = userCredentialHandler;
        this.signUpUI = signUpUI;
    }

    public void onRegisterClicked() {
        String username = signUpUI.getUsername();
        String password = signUpUI.getPassword();
        String confirmPassword = signUpUI.getConfirmPassword();
        String bio = signUpUI.getBio();

        if (userCredentialHandler.doesUsernameExist(username)) {
            signUpUI.showMessage("Username already exists. Please choose a different username.");
            return;
        }

        if (!password.equals(confirmPassword)) {
            signUpUI.showMessage("Passwords do not match.");
            return;
        }

        if (Censoring.containsCensoredWord(username.trim().toLowerCase())) {
            signUpUI.showMessage("Your username contains inappropriate or restricted content. Please choose a different username.");
            return;
        }

        if (Censoring.containsCensoredWord(bio.trim().toLowerCase())) {
            signUpUI.showMessage("Your bio contains inappropriate or restricted content. Please revise and try again.");
            return;
        }


        userCredentialHandler.saveCredentials(username, password, bio);
        signUpUI.showMessage("Registration successful!");
        navigateToSignIn();
    }

    public void handleProfilePictureUpload() {
        JFileChooser fileChooser = new JFileChooser();
        fileChooser.setFileFilter(new FileNameExtensionFilter("Image files", ImageIO.getReaderFileSuffixes()));

        if (fileChooser.showOpenDialog(signUpUI) == JFileChooser.APPROVE_OPTION) {
            File selectedFile = fileChooser.getSelectedFile();
            userCredentialHandler.saveProfilePicture(selectedFile, signUpUI.getUsername());
            signUpUI.showMessage("Picture uploaded successfully!");
        }
    }

    public void navigateToSignIn() {
        signUpUI.dispose();
        SwingUtilities.invokeLater(() -> new SignInUI().setVisible(true));
    }
}

