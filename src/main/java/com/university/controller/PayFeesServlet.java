// ===============================================
// PayFeesServlet.java
// FULL FIXED WORKING CODE
// AUTO RECEIPT GENERATE
// JAVAX VERSION
// PACKAGE:
// com.university.controller
// ===============================================

package com.university.controller;

import com.university.util.DBConnection;

import java.io.IOException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;

import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import javax.servlet.http.HttpSession;

@WebServlet("/PayFeesServlet")

public class PayFeesServlet extends HttpServlet {

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        try {

            // =========================
            // GET FORM DATA
            // =========================

            String idStr =
                    request.getParameter("id");

            String amountStr =
                    request.getParameter("amount");

            // =========================
            // VALIDATION
            // =========================

            if(idStr == null || amountStr == null
                    || idStr.isEmpty()
                    || amountStr.isEmpty()){

                response.getWriter().println(
                        "ID OR AMOUNT MISSING"
                );

                return;
            }

            int id =
                    Integer.parseInt(idStr);

            double payAmount =
                    Double.parseDouble(amountStr);

            // =========================
            // DB CONNECTION
            // =========================

            Connection con =
                    DBConnection.getConnection();

            // =========================
            // GET STUDENT DETAILS
            // =========================

            String selectQuery =
                    "SELECT * FROM students WHERE id=?";

            PreparedStatement ps1 =
                    con.prepareStatement(selectQuery);

            ps1.setInt(1, id);

            ResultSet rs =
                    ps1.executeQuery();

            String name = "";
            String email = "";
            String phone = "";
            String department = "";

            double totalFees = 0;

            if(rs.next()){

                name =
                        rs.getString("name");

                email =
                        rs.getString("email");

                phone =
                        rs.getString("phone");

                department =
                        rs.getString("department");

                totalFees =
                        rs.getDouble("fees");
            }

            // =========================
            // CALCULATE REMAINING FEES
            // =========================

            double remainingFees =
                    totalFees - payAmount;

            if(remainingFees < 0){

                remainingFees = 0;
            }

            // =========================
            // UPDATE FEES
            // =========================

            String updateQuery =
                    "UPDATE students SET fees=? WHERE id=?";

            PreparedStatement ps2 =
                    con.prepareStatement(updateQuery);

            ps2.setDouble(1, remainingFees);

            ps2.setInt(2, id);

            int row =
                    ps2.executeUpdate();

            // =========================
            // PAYMENT SUCCESS
            // =========================

            if(row > 0){

                // =========================
                // STORE RECEIPT DATA
                // =========================

                HttpSession session =
                        request.getSession();

                session.setAttribute(
                        "receiptId",
                        id
                );

                session.setAttribute(
                        "receiptName",
                        name
                );

                session.setAttribute(
                        "receiptEmail",
                        email
                );

                session.setAttribute(
                        "receiptPhone",
                        phone
                );

                session.setAttribute(
                        "receiptDepartment",
                        department
                );

                session.setAttribute(
                        "paidAmount",
                        payAmount
                );

                session.setAttribute(
                        "remainingFees",
                        remainingFees
                );

                session.setAttribute(
                        "receiptDate",
                        new java.util.Date().toString()
                );

                // =========================
                // DIRECT RECEIPT PAGE
                // =========================

                response.sendRedirect("receipt.jsp");

            } else {

                response.getWriter().println(
                        "PAYMENT FAILED"
                );
            }

        } catch(Exception e){

            e.printStackTrace();

            response.getWriter().println(e);
        }
    }
}