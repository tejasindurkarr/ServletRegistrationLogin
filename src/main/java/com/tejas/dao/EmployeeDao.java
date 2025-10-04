package com.tejas.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.tejas.DBConnection.JDBCConnection;
import com.tejas.entity.Employee;

public class EmployeeDao {
	
	public String insertEmployee(Employee employee) {
		
		Connection connection = JDBCConnection.getDbConnection();
		
		try {
			PreparedStatement pst = connection.prepareStatement("insert into employees values(?,?,?,?,?)");
			pst.setString(1, employee.getName());
			pst.setString(2, employee.getEmail());
			pst.setString(3, employee.getPassword());
			pst.setString(4, employee.getCity());
			pst.setString(5, employee.getGender());
			
			pst.executeUpdate();
			
			
		}catch(SQLException e) {
			e.printStackTrace();
	}
		
		return "Employee Save success !";
	}
	
	
	
	public Employee getEmployeeByLogin(String email, String password) {          //get emp details in login page
	    Employee emp = null;
	    Connection con = new JDBCConnection().getDbConnection();

	    try {
	        PreparedStatement pst = con.prepareStatement("SELECT * FROM employees WHERE email=? AND password=?");
	        pst.setString(1, email);
	        pst.setString(2, password);
	        ResultSet rs = pst.executeQuery();
	        
	        if (rs.next()) {
	            emp = new Employee(
	                rs.getString("name"),
	                rs.getString("email"),
	                rs.getString("password"),
	                rs.getString("city"),
	                rs.getString("gender")
	            );
	        }
	    } catch (SQLException e) {
	        e.printStackTrace();
	    }
	    return emp;
	}


}
