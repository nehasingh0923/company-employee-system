package com.p.Employee;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

import lombok.Data;

@Data
public class EmployeeResponseDto {

	private Long id;
	private String uuid;

	private String firstName;
	private String lastName;

	private String email;
	private String phone;

	private LocalDate dateOfBirth;
	private LocalDate joiningDate;
	private LocalDate existingDate;

	private Double salary;

	private String name;
}