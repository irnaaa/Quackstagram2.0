package Visuals.Panels.SignIn;

import javax.swing.*;

public class SignInFormPanel extends JPanel {
    private final JTextField txtUsername;
    private final JPasswordField txtPassword;

    public SignInFormPanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        txtUsername = new JTextField();
        txtPassword = new JPasswordField();

        add(new JLabel("Username:"));
        add(txtUsername);
        add(Box.createVerticalStrut(10));
        add(new JLabel("Password:"));
        add(txtPassword);
    }

    public String getUsername() {
        return txtUsername.getText();
    }

    public String getPassword() {
        return new String(txtPassword.getPassword());
    }
}

