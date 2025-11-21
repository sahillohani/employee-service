package com.sahil.employee_service.dto;

public class ApiResponseDto {

	private DepartmentDto department;
	private EmployeeDto employee;
	public ApiResponseDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	public ApiResponseDto(DepartmentDto department, EmployeeDto employee) {
		super();
		this.department = department;
		this.employee = employee;
	}
	public DepartmentDto getDepartment() {
		return department;
	}
	public void setDepartment(DepartmentDto department) {
		this.department = department;
	}
	public EmployeeDto getEmployee() {
		return employee;
	}
	public void setEmployee(EmployeeDto employee) {
		this.employee = employee;
	}
	
	
	
}
