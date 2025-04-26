package controllers;

import java.io.*;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ImageUploadManager {
    private final String uploadDir = "src/img/uploaded";
    private final String detailsFile = "src/img/image_details.txt";
    private final String usersFile = "src/data/users.txt";

    public ImageUploadManager() {
        ensureDirectoriesExist();
    }

    private void ensureDirectoriesExist() {
        try {
            Files.createDirectories(Paths.get(uploadDir));
            Files.createFile(Paths.get(detailsFile));
        } catch (IOException ignored) {}
    }

    public String getCurrentUsername() throws IOException {
        try (BufferedReader reader = Files.newBufferedReader(Paths.get(usersFile))) {
            String line = reader.readLine();
            return (line != null) ? line.split(":")[0] : null;
        }
    }

    public int getNextImageId(String username) throws IOException {
        int maxId = 0;
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(Paths.get(uploadDir), username + "_*")) {
            for (Path path : stream) {
                String fileName = path.getFileName().toString();
                int idEndIndex = fileName.lastIndexOf('.');
                if (idEndIndex != -1) {
                    String idStr = fileName.substring(username.length() + 1, idEndIndex);
                    try {
                        maxId = Math.max(maxId, Integer.parseInt(idStr));
                    } catch (NumberFormatException ignored) {}
                }
            }
        }
        return maxId + 1;
    }

    public Path saveImage(File selectedFile, String username) throws IOException {
        int imageId = getNextImageId(username);
        String fileExtension = getFileExtension(selectedFile);
        String newFileName = username + "_" + imageId + "." + fileExtension;
        Path destPath = Paths.get(uploadDir, newFileName);
        Files.copy(selectedFile.toPath(), destPath, StandardCopyOption.REPLACE_EXISTING);
        return destPath;
    }

    public void saveImageMetadata(String imageId, String username, String bio) throws IOException {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        String imageEntry = String.format("ImageID: %s, Username: %s, Bio: %s, Timestamp: %s, Likes: 0%n",
                imageId, username, bio, timestamp);

        Files.write(Paths.get(detailsFile), imageEntry.getBytes(), StandardOpenOption.APPEND);
    }

    private String getFileExtension(File file) {
        if (file == null) {
            return "";
        }
        String name = file.getName();
        int lastIndexOf = name.lastIndexOf(".");
        return (lastIndexOf == -1) ? "" : name.substring(lastIndexOf + 1);
    }
}

