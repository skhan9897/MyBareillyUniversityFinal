package com.university.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class StudentDAO {

    Connection con;

    public StudentDAO() {

        con = DBConnection.getConnection();
    }

    // STUDENT LOGIN

    public boolean studentLogin(String email, String password) {

        boolean status = false;

        try {

            String query =
                    "SELECT * FROM students WHERE email=? AND password=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                status = true;
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return status;
    }
}