package Visuals.Buttons;

import Visuals.UI.QuackstagramHomeUI;

import javax.swing.*;

public class HomeButton extends Buttons {
    public HomeButton(JFrame frame) {
        super("src/img/icons/home.png", frame);
    }

    @Override
    protected void performAction() {
        switchFrame(new QuackstagramHomeUI());
    }
}
