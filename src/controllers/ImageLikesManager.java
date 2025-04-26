package controllers;

import user.Picture;

import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

public class ImageLikesManager {

    private final String likesFilePath = "src/data/likes.txt";

    public void likeImage(Picture post) {
        String imageOwner = post.getOwner().getUsername();
        String imageId = post.getImageID();
        String currentUser = CurrentUsernameExtractor.getUsername();
        Map<String, Set<String>> likesMap = readLikes();


        if (isAvailableToLike(currentUser, imageId)) {
            likesMap.computeIfAbsent(imageId, _ -> new HashSet<>()).add(currentUser);
            recordLikeNotification(imageOwner, imageId, currentUser);
            post.incrementLikesCount();
        } else {
            likesMap.get(imageId).remove(currentUser);
            post.decrementLikesCount();
            cancelLikeNotification(imageOwner, imageId, currentUser);
        }

        updateImageDetailsFile(imageId, post.getLikesCount());
        saveLikes(likesMap);
    }


    public boolean isAvailableToLike(String currentUser, String imageId) {
        Map<String, Set<String>> likesMap = readLikes();
        return !likesMap.getOrDefault(imageId, new HashSet<>()).contains(currentUser);
    }

    public Map<String, Set<String>> readLikes() {
        Map<String, Set<String>> likesMap = new HashMap<>();
        File likesFile = new File (likesFilePath);

        if (!likesFile.exists()) {
            return likesMap;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(likesFilePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(":");
                if (parts.length != 2) {
                    System.err.println("Skipping malformed line: " + line);
                    continue;
                }
                String imageID = parts[0];
                Set<String> users = Arrays.stream(parts[1].split(",")).collect(Collectors.toSet());
                likesMap.put(imageID, users);
            }
        }
        catch (IOException e) {
            System.err.println("Error reading likes file: " + e.getMessage());
        }

        return likesMap;
    }

    private void saveLikes(Map<String, Set<String>> likesMap) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(likesFilePath, false))) {
            for (Map.Entry<String, Set<String>> entry : likesMap.entrySet()) {
                String line = entry.getKey() + ":" + String.join(",", entry.getValue());
                writer.write(line);
                writer.newLine();
            }
        }
        catch (IOException e) {
            System.err.println("Error saving likes to file: " + e.getMessage());
        }
    }

    private void recordLikeNotification(String imageOwner, String imageId, String currentUser) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String notification = String.format("%s; %s; %s; %s\n", imageOwner, currentUser, imageId, timestamp);

        Path notificationPath = Paths.get("src/data", "notifications.txt");
        try (BufferedWriter writer = Files.newBufferedWriter(notificationPath, StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
            writer.write(notification);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void cancelLikeNotification(String imageOwner, String imageId, String currentUser) {
        Path notificationPath = Paths.get("src/data", "notifications.txt");
        List<String> updatedLines = new ArrayList<>();

        String targetNotification = String.format("%s; %s; %s;", imageOwner, currentUser, imageId); // Match without timestamp

        try {
            List<String> lines = Files.readAllLines(notificationPath);
            for (String line : lines) {
                if (!line.startsWith(targetNotification)) { // Keep lines that don't match
                    updatedLines.add(line);
                }
            }
            Files.write(notificationPath, updatedLines, StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.WRITE);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void updateImageDetailsFile(String imageId, int newLikeCount) {
        Path detailsPath = Paths.get("src/img", "image_details.txt");
        StringBuilder newContent = new StringBuilder();
        boolean updated = false;

        try (BufferedReader reader = Files.newBufferedReader(detailsPath)) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.contains("ImageID: " + imageId)) {
                    String[] parts = line.split(", ");
                    parts[4] = "Likes: " + newLikeCount;
                    line = String.join(", ", parts);
                    updated = true;
                }
                newContent.append(line).append("\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        if (updated) {
            try (BufferedWriter writer = Files.newBufferedWriter(detailsPath)) {
                writer.write(newContent.toString());
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

}
