package com.p.security;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import com.p.Employee.EmployeeRepository;
import com.p.entity.Employee;
import com.p.entity.UserRole;
import com.p.role.UserRoleRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final EmployeeRepository empRepository;
    private final UserRoleRepository userRoleRepository;

    @Override
    public UserDetails loadUserByUsername(String email) {

      Employee employee = empRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));

      List<UserRole> roles = userRoleRepository.findByEmployee_Id(employee.getId());

        return new org.springframework.security.core.userdetails.User(
                employee.getEmail(),
                employee.getPassword(),
                roles.stream()
                        .map(r -> new SimpleGrantedAuthority(r.getRole().getName()))
                        .toList()
        );
    }
}