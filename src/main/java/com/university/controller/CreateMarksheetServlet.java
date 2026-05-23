// ======================================================
// FILE : CreateMarksheetServlet.java
// PACKAGE : com.university.controller
// ======================================================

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

@WebServlet("/CreateMarksheetServlet")
public class CreateMarksheetServlet extends HttpServlet {

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        try {

            String rollNumber =
                    request.getParameter("rollNumber");

            String semester =
                    request.getParameter("semester");

            int m1 =
                    Integer.parseInt(request.getParameter("marks1"));

            int m2 =
                    Integer.parseInt(request.getParameter("marks2"));

            int m3 =
                    Integer.parseInt(request.getParameter("marks3"));

            int m4 =
                    Integer.parseInt(request.getParameter("marks4"));

            int m5 =
                    Integer.parseInt(request.getParameter("marks5"));

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                            "SELECT * FROM students WHERE roll_number=?"
                    );

            ps.setString(1, rollNumber);

            ResultSet rs =
                    ps.executeQuery();

            if(rs.next()){

                String studentName =
                        rs.getString("name");

                String fatherName =
                        rs.getString("father_name");

                String department =
                        rs.getString("department");

                String photo =
                        rs.getString("photo");

                // AUTO SUBJECTS

                String s1="";
                String s2="";
                String s3="";
                String s4="";
                String s5="";

                if(department.equalsIgnoreCase("B.Tech")){

                    s1="Programming";
                    s2="Data Structure";
                    s3="DBMS";
                    s4="Java";
                    s5="Computer Network";

                }else if(department.equalsIgnoreCase("BCA")){

                    s1="C Language";
                    s2="Java";
                    s3="HTML";
                    s4="Python";
                    s5="DBMS";

                }else if(department.equalsIgnoreCase("MCA")){

                    s1="AI";
                    s2="Cloud Computing";
                    s3="Cyber Security";
                    s4="Advanced Java";
                    s5="Data Science";

                }else{

                    s1="Subject 1";
                    s2="Subject 2";
                    s3="Subject 3";
                    s4="Subject 4";
                    s5="Subject 5";
                }

                // TOTAL

                int total =
                        m1+m2+m3+m4+m5;

                double percentage =
                        total/5.0;

                // CGPA

                double cgpa =
                        percentage/9.5;

                // GRADE

                String grade="";

                if(percentage>=90){

                    grade="A+";

                }else if(percentage>=75){

                    grade="A";

                }else if(percentage>=60){

                    grade="B";

                }else if(percentage>=40){

                    grade="C";

                }else{

                    grade="F";
                }

                // RESULT

                String result =
                        percentage>=40 ? "PASS" : "FAIL";

                // INSERT

                PreparedStatement insert =
                        con.prepareStatement(
                                "INSERT INTO marksheets(roll_number,student_name,father_name,department,semester,photo,subject1,marks1,subject2,marks2,subject3,marks3,subject4,marks4,subject5,marks5,total_marks,percentage,cgpa,grade,result_status) VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)"
                        );

                insert.setString(1, rollNumber);
                insert.setString(2, studentName);
                insert.setString(3, fatherName);
                insert.setString(4, department);
                insert.setString(5, semester);
                insert.setString(6, photo);

                insert.setString(7, s1);
                insert.setInt(8, m1);

                insert.setString(9, s2);
                insert.setInt(10, m2);

                insert.setString(11, s3);
                insert.setInt(12, m3);

                insert.setString(13, s4);
                insert.setInt(14, m4);

                insert.setString(15, s5);
                insert.setInt(16, m5);

                insert.setInt(17, total);

                insert.setDouble(18, percentage);

                insert.setDouble(19, cgpa);

                insert.setString(20, grade);

                insert.setString(21, result);

                insert.executeUpdate();

                response.sendRedirect(
                        "marksheet.jsp?roll=" + rollNumber
                );
            }

        } catch (Exception e) {

            e.printStackTrace();

            response.getWriter().println(e.getMessage());
        }
    }
}