package Visuals.UI;

import Visuals.Panels.MainPanels.NavigationPanel;
import Visuals.Panels.Notifications.NotificationsHeaderPanel;
import controllers.CurrentUsernameExtractor;

import javax.swing.*;
import java.awt.*;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

public class NotificationsUI extends UI {
    public NotificationsUI() {
        super();
        setTitle("Notifications");
        initializeUI();
    }

    private void initializeUI() {
        JPanel navigationPanel = new NavigationPanel(this);

        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        JScrollPane scrollPane = new JScrollPane(contentPanel);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        String currentUsername = CurrentUsernameExtractor.getUsername();

        displayNotifications(currentUsername, contentPanel);

        add(new NotificationsHeaderPanel(), BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(navigationPanel, BorderLayout.SOUTH);
    }

    private void displayNotifications(String currentUsername, JPanel contentPanel) {
        try (BufferedReader reader = Files.newBufferedReader(Paths.get("src/data", "notifications.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts[0].trim().equals(currentUsername)) {

                    String userWhoLiked = parts[1].trim();
                    String timestamp = parts[3].trim();
                    String notificationMessage = userWhoLiked + " liked your picture - " + getElapsedTime(timestamp);

                    JPanel notificationPanel = new JPanel(new BorderLayout());
                    notificationPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

                    JLabel notificationLabel = new JLabel(notificationMessage);
                    notificationPanel.add(notificationLabel, BorderLayout.CENTER);


                    contentPanel.add(notificationPanel);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private String getElapsedTime(String timestamp) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime timeOfNotification = LocalDateTime.parse(timestamp, formatter);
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
