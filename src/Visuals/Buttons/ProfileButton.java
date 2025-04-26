package Visuals.Buttons;


import Visuals.UI.ProfileUI;
import user.User;

import javax.swing.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class ProfileButton extends Buttons {
    public ProfileButton(JFrame frame) {
        super("src/img/icons/profile.png", frame);
    }


    protected void performAction() {
        initialFrame.dispose();
        String loggedInUsername = "";

        try (BufferedReader reader = Files.newBufferedReader(Paths.get("src/data", "users.txt"))) {
            String line = reader.readLine();
            if (line != null) {
                loggedInUsername = line.split(":")[0].trim();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        User user = new User(loggedInUsername);
        ProfileUI profileUI = new ProfileUI(user);
        profileUI.setVisible(true);
    }
}
