package controllers;

import Security.PasswordHasher;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

import java.awt.image.BufferedImage;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.sql.*;
import javax.imageio.ImageIO;

public class UserCredentialHandler {
    private final String profilePhotoStoragePath = "src/img/storage/profile/";

    public boolean doesUsernameExist (String usernameInput){
        try{
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/quakstagram", "root", "123456");

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT username FROM USERNAMES");

            while (rs.next()){
                if (rs.getString("username").equals(usernameInput)){
                    return true;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public void saveProfilePicture(File file, String usernameInput) {
        try {
            BufferedImage image = ImageIO.read(file);
            File outputFile = new File(profilePhotoStoragePath + usernameInput + ".png");
            ImageIO.write(image, "png", outputFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void saveCredentials(String username, String password, String bio) {
        String encodedPassword = PasswordHasher.encodePassword(password);
        try {
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/quakstagram", "root", "123456");

            String maxIdQuery = "SELECT MAX(userID) AS maxUserID FROM usernames";
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(maxIdQuery);

            int id = 1;
            if (rs.next()) {
                id = rs.getInt("maxUserID") + 1;
            }

            String sql = "INSERT INTO usernames (userID, username) VALUES (?, ?)";
            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1, id);
            pstmt.setString(2, username);
            pstmt.executeUpdate();

            String sql2 = "INSERT INTO accounts (userID, passkey, bio) VALUES (?, ?, ?)";
            PreparedStatement pstmt2 = conn.prepareStatement(sql2);
            pstmt2.setInt(1, id);
            pstmt2.setString(2, encodedPassword);
            pstmt2.setString(3, bio);
            pstmt2.executeUpdate();

            pstmt.close();
            pstmt2.close();
            stmt.close();
            conn.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
