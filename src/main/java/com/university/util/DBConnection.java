package com.university.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static Connection con;

    public static Connection getConnection() {

        try {

            Class.forName("com.mysql.cj.jdbc.Driver");

            String host = System.getenv("DB_HOST");
            String port = System.getenv("DB_PORT");
            String database = System.getenv("DB_NAME");

            String username = System.getenv("DB_USER");
            String password = System.getenv("DB_PASSWORD");

            String url =
            "jdbc:mysql://" + host + ":" + port + "/" + database
            + "?sslMode=REQUIRED";

            con = DriverManager.getConnection(
                    url,
                    username,
                    password
            );

            System.out.println("Database Connected");

        } catch (Exception e) {

            e.printStackTrace();
        }

        return con;
    }
}