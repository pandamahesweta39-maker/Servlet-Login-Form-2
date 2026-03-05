package com.mahi;

import java.io.*;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/Login")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");
        String role = request.getParameter("role");

        if(username != null && password != null
                && !username.isEmpty() && !password.isEmpty()) {

            if(role.equals("admin")) {
                response.sendRedirect("admin.html");
            }
            else {
                response.sendRedirect("user.html");
            }

        } else {
            response.getWriter().println(
                    "<h3>Username or Password cannot be empty!</h3>" +
                            "<a href='login.html'>Go Back</a>"
            );
        }
    }
}