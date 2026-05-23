// ===============================
// AdminDAO.java
// PACKAGE:
// comuniversity.dao
// ===============================

package com.university.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class AdminDAO {

    Connection con;

    public AdminDAO() {
        con = DBConnection.getConnection();
    }

    // ADMIN LOGIN
    public boolean adminLogin(String email, String password) {

        boolean status = false;

        try {

            String query =
                    "SELECT * FROM admin WHERE email=? AND password=?";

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