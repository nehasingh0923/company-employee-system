package com.p.Company;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.p.Contants.ResponseEntityObject;
import com.p.entity.Company;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class CompanyService {

	private final CompanyRepository companyRepository;
	private final CompanyMapper mapper;

	@Transactional
	public ResponseEntity<CompanyResponseDto> create(CompanyRequestDto comp) {

		Company company = mapper.toEntity(comp);
		Company savedCompany = companyRepository.save(company);

		return new ResponseEntity<>(mapper.toDto(savedCompany), HttpStatus.CREATED);
	}

	public ResponseEntity<?> getByUuid(String companyUuid) {

		Optional<Company> optionalCompany = companyRepository.findByUuid(companyUuid);

		if (optionalCompany.isEmpty()) {
			return new ResponseEntity<>(new ResponseEntityObject(false, "Company Not Found", null), HttpStatus.OK);
		}

		Company company = optionalCompany.get();

		return new ResponseEntity<>(mapper.toDto(company), HttpStatus.OK);
	}

	@Transactional
	public ResponseEntity<?> update(String companyUuid, CompanyRequestDto dto) {

		Optional<Company> optionalCompany = companyRepository.findByUuid(companyUuid);

		if (optionalCompany.isEmpty()) {
			return new ResponseEntity<>(new ResponseEntityObject(false, "Company Not Found", null), HttpStatus.OK);
		}

		Company company = optionalCompany.get();

		mapper.toUpdate(company, dto);
		Company updated = companyRepository.save(company);

		return new ResponseEntity<>(mapper.toDto(updated), HttpStatus.OK);
	}

	@Transactional
	public ResponseEntity<?> delete(String companyUuid) {

		Company company = companyRepository.findByUuid(companyUuid)
				.orElseThrow(() -> new RuntimeException("Company not found"));

		companyRepository.delete(company);

		return new ResponseEntity<>("Deleted successfully", HttpStatus.OK);
	}

	public Page<?> getAll(String name, String state, String email, Pageable pageable) {

		Page<Company> companyPage = companyRepository.searchCompanies(name, state, email, pageable);

		return companyPage.map(mapper::toDto);
	}
}