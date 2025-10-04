package com.tejas.Servlet;

import java.io.IOException;

import com.tejas.entity.Employee;
import com.tejas.service.EmployeeService;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/save")
public class RegisterServlet extends HttpServlet {
	
	@Override
	protected void service(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		resp.setContentType("text/html");
		EmployeeService service=new EmployeeService();
		
		String name=req.getParameter("name");
		String email=req.getParameter("email");
		String password=req.getParameter("password");
		String city=req.getParameter("city");
		String gender=req.getParameter("gender");
		
		
		Employee employee=new Employee(name, email, password, city, gender);
		
		String msg = service.insertEmp(employee);
		
//		resp.getWriter().print("<h2 style='color:green'>"+msg+"<h2>");      //this is for index.html
		
		req.setAttribute("message", msg);
		req.getRequestDispatcher("index.jsp").include(req, resp);
	}

	
	} 
