package Visuals.Panels.SignUp;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class SignUpButtonPanel extends JPanel {
    private final JButton btnRegister;
    private final JButton btnSignIn;

    public SignUpButtonPanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        btnRegister = new JButton("Register");
        btnRegister.setBackground(new Color(255, 90, 95));
        btnRegister.setForeground(Color.BLACK);
        btnRegister.setFocusPainted(false);
        btnRegister.setBorderPainted(false);
        btnRegister.setFont(new Font("Arial", Font.BOLD, 14));

        btnSignIn = new JButton("Already have an account? Sign In");

        add(btnRegister);
        add(Box.createVerticalStrut(10));
        add(btnSignIn);
    }

    public void addRegisterListener(ActionListener listener) {
        btnRegister.addActionListener(listener);
    }

    public void addSignInListener(ActionListener listener) {
        btnSignIn.addActionListener(listener);
    }
}


