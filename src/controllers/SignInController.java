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
import java.sql.*;

public class SignInController {
    private SignInUI signInUI;

    public SignInController(SignInUI signInUI) {
        this.signInUI = signInUI;
    }

    public void handleSignIn(String username, String password) {
        if (Authenticate.verifyCredentials(username, password)) {
            User user = Authenticate.getUser(username);
            JOptionPane.showMessageDialog(signInUI, "Login Successful!", "Success", JOptionPane.INFORMATION_MESSAGE);
            signInUI.dispose();
            SwingUtilities.invokeLater(() -> new ProfileUI(user).setVisible(true));
            updateCurrentUser(username);
//            return true;
        } else {
            JOptionPane.showMessageDialog(signInUI, "Invalid credentials", "Error", JOptionPane.ERROR_MESSAGE);
//            return false;
        }
    }

    public void openSignUpPage() {
        signInUI.dispose();
        SwingUtilities.invokeLater(() -> new SignUpUI().setVisible(true));
    }

    private void updateCurrentUser(String newUsername) {
        try{
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/quakstagram", "root", "123456");

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM USERNAMES");

            while (rs.next()){
                if (rs.getString("username").equals(newUsername)){
                    CurrentUserData.userID = rs.getInt("userID");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

    }
}


