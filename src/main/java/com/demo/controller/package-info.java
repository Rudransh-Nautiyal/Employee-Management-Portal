package com.demo.controller;
import org.springframework.web.bind.annotation.RestController;
import java.util.logging.Logger;
import org.apache.logging.log4j.Logger;
import org.springframework.web.bind.annotation.RestContoller;

import com.demo.modal.Department;
import com.demo.service.DepartmentService;
@RestController
public class DepartmentController
{
	static final Logger logger=Logger.getLogger(DepartmentController.class.getName());
	@AutoWired
	private DepartmentService departmentservice;
	@GetMapping("/departments")
	public List<Department>getAllDepartment()
	{
		deparmentservice.getAllDepartments();
	}
	@GetMapping("/departments/{id}")
	public Department getDepartment(@PathVariable int id)
	{
		return departmentservice.getDepartment(id);
	}
	@PostMapping("departments")
	public void addDepartment(@RequestBody Department d)
	{
		departmentservice.addDepartment(d);
	}
	@PutMapping("departments/{id}")
	public void updateDepartment(@RequestBody Department d, @PathVariable int id)
	{
		departmentservice.updateDepartment(d, id);
	}
	@DeleteMapping("departments")
	public void deleteDepartments()
	{
		departmentservice.deleteAllDepartments();
	}
	@DeleteMapping("departments/{id}")
	public void deleteDepartmentById(@RequestBody Department d,@PathVariable int id)
	{
		departmentservice.deleteByDepartmentId(id);
	}
	@PatchMapping("departments/{id}")
	public void patchDepartmentById(@RequestBody Department d,@PathVariable int id)
	{
		departmentservice.patchByDepartmentId(id);
	}
}