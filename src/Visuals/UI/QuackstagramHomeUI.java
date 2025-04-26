package Visuals.UI;

import Visuals.Images.DisplayImage;
import Visuals.Panels.Home.HomeHeaderPanel;
import Visuals.Panels.Home.PostPanel;
import Visuals.Panels.MainPanels.NavigationPanel;
import controllers.CurrentUsernameExtractor;
import controllers.HomeController;
import controllers.HomePostsManager;
import user.Picture;

import javax.swing.*;
import java.awt.*;
import java.util.List;

import static Visuals.Panels.Home.ContentPanelPopulator.populateContentPanel;
import static controllers.SampleDataGenerator.createSampleData;

public class QuackstagramHomeUI extends UI {

    public static final int IMAGE_WIDTH = WIDTH - 100;
    private DisplayImage displayImage;
    private HomePostsManager homePostsManager;

    public QuackstagramHomeUI() {
        super();
        setTitle("Quackstagram Home");
        initializeUI();
    }

    private void initializeUI() {
        setLayout(new BorderLayout());
        CardLayout cardLayout = new CardLayout();
        JPanel cardPanel = new JPanel(cardLayout);

        JPanel homePanel = new JPanel(new BorderLayout());
        JPanel imageViewPanel = new JPanel(new BorderLayout());

        cardPanel.add(homePanel, "Home");
        cardPanel.add(imageViewPanel, "ImageView");

        add(cardPanel, BorderLayout.CENTER);
        cardLayout.show(cardPanel, "Home");

        HomeHeaderPanel homeHeaderPanel = new HomeHeaderPanel();
        add(homeHeaderPanel, BorderLayout.NORTH);

        homePostsManager = new HomePostsManager(displayImage);
        HomeController homeController = new HomeController(this, displayImage);
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        JScrollPane scrollPane = new JScrollPane(contentPanel);

        scrollPane.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER); // Never allow
        String[][] sampleData = createSampleData();
        populateContentPanel(contentPanel, sampleData, homePostsManager);
        add(scrollPane, BorderLayout.CENTER);

        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        homePanel.add(scrollPane, BorderLayout.CENTER);
        homeController.loadPosts(CurrentUsernameExtractor.getUsername());

        NavigationPanel navigationPanel = new NavigationPanel(this);
        add(navigationPanel, BorderLayout.SOUTH);
    }

    public void displayPosts(List<Picture> posts) {
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));

        for (Picture post : posts) {
            PostPanel postPanel = new PostPanel(post.getOwner(), post, homePostsManager, this);
            contentPanel.add(postPanel);
        }

        JScrollPane scrollPane = new JScrollPane(contentPanel);
        add(scrollPane, BorderLayout.CENTER);
        revalidate();
        repaint();
    }

}
