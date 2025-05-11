package db;

import java.sql.*;

public class MyJDBC {
    public static void main(String[] args) {
        try{
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/quakstagram", "root", "123456");

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM USERNAMES");

            while (rs.next()){
                System.out.print(rs.getString("userID"));
                System.out.println(rs.getString("username"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
