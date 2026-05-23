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

@WebServlet("/GenerateIdCardServlet")

public class GenerateIdCardServlet extends HttpServlet {

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        try {

            HttpSession session =
                    request.getSession();

            String email =
                    (String) session.getAttribute(
                            "studentEmail"
                    );

            Connection con =
                    DBConnection.getConnection();

            String query =
                    "SELECT * FROM students WHERE email=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, email);

            ResultSet rs =
                    ps.executeQuery();

            if(rs.next()){

                request.setAttribute(
                        "studentData",
                        rs
                );

                request.getRequestDispatcher(
                        "idCard.jsp"
                ).forward(request, response);
            }

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}