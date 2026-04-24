package com.p.role;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.p.entity.Role;
public interface RoleRepository extends JpaRepository<Role, Long> {

    Role findByName(String name);
}