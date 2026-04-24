package com.p.Employee;

import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.p.Company.CompanyRepository;
import com.p.Contants.Constants;
import com.p.Contants.ResponseEntityObject;
import com.p.entity.Company;
import com.p.entity.Employee;
import com.p.entity.Role;
import com.p.role.RoleRepository;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class EmployeeService {

	private final EmployeeRepository employeeRepository;
	private final EmployeeMapper mapper;
	private final CompanyRepository companyRepository;

	private final RoleRepository roleRepository;
	private final PasswordEncoder passwordEncoder;

	@Transactional
	public ResponseEntity<?> create(String companyUuid, EmployeeRequestDto dto) {

		Optional<Company> optionalCompany = companyRepository.findByUuid(companyUuid);

		if (optionalCompany.isEmpty()) {
			return new ResponseEntity<>(new ResponseEntityObject(false, "Company Not Found", optionalCompany),
					HttpStatus.OK);
		}
		Company company = optionalCompany.get();

		Employee employee = mapper.toEntity(dto, company);

		employee.setPassword(dto.getPassword());

		String roleName = dto.getRole();
		if (roleName == null || roleName.isEmpty()) {
			roleName = "ROLE_EMPLOYEE";
		}
		Role role = roleRepository.findByName(roleName);

		if (role == null) {
			return new ResponseEntity<>(new ResponseEntityObject(false, "Role Not Found", null), HttpStatus.NOT_FOUND);
		}

		Employee saved = employeeRepository.save(employee);

		EmployeeResponseDto emp = mapper.toDto(saved);
		return new ResponseEntity<>(new ResponseEntityObject(true, "Employee is created", emp), HttpStatus.OK);
	}

	public ResponseEntity<?> getByUuid(String companyUuid, String employeeUuid) {

		Optional<Employee> employee = employeeRepository.findByUuidAndCompany_Uuid(employeeUuid, companyUuid);

		if (employee.isEmpty()) {
			return new ResponseEntity<>(new ResponseEntityObject(false, "Employee Not Found", employee),
					HttpStatus.NOT_FOUND);
		}

		return new ResponseEntity<>(new ResponseEntityObject(true, "Employee Found", mapper.toDto(employee.get())),
				HttpStatus.OK);
	}

	public ResponseEntity<?> getAll(String companyUuid) {

		List<Employee> list = employeeRepository.findByCompany_Uuid(companyUuid).orElse(List.of());

		if (list.isEmpty()) {
			return new ResponseEntity<>(new ResponseEntityObject(false, "Employee Not Found", list),
					HttpStatus.NOT_FOUND);
		}

		return new ResponseEntity<>(
				new ResponseEntityObject(true, "Employee Found", list.stream().map(mapper::toDto).toList()),
				HttpStatus.OK);
	}

	public ResponseEntity<?> update(String companyUuid, String employeeUuid, EmployeeRequestDto dto) {

		Optional<Employee> employeeOpt = employeeRepository.findByUuidAndCompany_Uuid(employeeUuid, companyUuid);

		if (employeeOpt.isEmpty()) {
			return new ResponseEntity<>(new ResponseEntityObject(false, "Employee not found", null),
					HttpStatus.NOT_FOUND);
		}

		Employee employee = employeeOpt.get();

		mapper.toUpdate(employee, dto);

		if (dto.getRole() != null && !dto.getRole().isEmpty()) {
			Role role = roleRepository.findByName(dto.getRole());
			Set<Role> roleSet = new HashSet<>();
			roleSet.add(role);

		}

		Employee saved = employeeRepository.save(employee);

		return new ResponseEntity<>(
				new ResponseEntityObject(true, "Employee updated successfully", mapper.toDto(saved)), HttpStatus.OK);
	}

	public ResponseEntity<?> deleteByUuid(String companyUuid, String employeeUuid) {

		Optional<Employee> employee = employeeRepository.findByUuidAndCompany_Uuid(employeeUuid, companyUuid);

		if (employee.isEmpty()) {
			return new ResponseEntity<>(new ResponseEntityObject(false, "Employee not found", null),
					HttpStatus.NOT_FOUND);
		}

		employeeRepository.delete(employee.get());

		return new ResponseEntity<>(new ResponseEntityObject(true, "Employee deleted successfully", null),
				HttpStatus.OK);
	}
}