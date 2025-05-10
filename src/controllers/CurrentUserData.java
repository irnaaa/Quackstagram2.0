package controllers;

import java.sql.*;

public class CurrentUserData {
    private static String username;
    public static int userID;

    public static String getUsername() {
        if (username == null) {
            try {
                Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/quakstagram", "root", "123456");

                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery("SELECT * FROM USERNAMES");

                while (rs.next()) {
                    if (rs.getInt("userID") == userID) {
                        username = rs.getString("username");
                        break;
                    }
                }
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        return username;
    }

    public static int getUserID() {
        try{
            if (userID > 0){
                return userID;
            }
            else{
                throw new Exception("no user logged in");
            }
        } catch (Exception e){
            e.printStackTrace();
        }
        return -1;
    }
}