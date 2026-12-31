package com.kodnest.placement.util;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class DBConnection {

    public static Connection getConnection() throws SQLException {

        Properties settings = new Properties();

        try (FileInputStream file
                = new FileInputStream("db.properties")) {
            settings.load(file);
        } catch (IOException e) {
            throw new SQLException(
                    "Cannot read db.properties in project folder", e);
        }

        String url = settings.getProperty("db.url");
        String username = settings.getProperty("db.user");
        String password = settings.getProperty("db.password");

        if (url == null || username == null || password == null) {
            throw new SQLException(
                    "Check db.url, db.user and db.password in db.properties");
        }

        return DriverManager.getConnection(url, username, password);
    }
}
