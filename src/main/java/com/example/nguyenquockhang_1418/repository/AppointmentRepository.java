package com.example.nguyenquockhang_1418.repository;

import com.example.nguyenquockhang_1418.entity.Appointment;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    @EntityGraph(attributePaths = {"doctor", "doctor.department"})
    List<Appointment> findByPatientUsernameOrderByAppointmentDateDesc(String username);
}
