package Visuals.UI;

import Visuals.Panels.MainPanels.NavigationPanel;
import Visuals.Panels.Profile.ProfileContentPanel;
import Visuals.Panels.Profile.ProfileHeaderPanel;
import user.User;

import javax.swing.*;
import java.awt.*;

public class ProfileUI extends UI {

    private final JPanel profilePanel;
    private final User currentUser;


    public ProfileUI(User user) {
        this.currentUser = user;
        setTitle("DACS Profile");
        profilePanel = new JPanel(new BorderLayout());
        initializeUI();
    }

    private void initializeUI() {
        getContentPane().removeAll();

        profilePanel.setLayout(new BorderLayout());

        ProfileHeaderPanel headerPanel = new ProfileHeaderPanel(currentUser);
        profilePanel.add(headerPanel, BorderLayout.NORTH);

        ProfileContentPanel profileContentPanel = new ProfileContentPanel(currentUser);
        profileContentPanel.initializeImageGrid();

        JScrollPane contentScrollPane = new JScrollPane(profileContentPanel);
        contentScrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        contentScrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        profilePanel.add(contentScrollPane, BorderLayout.CENTER);

        NavigationPanel navigationPanel = new NavigationPanel(this);
        profilePanel.add(navigationPanel, BorderLayout.SOUTH);

        add(profilePanel, BorderLayout.CENTER);

        revalidate();
        repaint();

    }
}