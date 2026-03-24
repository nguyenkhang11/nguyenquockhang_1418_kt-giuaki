package com.example.nguyenquockhang_1418.controller;

import com.example.nguyenquockhang_1418.entity.Department;
import com.example.nguyenquockhang_1418.entity.Doctor;
import com.example.nguyenquockhang_1418.repository.DepartmentRepository;
import com.example.nguyenquockhang_1418.repository.DoctorRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/admin/doctors")
public class AdminDoctorController {

    private final DoctorRepository doctorRepository;
    private final DepartmentRepository departmentRepository;

    public AdminDoctorController(DoctorRepository doctorRepository, DepartmentRepository departmentRepository) {
        this.doctorRepository = doctorRepository;
        this.departmentRepository = departmentRepository;
    }

    @GetMapping
    public String listDoctors(Model model, @RequestParam(name = "success", required = false) String success) {
        model.addAttribute("doctors", doctorRepository.findAll(Sort.by("id")));
        model.addAttribute("successMessage", success);
        return "admin/doctor-list";
    }

    @GetMapping("/create")
    public String createDoctorForm(Model model) {
        prepareDoctorForm(model, new Doctor(), "create", null);
        return "admin/doctor-form";
    }

    @PostMapping("/create")
    public String createDoctor(@ModelAttribute("doctor") Doctor doctor,
                               @RequestParam("departmentId") Long departmentId,
                               Model model) {
        Department department = departmentRepository.findById(departmentId).orElse(null);
        if (department == null) {
            prepareDoctorForm(model, doctor, "create", "Khoa khong ton tai.");
            return "admin/doctor-form";
        }
        doctor.setDepartment(department);
        doctorRepository.save(doctor);
        return "redirect:/admin/doctors?success=Tao+bac+si+thanh+cong";
    }

    @GetMapping("/edit/{id}")
    public String editDoctorForm(@PathVariable Long id, Model model) {
        Doctor doctor = doctorRepository.findById(id).orElse(null);
        if (doctor == null) {
            return "redirect:/admin/doctors?success=Khong+tim+thay+bac+si";
        }
        prepareDoctorForm(model, doctor, "edit", null);
        return "admin/doctor-form";
    }

    @PostMapping("/edit/{id}")
    public String updateDoctor(@PathVariable Long id,
                               @ModelAttribute("doctor") Doctor inputDoctor,
                               @RequestParam("departmentId") Long departmentId,
                               Model model) {
        Doctor doctor = doctorRepository.findById(id).orElse(null);
        Department department = departmentRepository.findById(departmentId).orElse(null);
        if (doctor == null || department == null) {
            prepareDoctorForm(model, inputDoctor, "edit", "Du lieu khong hop le.");
            return "admin/doctor-form";
        }

        doctor.setName(inputDoctor.getName());
        doctor.setImage(inputDoctor.getImage());
        doctor.setSpecialty(inputDoctor.getSpecialty());
        doctor.setDepartment(department);
        doctorRepository.save(doctor);
        return "redirect:/admin/doctors?success=Cap+nhat+bac+si+thanh+cong";
    }

    @PostMapping("/delete/{id}")
    public String deleteDoctor(@PathVariable Long id) {
        if (doctorRepository.existsById(id)) {
            doctorRepository.deleteById(id);
        }
        return "redirect:/admin/doctors?success=Xoa+bac+si+thanh+cong";
    }

    private void prepareDoctorForm(Model model, Doctor doctor, String mode, String errorMessage) {
        List<Department> departments = departmentRepository.findAll(Sort.by("id"));
        model.addAttribute("doctor", doctor);
        model.addAttribute("departments", departments);
        model.addAttribute("mode", mode);
        model.addAttribute("errorMessage", errorMessage);
    }
}
