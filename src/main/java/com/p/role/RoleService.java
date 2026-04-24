package com.p.role;

import java.util.List;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.p.entity.Role;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RoleService {

    private final RoleRepository roleRepository;

    public ResponseEntity<?> createRole(String name) {

        Role existing = roleRepository.findByName(name);

        if (existing != null) {
            return ResponseEntity.badRequest().body("Role already exists");
        }

        Role role = new Role();
        role.setName(name);

        return ResponseEntity.ok(roleRepository.save(role));
    }

    public ResponseEntity<List<Role>> getAllRoles() {
        return ResponseEntity.ok(roleRepository.findAll());
    }
    public ResponseEntity<?> getById(Long id) {

        Optional<Role> role = roleRepository.findById(id);

        if (role.isEmpty()) {
            return ResponseEntity.badRequest().body("Role not found");
        }

        return ResponseEntity.ok(role.get());
    }

    public ResponseEntity<?> deleteRole(Long id) {

        Optional<Role> role = roleRepository.findById(id);

        if (role.isEmpty()) {
            return ResponseEntity.badRequest().body("Role not found");
        }

        roleRepository.delete(role.get());

        return ResponseEntity.ok("Role deleted successfully");
    }
}