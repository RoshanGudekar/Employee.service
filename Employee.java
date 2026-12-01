package com.roshan.Employee.Entity;

//import org.springframework.data.annotation.Id;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data

public class Employee {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	private String  name;
	private String department;
	private double baseSalary;
	
	
	public void setId(Long id) {
		this.id=id;
	}
	
	public Long getId() {
		return id;
	}
	
	public void setName(String name) {
		this.name=name;
	}
	
	public String getName() {
		return name;
	}
	
   public void setDepartment(String department) {
	   this.department=department;
   }
   
   public String getDepartment() {
	   return department;
   }
   
   public void setBaseSalary(Double baseSalary) {
	   this.baseSalary=baseSalary;
   }
   
   public Double getBaseSalary() {
	   return baseSalary;
   }
   

	

}
