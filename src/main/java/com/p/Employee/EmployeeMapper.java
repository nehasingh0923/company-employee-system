package com.p.Employee;

import java.util.UUID;

import org.springframework.stereotype.Component;

import com.p.entity.Company;
import com.p.entity.Employee;

@Component
public class EmployeeMapper {

	public EmployeeResponseDto toDto(Employee employee) {

		EmployeeResponseDto res = new EmployeeResponseDto();

		res.setId(employee.getId());
		res.setUuid(employee.getUuid());

		res.setFirstName(employee.getFirstName());
		res.setLastName(employee.getLastName());

		res.setEmail(employee.getEmail());
		res.setDateOfBirth(employee.getDateOfBirth());
		res.setSalary(employee.getSalary());
		res.setJoiningDate(employee.getJoiningDate());
		res.setExistingDate(employee.getExistingDate());
		res.setPhone(employee.getPhone());

		if (employee.getCompany() != null) {
			res.setName(employee.getCompany().getName());
		}

		return res;
	}

	public void toUpdate(Employee employee, EmployeeRequestDto dto) {

		employee.setFirstName(dto.getFirstName());
		employee.setLastName(dto.getLastName());
		employee.setEmail(dto.getEmail());
		employee.setDateOfBirth(dto.getDateOfBirth());
		employee.setSalary(dto.getSalary());
		employee.setJoiningDate(dto.getJoiningDate());
		employee.setExistingDate(dto.getExistingDate());
		employee.setPhone(dto.getPhone());

	}

	public Employee toEntity(EmployeeRequestDto comp, Company company) {
		Employee employee = new Employee();

		employee.setUuid(UUID.randomUUID().toString());
		employee.setFirstName(comp.getFirstName());
		employee.setLastName(comp.getLastName());
		employee.setPassword(comp.getPassword());
		employee.setEmail(comp.getEmail());
		employee.setDateOfBirth(comp.getDateOfBirth());
		employee.setSalary(comp.getSalary());
		employee.setJoiningDate(comp.getJoiningDate());
		employee.setExistingDate(comp.getExistingDate());
		employee.setPhone(comp.getPhone());
		employee.setCompany(company);

		return employee;
	}
}