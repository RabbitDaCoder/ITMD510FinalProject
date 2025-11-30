package com.shop.models;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnect {

    private static final String URL = "jdbc:mysql://127.0.0.1:3306/retailshop?autoReconnect=true&useSSL=false";
    private static final String USER = "root";
    private static final String PASS = "rabbit59";  // put a password if your MySQL has one

    public static Connection getConnection() {
        try {
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
