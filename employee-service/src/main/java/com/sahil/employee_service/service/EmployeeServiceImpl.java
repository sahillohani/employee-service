package com.sahil.employee_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.sahil.employee_service.dto.ApiResponseDto;
import com.sahil.employee_service.dto.DepartmentDto;
import com.sahil.employee_service.dto.EmployeeDto;
import com.sahil.employee_service.entity.Employee;
import com.sahil.employee_service.repository.EmployeeRepository;
@Service
public class EmployeeServiceImpl implements EmployeeService{
	@Autowired 
	private EmployeeRepository employeeRepo;
	@Autowired
	private RestTemplate restTemplate;
	
	public EmployeeDto saveEmployee(EmployeeDto employeeDto) {
		
		Employee employee = new Employee(employeeDto.getId(),employeeDto.getFirstName(),employeeDto.getLastName(),employeeDto.getEmail(),employeeDto.getDepartmentCode());
		employeeRepo.save(employee);
		EmployeeDto savedEmployee = new EmployeeDto(employee.getId(),employee.getFirstName(),employee.getLastName(),employee.getEmail(),employee.getDepartmentCode());
		return savedEmployee;
		
	}
	
	@Override
	public EmployeeDto findEmployeeByName(String empFirstName) {
		Employee employee = employeeRepo.findByFirstName(empFirstName);
		EmployeeDto empDto = new EmployeeDto(employee.getId(),employee.getFirstName(),employee.getLastName(),employee.getEmail(),employee.getDepartmentCode());
		return empDto;
	}

	@Override
	public ApiResponseDto getEmployeeById(int empId) {
				
		Employee employee = employeeRepo.getById(empId);
		
		ResponseEntity<DepartmentDto> responseEntity = restTemplate.getForEntity("http://localhost:8080/api/departments/code/" + employee.getDepartmentCode(), DepartmentDto.class);

		DepartmentDto departmentDto = responseEntity.getBody();
				
		EmployeeDto empDto = new EmployeeDto(employee.getId(),employee.getFirstName(),employee.getLastName(),employee.getEmail(),employee.getDepartmentCode());
		
		ApiResponseDto apiRsponseDto = new ApiResponseDto();
		apiRsponseDto.setDepartment(departmentDto);
		apiRsponseDto.setEmployee(empDto);
		
		
		return apiRsponseDto;
	}
}
