package Visuals.Panels.SignIn;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class SignInButtonPanel extends JPanel {

    public SignInButtonPanel(ActionListener signInAction, ActionListener registerAction) {
        setLayout(new GridLayout(2, 1, 10, 10));
        setBackground(Color.white);

        JButton btnSignIn = new JButton("Sign-In");
        btnSignIn.setBackground(new Color(255, 90, 95));
        btnSignIn.setForeground(Color.BLACK);
        btnSignIn.setFocusPainted(false);
        btnSignIn.setBorderPainted(false);
        btnSignIn.setFont(new Font("Arial", Font.BOLD, 14));
        btnSignIn.addActionListener(signInAction);

        JButton btnRegisterNow = new JButton("No Account? Register Now");
        btnRegisterNow.setBackground(Color.WHITE);
        btnRegisterNow.setForeground(Color.BLACK);
        btnRegisterNow.setFocusPainted(false);
        btnRegisterNow.setBorderPainted(false);
        btnRegisterNow.addActionListener(registerAction);

        add(btnSignIn);
        add(btnRegisterNow);
    }
}

