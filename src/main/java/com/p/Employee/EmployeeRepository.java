package com.p.Employee;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.p.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long>{
	
	Optional<Employee> findByUuidAndCompany_Uuid(String employeeUuid, String companyUuid);
	Optional<List<Employee>> findByCompany_Uuid(String companyUuid);
	Optional<Employee> findByEmail(String email);


}
