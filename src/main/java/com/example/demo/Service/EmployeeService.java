package com.example.demo.Service;

import org.springframework.stereotype.Service;

import com.example.demo.repository.EmployeeRepository;
import com.example.entity.Employee;

@Service
public class EmployeeService {

	final EmployeeRepository empRepo;

	EmployeeService(EmployeeRepository empRepo) {
		this.empRepo = empRepo;
	}

	public Employee getEmployee(String name, int age, String gender, String email) {

		Employee st = new Employee(name, age, gender, email);

		return empRepo.save(st); // Student 

	}

}

