package com.example.nguyenquockhang_1418.controller;

import com.example.nguyenquockhang_1418.entity.Patient;
import com.example.nguyenquockhang_1418.entity.Role;
import com.example.nguyenquockhang_1418.repository.PatientRepository;
import com.example.nguyenquockhang_1418.repository.RoleRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/register")
public class PatientRegistrationController {

    private final PatientRepository patientRepository;
    private final RoleRepository roleRepository;

    public PatientRegistrationController(PatientRepository patientRepository, RoleRepository roleRepository) {
        this.patientRepository = patientRepository;
        this.roleRepository = roleRepository;
    }

    @GetMapping
    public String registerForm(Model model) {
        model.addAttribute("patient", new Patient());
        return "register";
    }

    @PostMapping
    public String register(@ModelAttribute("patient") Patient patient, Model model) {
        if (isBlank(patient.getUsername()) || isBlank(patient.getPassword()) || isBlank(patient.getEmail())) {
            model.addAttribute("errorMessage", "Vui long nhap day du thong tin.");
            return "register";
        }

        if (patientRepository.existsByUsername(patient.getUsername())) {
            model.addAttribute("errorMessage", "Username da ton tai.");
            return "register";
        }

        if (patientRepository.existsByEmail(patient.getEmail())) {
            model.addAttribute("errorMessage", "Email da ton tai.");
            return "register";
        }

        Role patientRole = roleRepository.findByName("PATIENT").orElseGet(() -> {
            Role role = new Role();
            role.setName("PATIENT");
            return roleRepository.save(role);
        });

        patient.getRoles().clear();
        patient.getRoles().add(patientRole);
        patientRepository.save(patient);
        model.addAttribute("successMessage", "Dang ky thanh cong. Quyen mac dinh: PATIENT.");
        model.addAttribute("patient", new Patient());
        return "register";
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
