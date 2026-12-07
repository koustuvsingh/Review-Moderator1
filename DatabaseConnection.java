
package com.mycompany.testapp;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    public static Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/review_moderator";
        String user = "root";
        String password = System.getenv("DB_PASSWORD");

        if (password == null || password.isBlank()) {
            throw new IllegalStateException("DB_PASSWORD is missing");
        }

        return DriverManager.getConnection(url, user, password);
    }

    public static void main(String[] args) {
        try (Connection connection = getConnection()) {
            System.out.println("MySQL Connected Successfully!");
        } catch (Exception e) {
            System.out.println("MySQL Connection Failed!");
            e.printStackTrace();
        }
    }
}
