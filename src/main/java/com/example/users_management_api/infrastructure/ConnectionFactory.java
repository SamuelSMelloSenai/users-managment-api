package com.example.users_management_api.infrastructure;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionFactory {

    private final static String URL = "jdbc:mysql://localhost:3356/users_management_api?useSSL=false&serverTimezone=UTC";
    private final static String USER = "root";
    private final static String PASSWORD = "mysqlPW";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
