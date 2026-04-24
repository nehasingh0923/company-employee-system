package com.p.auth;

import java.util.HashSet;
import java.util.Set;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.p.Contants.Constants;
import com.p.Employee.EmployeeRepository;
import com.p.entity.Employee;
import com.p.entity.Role;
import com.p.entity.UserRole;
import com.p.role.RoleRepository;
import com.p.role.UserRoleRepository;
import com.p.security.JwtUtil;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final EmployeeRepository employeeRepository;
    private final UserRoleRepository userRoleRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public ResponseEntity<?> login(AuthRequest request) {

        try {
            authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                    request.getEmail(),
                    request.getPassword()
                )
            );

            Employee employee = employeeRepository.findByEmail(request.getEmail())
                    .orElseThrow(() -> new RuntimeException("User not found"));

            String token = jwtUtil.generateToken(employee);

            return ResponseEntity.ok(new AuthResponse(token));

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid email or password");
        }
    }

 
    public ResponseEntity<?> register(AuthRequest request) {

        
        if (employeeRepository.findByEmail(request.getEmail()).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("User already exists");
        }
        
        Employee emp = new Employee();
        emp.setEmail(request.getEmail());
        emp.setPassword(passwordEncoder.encode(request.getPassword()));

        Role role = roleRepository.findById(Constants.ADMIN_ID)
                .orElseThrow(() -> new RuntimeException("Role not found"));

  
        employeeRepository.save(emp);

        UserRole userRole = new UserRole();
        userRole.setEmployee(emp);
        userRole.setRole(role);

        userRoleRepository.save(userRole);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body("User registered successfully");
    }
}