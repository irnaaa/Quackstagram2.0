package Visuals.Buttons;


import Visuals.UI.ProfileUI;
import controllers.CurrentUserData;
import user.User;

import javax.swing.*;

public class ProfileButton extends Buttons {
    public ProfileButton(JFrame frame) {
        super("src/img/icons/profile.png", frame);
    }


    protected void performAction() {
        initialFrame.dispose();
        int loggedInUsername = CurrentUserData.userID;


        User user = new User(loggedInUsername);
        ProfileUI profileUI = new ProfileUI(user);
        profileUI.setVisible(true);
    }
}
