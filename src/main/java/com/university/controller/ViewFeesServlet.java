// =========================================
// ViewFeesServlet.java
// JAVAX VERSION
// PACKAGE:
// comuniversity.controller
// =========================================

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

@WebServlet("/ViewFeesServlet")

public class ViewFeesServlet extends HttpServlet {

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        try {

            // SESSION

            HttpSession session =
                    request.getSession();

            String email =
                    (String) session.getAttribute(
                            "studentEmail"
                    );

            // LOGIN CHECK

            if(email == null){

                response.sendRedirect(
                        "loginStudent.jsp"
                );

                return;
            }

            // DATABASE CONNECTION

            Connection con =
                    DBConnection.getConnection();

            // QUERY

            String query =
                    "SELECT * FROM students WHERE email=?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, email);

            ResultSet rs =
                    ps.executeQuery();

            // DATA SEND TO JSP

            if(rs.next()){

                request.setAttribute(
                        "id",
                        rs.getInt("id")
                );

                request.setAttribute(
                        "name",
                        rs.getString("name")
                );

                request.setAttribute(
                        "email",
                        rs.getString("email")
                );

                request.setAttribute(
                        "department",
                        rs.getString("department")
                );

                request.setAttribute(
                        "duration",
                        rs.getString("duration")
                );

                request.setAttribute(
                        "fees",
                        rs.getString("fees")
                );

                request.setAttribute(
                        "photo",
                        rs.getString("photo")
                );
            }

            // FORWARD

            request.getRequestDispatcher(
                    "viewFees.jsp"
            ).forward(request, response);

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(e);
        }
    }
}