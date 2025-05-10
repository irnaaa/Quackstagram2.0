package Visuals.Panels.Explore;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class SearchPanel extends JPanel {

    private final List<String> usernames;
    private final UserProfileOpener profileOpener;
    private final JPopupMenu resultsPopup;

    public SearchPanel(UserProfileOpener profileOpener) {
        this.profileOpener = profileOpener;
        this.usernames = loadUsernamesFromDB();

        setLayout(new BorderLayout());

        JTextField searchField = getJTextField();

        resultsPopup = new JPopupMenu();

        searchField.getDocument().addDocumentListener(new DocumentListener() {
            @Override
            public void insertUpdate(DocumentEvent e) {
                handleSearch(searchField);
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                handleSearch(searchField);
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                handleSearch(searchField);
            }
        });

        // Add the search field to the panel
        add(searchField, BorderLayout.NORTH);
    }

    private static JTextField getJTextField() {
        JTextField searchField = new JTextField(" Search Users");
        searchField.setForeground(Color.GRAY);

        // Placeholder behavior for searchField
        searchField.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                if (searchField.getText().equals(" Search Users")) {
                    searchField.setText("");
                    searchField.setForeground(Color.BLACK);
                }
            }

            @Override
            public void focusLost(FocusEvent e) {
                if (searchField.getText().trim().isEmpty()) {
                    searchField.setText(" Search Users");
                    searchField.setForeground(Color.GRAY);
                }
            }
        });
        return searchField;
    }

    private List<String> loadUsernamesFromDB() {
        List<String> usernames = new ArrayList<>();
        try{
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/quakstagram", "root", "123456");
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM USERNAMES");

            while (rs.next()){
                usernames.add(rs.getString("username"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return usernames;
    }

    private void handleSearch(JTextField searchField) {
        String searchQuery = searchField.getText().trim();
        if (!searchQuery.isEmpty() && !searchQuery.equals(" Search Users")) {
            performSearch(searchField, searchQuery);
        } else {
            resultsPopup.setVisible(false);
        }
    }

    private void clearResults() {
        resultsPopup.removeAll();
    }

    public void performSearch(JTextField searchField, String searchQuery){
        clearResults();

        try{
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/quakstagram", "root", "123456");

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM usernames");

            JMenuItem userNotFound = new JMenuItem("No user found for " + searchQuery);
            resultsPopup.add(userNotFound);
            while (rs.next()){
                if (rs.getString("username").toLowerCase().contains(searchQuery.toLowerCase())){
                    int userID = rs.getInt("userID");
                    JMenuItem userItem = new JMenuItem(rs.getString("username"));
                    userItem.addActionListener(_ -> {
                        profileOpener.openUserProfile(userID);
                        resultsPopup.setVisible(false);
                    });
                    resultsPopup.add(userItem);
                    resultsPopup.remove(userNotFound);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        if (searchField.isShowing()) {
            resultsPopup.setFocusable(false);
            resultsPopup.show(searchField, 0, searchField.getHeight());
            resultsPopup.revalidate();
        }
    }
}

