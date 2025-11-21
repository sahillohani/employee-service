package com.sahil.employee_service.dto;


	public class DepartmentDto {
		private int id;
		private String  departmentName;
		private String departmentDescription;
		private String departmentCode;
		public int getId() {
			return id;
		}
		public void setId(int id) {
			this.id = id;
		}
		public String getDepartmentName() {
			return departmentName;
		}
		public void setDepartmentName(String departmentName) {
			this.departmentName = departmentName;
		}
		public String getDepartmentDescription() {
			return departmentDescription;
		}
		public void setDepartmentDescription(String departmentDescription) {
			this.departmentDescription = departmentDescription;
		}
		public String getDepartmentCode() {
			return departmentCode;
		}
		public void setDepartmentCode(String departmentCode) {
			this.departmentCode = departmentCode;
		}
		public DepartmentDto(int id, String departmentName, String departmentDescription, String departmentCode) {
			super();
			this.id = id;
			this.departmentName = departmentName;
			this.departmentDescription = departmentDescription;
			this.departmentCode = departmentCode;
		}
		public DepartmentDto() {
			super();
			// TODO Auto-generated constructor stub
		}
		
		
	}

