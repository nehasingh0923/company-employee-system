package com.p.Company;

import java.util.List;

import com.p.Employee.EmployeeResponseDto;

import lombok.Data;

@Data
public class CompanyResponseDto {
	private Long id;
	private String uuid;
	private String name;
	private String email;
	private String address;
	private String state;
	private String phone;
	private List<EmployeeResponseDto> employees;


}
