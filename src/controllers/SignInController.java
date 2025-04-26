package controllers;

import Visuals.UI.ProfileUI;
import user.User;
import Visuals.UI.SignInUI;
import Visuals.UI.SignUpUI;

import javax.swing.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class SignInController {
    private SignInUI signInUI;

    public SignInController(SignInUI signInUI) {
        this.signInUI = signInUI;
    }

    public boolean handleSignIn(String username, String password) {
        if (Authenticate.verifyCredentials(username, password)) {
            User user = Authenticate.getUser(username, password);
            JOptionPane.showMessageDialog(signInUI, "Login Successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
            signInUI.dispose();
            SwingUtilities.invokeLater(() -> new ProfileUI(user).setVisible(true));
            updateCurrentUser(username);
            return true;
        } else {
            JOptionPane.showMessageDialog(signInUI, "Invalid credentials", "Error", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public void openSignUpPage() {
        signInUI.dispose();
        SwingUtilities.invokeLater(() -> new SignUpUI().setVisible(true));
    }

    private void updateCurrentUser(String newUsername) {
        Path filePath = Paths.get("src/data", "users.txt");

        try {
            String line = Files.readString(filePath).trim();

            String status = line.substring(line.indexOf(":"));

            String updatedLine = newUsername + status;

            Files.writeString(filePath, updatedLine);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

