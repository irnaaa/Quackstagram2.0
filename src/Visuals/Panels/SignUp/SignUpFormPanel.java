package Visuals.Panels.SignUp;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class SignUpFormPanel extends JPanel {
    private final JTextField usernameInput;
    private final JTextField bioInput;
    private final JPasswordField passwordInput;
    private final JPasswordField confirmPasswordInput;
    private final JButton btnUploadPhoto;

    public SignUpFormPanel() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        JLabel lblPhoto = new JLabel();
        lblPhoto.setPreferredSize(new Dimension(80, 80));
        lblPhoto.setIcon(new ImageIcon(new ImageIcon("img/logos/DACS.png").getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH)));

        btnUploadPhoto = new JButton("Upload Photo");

        add(lblPhoto);
        add(btnUploadPhoto);
        add(new JLabel("Username:"));
        add(usernameInput = new JTextField());
        add(new JLabel("Password:"));
        add(passwordInput = new JPasswordField());
        add(new JLabel("Confirm Password:"));
        add(confirmPasswordInput = new JPasswordField());
        add(new JLabel("Bio:"));
        add(bioInput = new JTextField());
    }

    public String getUsername() { return usernameInput.getText(); }
    public String getPassword() { return new String(passwordInput.getPassword()); }
    public String getConfirmPassword() { return new String(confirmPasswordInput.getPassword()); }
    public String getBio() { return bioInput.getText(); }

    public void addUploadPhotoListener(ActionListener listener) {
        btnUploadPhoto.addActionListener(listener);
    }
}
