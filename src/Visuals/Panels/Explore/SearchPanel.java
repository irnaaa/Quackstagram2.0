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
        this.usernames = loadUsernamesFromFile();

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


    private List<String> loadUsernamesFromFile() {
        List<String> usernames = new ArrayList<>();
        Path filePath = Paths.get("src/data", "credentials.txt");
        try {
            List<String> lines = Files.readAllLines(filePath);
            for (String line : lines) {
                if (!line.isBlank() && line.contains(":")) {
                    String username = line.split(":")[0].trim();
                    usernames.add(username);
                }
            }
        } catch (IOException e) {
            System.err.println("Error reading credentials.txt: " + e.getMessage());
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

    private void performSearch2(JTextField searchField, String searchQuery) {
        clearResults();
        List<String> matchedUsers = new ArrayList<>();
        for (String username : usernames) {
            if (username.toLowerCase().contains(searchQuery.toLowerCase())) {
                matchedUsers.add(username);
            }
        }


        if (matchedUsers.isEmpty()) {
            JMenuItem noResultsItem = new JMenuItem("No users found for: " + searchQuery);
            noResultsItem.setEnabled(false);
            resultsPopup.add(noResultsItem);
        } else {
            for (String username : matchedUsers) {
                JMenuItem userItem = new JMenuItem(username);
                userItem.addActionListener(_ -> {
                    profileOpener.openUserProfile(username);
                    resultsPopup.setVisible(false);
                });
                resultsPopup.add(userItem);
            }
        }
        if (searchField.isShowing()) {
            resultsPopup.setFocusable(false);
            resultsPopup.show(searchField, 0, searchField.getHeight());
            resultsPopup.revalidate();
        }
    }
    public void performSearch(JTextField searchField, String searchQuery){
        clearResults();

        try{
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/quakstagram", "root", "");

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM USERNAMES");

            JMenuItem userNotFound = new JMenuItem("No user found for " + searchQuery);
            resultsPopup.add(userNotFound);
            while (rs.next()){
                if (rs.getString("username").toLowerCase().contains(searchQuery.toLowerCase())){
                    JMenuItem userItem = new JMenuItem(rs.getString("username"));
                    userItem.addActionListener(_ -> {
                        try {
                            profileOpener.openUserProfile(rs.getInt("userID"));
                        } catch (SQLException e) {
                            e.printStackTrace();
                        }
                        resultsPopup.setVisible(false);
                    });
                    resultsPopup.add(userItem);
                    resultsPopup.remove(userNotFound);
                    System.out.println("added " + rs.getString("username"));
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

