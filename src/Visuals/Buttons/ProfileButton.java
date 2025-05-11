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

        User user = new User(CurrentUserData.getUserID());
        ProfileUI profileUI = new ProfileUI(user);
        profileUI.setVisible(true);
    }
}
