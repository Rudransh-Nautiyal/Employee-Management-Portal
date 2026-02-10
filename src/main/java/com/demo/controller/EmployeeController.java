package com.demo.controller;
import org.springframework.web.bind.annotation.RestController;

import com.demo.service.EmployeeService;

import java.util.logging.Logger;
import org.apache.logging.log4j.Logger;
import org.springframework.web.bind.annotation.RestContoller;
import org.springframework.beans.factory.annotation.AutoWired;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
public class EmployeeController
{
	static final Logger logger=Logger.getLogger(EmployeeController.class.getName());
	@Autowired
	private EmployeeService employeeservice;
	@GetMapping("/employees")
	public List<Employees>getAllEmployees()
	{
		employeeservice.getAllEmployees();
	}
	@GetMapping("/employees/{id}")
	public Employee getEmployee(@PathVariable int id)
	{
		return employeeservice.getEmployee(id);
	}
	@PostMapping("/employees")
	public Employee getEmployee(@RequestBody Employee e)
	{
		employeeservice.addEmployee(e);
	}
	@PutMapping("/employees/{id}")
	public void updateDepartment(@RequestBody Employee e, @PathVariable int id)
	{
		employeeservice.updateEmployee(e, id);
	}
	@DeleteMapping("/employees")
	public void deleteEmployees()
	{
		employeeservice.deleteAllEmployees();
	}
	@DeleteMapping("/employees/{id}")
	public void deleteEmployeeById(@RequestBody Employee e,@PathVariable int id)
	{
		employeeservice.deleteByEmployeeId(id);
	}
	@PatchMapping("/employees/{id}")
	public void patchEmployeeById(@RequestBody Employee e,@PathVariable int id)
	{
		employeeservice.patchByEmployeeId(id);
	}
}
