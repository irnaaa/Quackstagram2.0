package Visuals.UI;


import Visuals.Panels.SignIn.SignInButtonPanel;
import Visuals.Panels.SignIn.SignInFormPanel;
import Visuals.Panels.SignIn.SignInHeaderPanel;
import controllers.SignInController;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class SignInUI extends UI {
    private final SignInController controller;
    private SignInFormPanel formPanel;

    public SignInUI() {
        super();
        controller = new SignInController(this);
        setTitle("Quackstagram - Sign In");
        initializeUI();
    }

    private void initializeUI() {
        setLayout(new BorderLayout(10, 10));

        add(new SignInHeaderPanel(), BorderLayout.NORTH);
        formPanel = new SignInFormPanel();
        add(formPanel, BorderLayout.CENTER);
        add(new SignInButtonPanel(this::onSignInClicked, this::onRegisterNowClicked), BorderLayout.SOUTH);
    }

    private void onSignInClicked(ActionEvent event) {
        String username = formPanel.getUsername();
        String password = formPanel.getPassword();
        controller.handleSignIn(username, password);
    }

    private void onRegisterNowClicked(ActionEvent event) {
        dispose();
        SwingUtilities.invokeLater(() -> new SignUpUI().setVisible(true));
    }
}



