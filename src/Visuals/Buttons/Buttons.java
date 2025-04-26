package Visuals.Buttons;

import javax.swing.*;
import java.awt.*;

public abstract class Buttons extends JButton {
    private static final int NAV_ICON_SIZE = 20;
    protected JFrame initialFrame;

    public Buttons(String iconPath, JFrame frame) {
        this.initialFrame = frame;
        initializeButton(iconPath);
        addActionListener(_ -> performAction());

    }
    private void initializeButton(String iconPath){
        ImageIcon iconOriginal = new ImageIcon(iconPath);
        Image iconScaled = iconOriginal.getImage().getScaledInstance(NAV_ICON_SIZE, NAV_ICON_SIZE, Image.SCALE_SMOOTH);
        setIcon(new ImageIcon(iconScaled));
        setBorder(BorderFactory.createEmptyBorder());
        setContentAreaFilled(false);
    }

    protected abstract void performAction();

    protected void switchFrame(JFrame newFrame) {
        initialFrame.dispose();
        newFrame.setVisible(true);
    }

}
