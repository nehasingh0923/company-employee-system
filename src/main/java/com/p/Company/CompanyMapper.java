package com.p.Company;

import java.util.UUID;

import org.springframework.stereotype.Component;

import com.p.entity.Company;

@Component
public class CompanyMapper {
	
	//dto to entity
	public Company toEntity(CompanyRequestDto comp) {
		
		Company company=new Company();
		company.setUuid(UUID.randomUUID().toString());
		company.setName(comp.getName());
		company.setEmail(comp.getEmail());
		company.setPhone(comp.getPhone());
		company.setAddress(comp.getAddress());
		company.setState(comp.getState());
		
		return company;
	}
	//entity to dto
	public CompanyResponseDto toDto(Company company) {
		CompanyResponseDto res=new CompanyResponseDto();
		
		res.setId(company.getId());
		res.setUuid(company.getUuid());
	    res.setName(company.getName());
	    res.setEmail(company.getEmail());
	    res.setPhone(company.getPhone());
	    res.setAddress(company.getAddress());
	    res.setState(company.getState());
	    
	    return res;
	    
	}
	
	//update entity
	public void toUpdate(Company company,CompanyRequestDto dto) {
		
		company.setName(dto.getName());
		company.setEmail(dto.getEmail());
		company.setPhone(dto.getPhone());
		company.setState(dto.getState());
		company.setAddress(dto.getAddress());
	}

}
