package Visuals.UI;

import Visuals.Panels.Explore.MainContentPanel;
import Visuals.Panels.MainPanels.HeaderPanel;
import Visuals.Panels.MainPanels.NavigationPanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;

public class ExploreUI extends UI {
    private MainContentPanel mainContentPanel;
    public ExploreUI() {
        setTitle("Explore");
        initializeUI();
    }

    private void initializeUI() {
        getContentPane().removeAll();
        setLayout(new BorderLayout());

        JPanel headerPanel = new HeaderPanel("Explore", "src/img/header/header2.png");
        JPanel navigationPanel = new NavigationPanel(this);
        mainContentPanel = new MainContentPanel(this);

        add(headerPanel, BorderLayout.NORTH);
        add(mainContentPanel, BorderLayout.CENTER);
        add(navigationPanel, BorderLayout.SOUTH);

        SwingUtilities.invokeLater(() -> {
            mainContentPanel.revalidate();
            mainContentPanel.repaint();
        });

        addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                mainContentPanel.refreshGrid();
                mainContentPanel.revalidate();
                mainContentPanel.repaint();
            }
        });
    }
}

