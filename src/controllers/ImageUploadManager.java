package controllers;

import java.io.*;
import java.nio.file.*;
import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ImageUploadManager {
    private final String uploadDir = "src/img/uploaded";

    public ImageUploadManager() {
        ensureDirectoriesExist();
    }

    private void ensureDirectoriesExist() {
        try {
            Files.createDirectories(Paths.get(uploadDir));
        } catch (IOException ignored) {}
    }

    public int getNextImageID () {
        File dir = new File(uploadDir);
        int maxId = 0;

        for (File file : dir.listFiles()) {
            String name = file.getName();
            int dotIndex = name.indexOf('.');
            if (dotIndex != -1) {
                name = name.substring(0, dotIndex);
            }

            try {
                int id = Integer.parseInt(name);
                if (id > maxId) {
                    maxId = id;
                }
            } catch (NumberFormatException e) {
                e.printStackTrace();
            }
        }
        return maxId + 1;
    }


    public Path saveImage(File selectedFile) throws Exception {
        int imageId = getNextImageID();
        String fileExtension = getFileExtension(selectedFile);
        String newFileName = imageId + "." + fileExtension;
        Path destPath = Paths.get(uploadDir, newFileName);
        Files.copy(selectedFile.toPath(), destPath, StandardCopyOption.REPLACE_EXISTING);
        return destPath;
    }

    public void saveImageMetadata(int imageId, String username, String caption) throws SQLException {
        Timestamp timestamp = Timestamp.valueOf(LocalDateTime.now());
        Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/quakstagram", "root", "123456");
        String sql = "Insert into images (imageID, username, caption, post_time_stamp, likes_number) values (?, ?, ?, ?, ?)";
        PreparedStatement pstmt = conn.prepareStatement(sql);
        pstmt.setInt(1, imageId);
        pstmt.setString(2, username);
        pstmt.setString(3, caption);
        pstmt.setTimestamp(4, timestamp);
        pstmt.setInt(5, 0);
        pstmt.executeUpdate();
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

