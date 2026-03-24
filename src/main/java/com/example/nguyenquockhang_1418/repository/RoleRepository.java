package com.example.nguyenquockhang_1418.repository;

import com.example.nguyenquockhang_1418.entity.Role;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(String name);
}
