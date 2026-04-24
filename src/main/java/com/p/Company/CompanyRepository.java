package com.p.Company;

import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.p.entity.Company;

public interface CompanyRepository extends JpaRepository<Company, Long>{
	
	
	  @Query("SELECT c FROM Company c WHERE c.uuid = :uuid") 
	  Optional<Company> findByUuid(@Param("uuid") String uuid);
	 
	

    // Search + Filter + Pagination
    @Query("SELECT c FROM Company c WHERE " +
           "(:name IS NULL OR c.name LIKE %:name%) AND " +
           "(:state IS NULL OR c.state LIKE %:state%) AND " +
           "(:email IS NULL OR c.email LIKE %:email%)")
    Page<Company> searchCompanies(
            String name,
            String state,
            String email,
            Pageable pageable);

	
}
