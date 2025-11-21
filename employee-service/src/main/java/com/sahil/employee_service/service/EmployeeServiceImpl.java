package com.sahil.employee_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sahil.employee_service.dto.EmployeeDto;
import com.sahil.employee_service.entity.Employee;
import com.sahil.employee_service.repository.EmployeeRepository;
@Service
public class EmployeeServiceImpl implements EmployeeService{
	@Autowired 
	private EmployeeRepository employeeRepo;
	
	public EmployeeDto saveEmployee(EmployeeDto employeeDto) {
		
		Employee employee = new Employee(employeeDto.getId(),employeeDto.getFirstName(),employeeDto.getLastName(),employeeDto.getEmail());
		employeeRepo.save(employee);
		EmployeeDto savedEmployee = new EmployeeDto(employee.getId(),employee.getFirstName(),employee.getLastName(),employee.getEmail());
		return savedEmployee;
		
	}
	
	@Override
	public EmployeeDto findEmployeeByName(String empFirstName) {
		Employee employee = employeeRepo.findByFirstName(empFirstName);
		EmployeeDto empDto = new EmployeeDto(employee.getId(),employee.getFirstName(),employee.getLastName(),employee.getEmail());
		return empDto;
	}

	@Override
	public EmployeeDto getEmployeeById(int empId) {
		Employee employee = employeeRepo.getById(empId);
		EmployeeDto empDto = new EmployeeDto(employee.getId(),employee.getFirstName(),employee.getLastName(),employee.getEmail());
		return empDto;
	}
}
