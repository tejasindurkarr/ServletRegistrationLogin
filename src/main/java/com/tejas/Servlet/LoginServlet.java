package com.tejas.Servlet;

import java.io.IOException;
import com.tejas.entity.Employee;
import com.tejas.service.EmployeeService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Get email and password from form
        String email = req.getParameter("email");
        String password = req.getParameter("password");

        // Call service layer
        EmployeeService service = new EmployeeService();
        Employee emp = service.login(email, password);

        if (emp != null) {
            // If login success → send data to welcome.jsp
            req.setAttribute("employee", emp);
            req.getRequestDispatcher("welcome.jsp").forward(req, resp);
        } else {
            // If login failed → show error on login.jsp
            req.setAttribute("message", "Invalid Email or Password!");
            req.getRequestDispatcher("login.jsp").forward(req, resp);
        }
    }
}
