package Visuals.Panels.Explore;

import Visuals.UI.ProfileUI;
import Visuals.UI.UI;
import user.User;

public class UserProfileOpener {
    private final UI frame;

    public UserProfileOpener(UI frame) {
        this.frame = frame;
    }

    public void openUserProfile(String username) {
        System.out.println("Opening profile for user: " + username);
        User user = new User(username);

        frame.dispose();

        ProfileUI profileUI = new ProfileUI(user);
        profileUI.setVisible(true);
    }
    public void openUserProfile(int userID) {
        //System.out.println("Opening profile for user: " + userID);
        User user = new User(userID);

        frame.dispose();

        ProfileUI profileUI = new ProfileUI(user);
        profileUI.setVisible(true);
    }
}
