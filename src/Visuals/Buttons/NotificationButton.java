package Visuals.Buttons;

import Visuals.UI.NotificationsUI;

import javax.swing.*;


public class NotificationButton extends Buttons {
    public NotificationButton(JFrame frame) {
        super("src/img/icons/heart.png", frame);
    }
    @Override
    protected void performAction() {
        switchFrame(new NotificationsUI());
    }
}
