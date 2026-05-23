package com.university.controller;

import com.university.util.DBConnection;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/UpdateStudentServlet")

public class UpdateStudentServlet extends HttpServlet {

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        try {

            int id =
                    Integer.parseInt(
                            request.getParameter("id")
                    );

            String name =
                    request.getParameter("name");

            String email =
                    request.getParameter("email");

            String phone =
                    request.getParameter("phone");

            String department =
                    request.getParameter("department");

            String duration =
                    request.getParameter("duration");

            String fees =
                    request.getParameter("fees");

            Connection con =
                    DBConnection.getConnection();

            String query =
                    "UPDATE students SET "
                    + "name=?,"
                    + "email=?,"
                    + "phone=?,"
                    + "department=?,"
                    + "duration=?,"
                    + "fees=? "
                    + "WHERE id=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, name);
            ps.setString(2, email);
            ps.setString(3, phone);
            ps.setString(4, department);
            ps.setString(5, duration);
            ps.setString(6, fees);

            ps.setInt(7, id);

            ps.executeUpdate();

            response.sendRedirect(
                    "viewStudent.jsp"
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}