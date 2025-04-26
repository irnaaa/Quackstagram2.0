package controllers;
import java.util.List;

import Visuals.Images.DisplayImage;
import Visuals.UI.QuackstagramHomeUI;

import user.Picture;


public class HomeController {
    private final HomePostsManager homePostsManager;
    private final QuackstagramHomeUI homeUI;

    public HomeController(QuackstagramHomeUI homeUI, DisplayImage displayImage) {
        this.homeUI = homeUI;
        this.homePostsManager = new HomePostsManager(displayImage);
    }

    public void loadPosts(String currentUser) {
        List<Picture> posts = homePostsManager.loadPosts(currentUser);
        homeUI.displayPosts(posts);
    }
}
