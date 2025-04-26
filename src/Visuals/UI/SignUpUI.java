package Visuals.UI;

import Visuals.Panels.SignUp.SignUpButtonPanel;
import Visuals.Panels.SignUp.SignUpFormPanel;
import Visuals.Panels.SignUp.SignUpHeaderPanel;
import controllers.SignUpController;
import controllers.UserCredentialHandler;

import javax.swing.*;
import java.awt.*;

public class SignUpUI extends UI {
    private SignUpFormPanel formPanel;
    private final SignUpController controller;

    public SignUpUI() {
        super();
        setTitle("Quackstagram - Register");
        controller = new SignUpController(new UserCredentialHandler(), this);
        initializeUI();
    }

    private void initializeUI() {
        setLayout(new BorderLayout(10, 10));

        add(new SignUpHeaderPanel(), BorderLayout.NORTH);
        formPanel = new SignUpFormPanel();
        add(formPanel, BorderLayout.CENTER);
        SignUpButtonPanel buttonPanel = new SignUpButtonPanel();
        add(buttonPanel, BorderLayout.SOUTH);

        buttonPanel.addRegisterListener(new RegisterListener());
        buttonPanel.addSignInListener(new SignInListener());
        formPanel.addUploadPhotoListener(new UploadPhotoListener());
    }

    public String getUsername() { return formPanel.getUsername(); }
    public String getPassword() { return formPanel.getPassword(); }
    public String getConfirmPassword() { return formPanel.getConfirmPassword(); }
    public String getBio() { return formPanel.getBio(); }

    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message);
    }


    class RegisterListener implements java.awt.event.ActionListener {
        @Override
        public void actionPerformed(java.awt.event.ActionEvent e) {
            controller.onRegisterClicked();
        }
    }

    class UploadPhotoListener implements java.awt.event.ActionListener {
        @Override
        public void actionPerformed(java.awt.event.ActionEvent e) {
            controller.handleProfilePictureUpload();
        }
    }

    class SignInListener implements java.awt.event.ActionListener {
        @Override
        public void actionPerformed(java.awt.event.ActionEvent e) {
            controller.navigateToSignIn();
        }
    }
}


