package com.example.nguyenquockhang_1418.repository;

import com.example.nguyenquockhang_1418.entity.Doctor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {

    @EntityGraph(attributePaths = "department")
    Page<Doctor> findAll(Pageable pageable);

    @EntityGraph(attributePaths = "department")
    Page<Doctor> findByNameContainingIgnoreCase(String name, Pageable pageable);
}
