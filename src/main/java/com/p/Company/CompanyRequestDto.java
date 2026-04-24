package com.p.Company;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CompanyRequestDto {

	private String uuid;

	@NotBlank(message = "Name is required")
	@Size(min = 2, max = 12, message = "Name must be between 2 to 12 characters")
	private String name;

	@NotBlank(message = "Email is required")
	@Email(message = "Invalid email format")
	private String email;

	@NotBlank(message = "Address is required")
	private String address;

	@NotBlank(message = "State is required")
	private String state;

	@NotBlank(message = "Phone number is required")
	private String phone;


}
