package com.sahil.employee_service.service;

import com.sahil.employee_service.dto.EmployeeDto;

public interface EmployeeService{

	EmployeeDto findEmployeeByName(String empCode);
//

	EmployeeDto saveEmployee(EmployeeDto employeedto);

	EmployeeDto getEmployeeById(int empId);
	
	}
