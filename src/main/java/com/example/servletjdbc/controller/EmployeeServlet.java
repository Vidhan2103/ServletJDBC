package com.example.servletjdbc.controller;

import java.io.*;
import java.sql.*;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

@WebServlet("/employees")
public class EmployeeServlet extends HttpServlet {

    private static final String URL = "jdbc:mysql://localhost:3306/companydb";
    private static final String USER = "root";
    private static final String PASSWORD = "your_password";

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String empIdParam = request.getParameter("empId");

        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            out.println("<html><body>");
            out.println("<h2>Employee Records</h2>");
            out.println("<form method='get' action='employees'>");
            out.println("Search by Employee ID: <input type='text' name='empId'>");
            out.println("<input type='submit' value='Search'>");
            out.println("</form><br>");

            String query;
            PreparedStatement stmt;

            if (empIdParam != null && !empIdParam.isEmpty()) {
                query = "SELECT * FROM employee WHERE EmpID = ?";
                stmt = conn.prepareStatement(query);
                stmt.setInt(1, Integer.parseInt(empIdParam));
            } else {
                query = "SELECT * FROM employee";
                stmt = conn.prepareStatement(query);
            }

            ResultSet rs = stmt.executeQuery();
            out.println("<table border='1' cellpadding='8'><tr><th>EmpID</th><th>Name</th><th>Salary</th></tr>");
            boolean found = false;
            while (rs.next()) {
                found = true;
                out.println("<tr><td>" + rs.getInt("EmpID") + "</td><td>" +
                            rs.getString("Name") + "</td><td>" +
                            rs.getDouble("Salary") + "</td></tr>");
            }
            out.println("</table>");

            if (!found && empIdParam != null) {
                out.println("<p>No employee found with ID: " + empIdParam + "</p>");
            }

            out.println("</body></html>");
        } catch (SQLException e) {
            e.printStackTrace(out);
        }
    }
}
