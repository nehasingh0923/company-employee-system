package com.p.Employee;

import java.time.LocalDate;

import org.springframework.stereotype.Component;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class EmployeeRequestDto {

	@NotBlank
	private String firstName;

	private String lastName;

	@NotBlank
	@Email
	private String email;

	@NotBlank
	@Size(min = 6)
	private String password;

	@NotNull
	private LocalDate dateOfBirth;

	@NotNull
	private Double salary;

	@NotNull
	private LocalDate joiningDate;

	private LocalDate existingDate;

	@NotBlank
	private String phone;

	private String role;
}