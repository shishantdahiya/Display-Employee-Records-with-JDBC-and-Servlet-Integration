
package com.example;

import java.io.*;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class EmployeeServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // JDBC details
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/companydb";
    private static final String JDBC_USER = "root";
    private static final String JDBC_PASS = "your_mysql_password"; // change this

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        String empIdParam = request.getParameter("empId");

        out.println("<html><head><title>Employee List</title>");
        out.println("<style>");
        out.println("body{font-family:Arial, sans-serif;background:#f9fafb;padding:20px;}");
        out.println("table{margin:auto;border-collapse:collapse;width:60%;background:white;}");
        out.println("th,td{padding:10px;border:1px solid #ccc;text-align:center;}");
        out.println("th{background:#2563eb;color:white;}");
        out.println("a{display:inline-block;margin:10px;text-decoration:none;color:#2563eb;}");
        out.println("</style></head><body>");
        out.println("<h2 style='text-align:center;'>Employee Records</h2>");
        out.println("<div style='text-align:center;'><a href='employee.html'>Back to Search</a></div>");

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(JDBC_URL, JDBC_USER, JDBC_PASS);

            PreparedStatement ps;
            if (empIdParam != null && !empIdParam.trim().isEmpty()) {
                ps = conn.prepareStatement("SELECT * FROM Employee WHERE EmpID = ?");
                ps.setInt(1, Integer.parseInt(empIdParam));
            } else {
                ps = conn.prepareStatement("SELECT * FROM Employee");
            }

            ResultSet rs = ps.executeQuery();

            out.println("<table>");
            out.println("<tr><th>EmpID</th><th>Name</th><th>Salary</th></tr>");

            boolean found = false;
            while (rs.next()) {
                found = true;
                out.println("<tr>");
                out.println("<td>" + rs.getInt("EmpID") + "</td>");
                out.println("<td>" + rs.getString("Name") + "</td>");
                out.println("<td>" + rs.getDouble("Salary") + "</td>");
                out.println("</tr>");
            }

            if (!found) {
                out.println("<tr><td colspan='3' style='color:red;'>No employee found with the given ID.</td></tr>");
            }

            out.println("</table>");

            rs.close();
            ps.close();
            conn.close();

        } catch (Exception e) {
            e.printStackTrace(out);
        }

        out.println("</body></html>");
    }
}
<?xml version="1.0" encoding="UTF-8"?>
<web-app xmlns="https://jakarta.ee/xml/ns/jakartaee"
         xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance"
         xsi:schemaLocation="https://jakarta.ee/xml/ns/jakartaee 
         https://jakarta.ee/xml/ns/jakartaee/web-app_5_0.xsd"
         version="5.0">

    <servlet>
        <servlet-name>EmployeeServlet</servlet-name>
        <servlet-class>com.example.EmployeeServlet</servlet-class>
    </servlet>

    <servlet-mapping>
        <servlet-name>EmployeeServlet</servlet-name>
        <url-pattern>/EmployeeServlet</url-pattern>
    </servlet-mapping>

</web-app>
