package Visuals.Buttons;

import Visuals.UI.ExploreUI;

import javax.swing.*;

public class ExploreButton extends Buttons {
    public ExploreButton(JFrame frame) {
        super("src/img/icons/search.png", frame);
    }

    @Override
    protected void performAction() {
        switchFrame(new ExploreUI());
    }
}

