package com.roshan.Employee.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.roshan.Employee.Entity.Employee;
import com.roshan.Employee.Service.EmployeeService;

@RestController
public class EmployeeController {
	
	
	private EmployeeService employeeService;
	
	@GetMapping("/read")
	public List<Employee> read(){
		return employeeService.readAllEmployee();
	}
	
	@PostMapping("/create")
	public Employee create(Employee employee) {
		return employeeService.creatAllEmployee(employee);
	}
	
	@DeleteMapping("{id}")
    public String delete(@PathVariable Long id) {
		return employeeService.deletedEmployee(id);
		
	}	
	
	@PutMapping("{id}")
	public Employee update(@RequestBody Employee employee, Long id) {
		employee.setId(id);
		return employeeService.updatedEmployee(employee, id);
	}
	

}
