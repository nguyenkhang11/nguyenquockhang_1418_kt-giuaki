package com.example.nguyenquockhang_1418.controller;

import com.example.nguyenquockhang_1418.entity.Appointment;
import com.example.nguyenquockhang_1418.entity.Doctor;
import com.example.nguyenquockhang_1418.entity.Patient;
import com.example.nguyenquockhang_1418.repository.AppointmentRepository;
import com.example.nguyenquockhang_1418.repository.DoctorRepository;
import com.example.nguyenquockhang_1418.repository.PatientRepository;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDate;
import java.util.List;

@Controller
public class AppointmentController {

    private final DoctorRepository doctorRepository;
    private final PatientRepository patientRepository;
    private final AppointmentRepository appointmentRepository;

    public AppointmentController(DoctorRepository doctorRepository,
                                 PatientRepository patientRepository,
                                 AppointmentRepository appointmentRepository) {
        this.doctorRepository = doctorRepository;
        this.patientRepository = patientRepository;
        this.appointmentRepository = appointmentRepository;
    }

    @GetMapping("/enroll/new")
    public String appointmentForm(@RequestParam("doctorId") Long doctorId, Model model) {
        Doctor doctor = doctorRepository.findById(doctorId).orElse(null);
        if (doctor == null) {
            return "redirect:/home";
        }
        model.addAttribute("doctor", doctor);
        model.addAttribute("minDate", LocalDate.now().toString());
        return "appointment-form";
    }

    @PostMapping("/enroll/new")
    public String createAppointment(@RequestParam("doctorId") Long doctorId,
                                    @RequestParam("appointmentDate") String appointmentDate,
                                    Authentication authentication,
                                    Model model) {
        Doctor doctor = doctorRepository.findById(doctorId).orElse(null);
        Patient patient = patientRepository.findByUsername(authentication.getName()).orElse(null);
        if (doctor == null || patient == null) {
            return "redirect:/home";
        }

        LocalDate date;
        try {
            date = LocalDate.parse(appointmentDate);
        } catch (Exception ex) {
            model.addAttribute("doctor", doctor);
            model.addAttribute("minDate", LocalDate.now().toString());
            model.addAttribute("errorMessage", "Ngay kham khong hop le.");
            return "appointment-form";
        }

        if (date.isBefore(LocalDate.now())) {
            model.addAttribute("doctor", doctor);
            model.addAttribute("minDate", LocalDate.now().toString());
            model.addAttribute("errorMessage", "Ngay kham phai tu hom nay tro di.");
            return "appointment-form";
        }

        Appointment appointment = new Appointment();
        appointment.setDoctor(doctor);
        appointment.setPatient(patient);
        appointment.setAppointmentDate(date);
        appointmentRepository.save(appointment);
        return "redirect:/my-appointments";
    }

    @GetMapping("/my-appointments")
    public String myAppointments(Authentication authentication, Model model) {
        List<Appointment> appointments = appointmentRepository
                .findByPatientUsernameOrderByAppointmentDateDesc(authentication.getName());
        model.addAttribute("appointments", appointments);
        return "my-appointments";
    }
}
