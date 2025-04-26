package Visuals.Panels.MainPanels;

import Visuals.Buttons.*;

import javax.swing.*;
import java.awt.*;

public class NavigationPanel extends JPanel {
    private final JFrame frame;

    public NavigationPanel(JFrame frame) {
        this.frame = frame;
        initializeNavigationPanel();
    }

    private void initializeNavigationPanel() {
        setBackground(new Color(249, 249, 249));
        setLayout(new BoxLayout(this, BoxLayout.X_AXIS));
        setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        createButtons();
    }

    private void createButtons() {
        add(Box.createHorizontalGlue());

        add(new HomeButton(frame));
        add(Box.createHorizontalGlue());

        add(new ExploreButton(frame));
        add(Box.createHorizontalGlue());

        add(new AddButton(frame));
        add(Box.createHorizontalGlue());

        add(new NotificationButton(frame));
        add(Box.createHorizontalGlue());

        add(new ProfileButton(frame));
        add(Box.createHorizontalGlue());
    }
}

