package com.example.nguyenquockhang_1418.repository;

import com.example.nguyenquockhang_1418.entity.Patient;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PatientRepository extends JpaRepository<Patient, Long> {
    @EntityGraph(attributePaths = "roles")
    Optional<Patient> findByUsername(String username);

    boolean existsByUsername(String username);

    boolean existsByEmail(String email);
}
