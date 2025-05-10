package controllers;

import Security.PasswordHasher;
import user.User;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.sql.*;

public class Authenticate {
    public static boolean verifyCredentials (String username, String password) {
        try{
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/quakstagram", "root", "123456");

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM usernames JOIN accounts ON usernames.userID = accounts.userID");

            while (rs.next()){
                if (username.equals(rs.getString("username"))){
                    if (PasswordHasher.verifyPassword(password, rs.getString("passkey"))){
                        return true;
                    }
                    return false;
                }
            }
            throw new SQLException("User not found");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public static User getUser(String username) {
        return new User(username);
    }
}
