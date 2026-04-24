package com.p.Employee;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/employees")
public class EmployeeController {

	private final EmployeeService employeeService;

	@PreAuthorize("hasRole('ADMIN')")
	@PostMapping
	public ResponseEntity<?> create(@RequestParam String companyUuid, @Valid @RequestBody EmployeeRequestDto dto) {

		return employeeService.create(companyUuid, dto);
	}

	@PreAuthorize("hasAnyRole('ADMIN','EMPLOYEE')")
	@GetMapping
	public ResponseEntity<?> getByUuid(@RequestParam String companyUuid, @RequestParam String employeeUuid) {

		return employeeService.getByUuid(companyUuid, employeeUuid);
	}

	@PreAuthorize("hasRole('ADMIN')")
	@GetMapping("/all")
	public ResponseEntity<?> getAll(@RequestParam String companyUuid) {
		return employeeService.getAll(companyUuid);
	}

	@PreAuthorize("hasRole('ADMIN')")
	@PutMapping
	public ResponseEntity<?> update(@RequestParam String companyUuid, @RequestParam String employeeUuid,
			@RequestBody EmployeeRequestDto dto) {

		return employeeService.update(companyUuid, employeeUuid, dto);
	}

	@PreAuthorize("hasRole('ADMIN')")
	@DeleteMapping
	public ResponseEntity<?> delete(@RequestParam String companyUuid, @RequestParam String employeeUuid) {

		return employeeService.deleteByUuid(companyUuid, employeeUuid);
	}

}