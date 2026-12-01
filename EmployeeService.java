package com.roshan.Employee.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.roshan.Employee.Entity.Employee;
import com.roshan.Employee.Repository.EmployeeRepository;
import java.util.List;

@Service
public class EmployeeService {
	
	@Autowired
	private EmployeeRepository employeeRepository;
	
	
//	this is for read
	public List<Employee> readAllEmployee(){
		List<Employee> list=employeeRepository.findAll();
		return list;
	}
	
//	this is for create
	public Employee creatAllEmployee(Employee employee) {
		return employeeRepository.save(employee);
	}
	
//	this for delete
	public String deletedEmployee(Long id) {
		employeeRepository.deleteById(id);
		return "deleted Succefully";
	}


	
	
//	this is for update
	public Employee updatedEmployee(Employee employee,Long id) {
		employee.setId(id);
		
		return employeeRepository.save(employee);
		
	}

}
