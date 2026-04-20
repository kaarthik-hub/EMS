package com.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.model.Employee;

public class EmployeeDAO {
	Connection connection = null;

	public boolean saveEmployee(Employee employee) throws ClassNotFoundException, SQLException {
		connection = ConnectionManager.getConnection();
		String query = "insert into employee values(?,?,?,?,?,?,?,?)";
		
		PreparedStatement statement = connection.prepareStatement(query);
		statement.setString(1, employee.getEmail());
		statement.setString(2, employee.getName());
		statement.setString(3, employee.getPassword());
		statement.setInt(4, employee.getAge());
		statement.setString(5, employee.getGender());
		statement.setString(6, employee.getMobile());
		statement.setString(7, employee.getDepartment());
		statement.setString(8, employee.getAddress());
		
		int count = statement.executeUpdate();
		
		if(count!=0) {
			return true;
		}else {
			return false;
		}
		
	}
	
	public void commit() throws SQLException {
		connection.commit();
		connection.close();
	}
	public void rollback() throws SQLException {
		connection.rollback();
		connection.close();
	}

	public boolean checkLogin(String email, String password) throws ClassNotFoundException, SQLException {
		
		Connection connection = ConnectionManager.getConnection();
		connection.setAutoCommit(true);
		
		
		String query = "select count(*) from employee where email =? and password = ?";
		
		PreparedStatement statement = connection.prepareStatement(query);
		statement.setString(1, email);
		statement.setString(2, password);
		statement.executeUpdate();
		
		ResultSet set = statement.executeQuery();
		int count = 0;
		if(set.next()) {
			count = set.getInt(1);
		}
		
		connection.close();
		
		if(count==0) {
			return false;
		}else {
			return true;
		}
	}

	public List<Employee> getAllEmployees() throws ClassNotFoundException, SQLException {
		Connection connection = ConnectionManager.getConnection();
		connection.setAutoCommit(true);
		List<Employee> empList = new ArrayList<Employee>();
		
		String query = "select * from employee";
		
		PreparedStatement statement = connection.prepareStatement(query);
		ResultSet set = statement.executeQuery();
		
		while(set.next()) {
			Employee obj = new Employee();
			obj.setEmail(set.getString(1));
			obj.setName(set.getString(2));
			obj.setAge(set.getInt(4));
			obj.setGender(set.getString(5));
			obj.setMobile(set.getString(6));
			obj.setDepartment(set.getString(7));
			obj.setAddress(set.getString(8));
			
			empList.add(obj);
		}
		connection.close();
		return empList;
	}

}
