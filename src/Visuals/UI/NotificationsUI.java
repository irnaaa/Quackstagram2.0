package Visuals.UI;

import Visuals.Panels.MainPanels.NavigationPanel;
import Visuals.Panels.Notifications.NotificationsHeaderPanel;
import controllers.CurrentUserData;

import javax.swing.*;
import java.awt.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class NotificationsUI extends UI {
    Connection conn;
    Statement stmt;
    public NotificationsUI(){
        super();
        setTitle("Notifications");
        try {
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/quakstagram", "root", "123456");
            stmt = conn.createStatement();
        } catch(SQLException e) {
            e.printStackTrace();
        }
        initializeUI();
    }

    private void initializeUI() {
        JPanel navigationPanel = new NavigationPanel(this);

        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        JScrollPane scrollPane = new JScrollPane(contentPanel);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        String currentUsername = CurrentUserData.getUsername();

        displayNotifications(currentUsername, contentPanel);

        add(new NotificationsHeaderPanel(), BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(navigationPanel, BorderLayout.SOUTH);
    }

    private void displayNotifications(String currentUsername, JPanel contentPanel) {
        List<Integer> images = new ArrayList();
        try{
            ResultSet rs = stmt.executeQuery("SELECT username, imageID FROM images");
            while (rs.next()) {
                if (rs.getString("username").equals(currentUsername)) {
                    images.add(rs.getInt("imageID"));
                }
            }

            ResultSet rs2 = stmt.executeQuery("SELECT * FROM likes");
            while (rs2.next()) {
                if (images.contains(rs2.getInt("imageID"))){
                    String userWhoLiked = rs2.getString("username");
                    Timestamp timestamp = rs2.getTimestamp("timestamp");
                    String notificationMessage = userWhoLiked + " liked your picture - " + getElapsedTime(timestamp);
                    JPanel notificationPanel = new JPanel(new BorderLayout());
                    notificationPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
                    JLabel notificationLabel = new JLabel(notificationMessage);
                    notificationPanel.add(notificationLabel, BorderLayout.CENTER);
                    contentPanel.add(notificationPanel);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

    }

    private String getElapsedTime(Timestamp timestamp) {
        LocalDateTime timeOfNotification = timestamp.toLocalDateTime();
        LocalDateTime currentTime = LocalDateTime.now();
        long daysBetween = ChronoUnit.DAYS.between(timeOfNotification, currentTime);
        long hoursBetween = ChronoUnit.HOURS.between(timeOfNotification, currentTime);
        long minutesBetween = ChronoUnit.MINUTES.between(timeOfNotification, currentTime);

        if (minutesBetween < 1) {
            return "just now";
        } else if (minutesBetween < 60) {
            return minutesBetween + " minute" + (minutesBetween > 1 ? "s" : "") + " ago";
        } else if (hoursBetween < 24) {
            return hoursBetween + " hour" + (hoursBetween > 1 ? "s" : "") + " ago";
        } else {
            return daysBetween + " day" + (daysBetween > 1 ? "s" : "") + " ago";
        }
    }
}
