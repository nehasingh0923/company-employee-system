package com.p.role;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.p.entity.UserRole;
public interface UserRoleRepository extends JpaRepository<UserRole, Long> {

    List<UserRole> findByEmployee_Id(Long id);
}