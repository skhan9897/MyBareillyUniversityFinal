// =========================================
// FeesDAO.java
// JAVAX VERSION
// PACKAGE:
// comuniversity.dao
// =========================================

package com.university.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class FeesDAO {

    Connection con;

    public FeesDAO() {

        con = DBConnection.getConnection();
    }

    // GET STUDENT FEES

    public ResultSet getStudentFees(String email) {

        ResultSet rs = null;

        try {

            String query =
                    "SELECT * FROM students WHERE email=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, email);

            rs = ps.executeQuery();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return rs;
    }

    // PAY FEES

    public boolean payFees(int studentId,
                            double amount) {

        boolean status = false;

        try {

            // CURRENT FEES

            String selectQuery =
                    "SELECT fees FROM students WHERE id=?";

            PreparedStatement ps1 =
                    con.prepareStatement(selectQuery);

            ps1.setInt(1, studentId);

            ResultSet rs =
                    ps1.executeQuery();

            double currentFees = 0;

            if(rs.next()){

                currentFees =
                        rs.getDouble("fees");
            }

            // REMAINING FEES

            double remainingFees =
                    currentFees - amount;

            if(remainingFees < 0){

                remainingFees = 0;
            }

            // UPDATE FEES

            String updateQuery =
                    "UPDATE students SET fees=? WHERE id=?";

            PreparedStatement ps2 =
                    con.prepareStatement(updateQuery);

            ps2.setDouble(1, remainingFees);

            ps2.setInt(2, studentId);

            int row =
                    ps2.executeUpdate();

            if(row > 0){

                status = true;
            }

        } catch (Exception e) {

            e.printStackTrace();
        }

        return status;
    }
}