package com.sahil.employee_service.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sahil.employee_service.dto.ApiResponseDto;
import com.sahil.employee_service.dto.EmployeeDto;
import com.sahil.employee_service.service.EmployeeService;

@RestController
@RequestMapping("api/employee")

public class EmployeeController {

	@Autowired
	EmployeeService employeeService;
	

	@GetMapping("/name/{employee-Firstname}")
	public ResponseEntity<EmployeeDto> getEmployeeByFirstName(@PathVariable("employee-Firstname") String empFirstName){
		EmployeeDto departmentDtp = employeeService.findEmployeeByName(empFirstName);
		return new ResponseEntity<EmployeeDto>(departmentDtp, HttpStatus.FOUND);
	}
	
	@GetMapping("{id}")
	public ResponseEntity<ApiResponseDto> getEmployeeById(@PathVariable("id") int EmpId){
		ApiResponseDto apiResponseDto = employeeService.getEmployeeById(EmpId);
		return new ResponseEntity<ApiResponseDto>(apiResponseDto, HttpStatus.FOUND);
	}
	
	@PostMapping()
	public ResponseEntity<EmployeeDto> saveEmployee(@RequestBody EmployeeDto employeedto){
		EmployeeDto savedEmployee = employeeService.saveEmployee(employeedto);
		return new ResponseEntity<>(savedEmployee, HttpStatus.CREATED);
	}
}
	

