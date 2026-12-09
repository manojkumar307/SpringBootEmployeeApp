package com.example.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.demo.Service.EmployeeService;
import com.example.entity.Employee;


@Controller 
public class EmployeeeController {
	
	final EmployeeService empServ;


	EmployeeeController(EmployeeService empServ) {
		this.empServ = empServ;
	}
	
	
	@GetMapping("/")
	public String welcome() {
		return "index";
	}
	
	@PostMapping("/employee")
	@ResponseBody
	public Employee createEmployee (@RequestParam String name, @RequestParam int age, @RequestParam String gender, @RequestParam String email)
	
	{
		Employee emp = empServ.getEmployee(name, age, gender, email);
		return emp;
	}

}
