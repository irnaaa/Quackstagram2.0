package Visuals.Buttons;

import Visuals.UI.ImageUploadUI;

import javax.swing.*;

public class AddButton extends Buttons{
    public AddButton(JFrame frame) {
        super("src/img/icons/add.png", frame);
    }
    @Override
    protected void performAction(){
        switchFrame(new ImageUploadUI());
    }
}
