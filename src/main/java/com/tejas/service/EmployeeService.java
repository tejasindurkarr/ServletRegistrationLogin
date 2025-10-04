package com.tejas.service;

import com.tejas.dao.EmployeeDao;
import com.tejas.entity.Employee;

public class EmployeeService {
	EmployeeDao dao= new EmployeeDao();
	
	public String insertEmp(Employee employee) {
		return dao.insertEmployee(employee);
		
	}
	
	
	public Employee login(String email, String password) {       //get empl details
	    return dao.getEmployeeByLogin(email, password);
	}


}
