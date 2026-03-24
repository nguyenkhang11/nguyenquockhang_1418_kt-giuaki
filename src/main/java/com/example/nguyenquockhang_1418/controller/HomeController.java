package com.example.nguyenquockhang_1418.controller;

import com.example.nguyenquockhang_1418.entity.Doctor;
import com.example.nguyenquockhang_1418.repository.DoctorRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    private final DoctorRepository doctorRepository;

    public HomeController(DoctorRepository doctorRepository) {
        this.doctorRepository = doctorRepository;
    }

    @GetMapping({"", "/", "/home"})
    public String home(@RequestParam(name = "page", defaultValue = "0") int page,
                       @RequestParam(name = "keyword", defaultValue = "") String keyword,
                       Authentication authentication,
                       Model model) {
        int currentPage = Math.max(page, 0);
        String trimmedKeyword = keyword == null ? "" : keyword.trim();
        Page<Doctor> doctorPage;
        if (trimmedKeyword.isEmpty()) {
            doctorPage = doctorRepository.findAll(PageRequest.of(currentPage, 5, Sort.by("id")));
        } else {
            doctorPage = doctorRepository.findByNameContainingIgnoreCase(
                    trimmedKeyword,
                    PageRequest.of(currentPage, 5, Sort.by("id"))
            );
        }

        model.addAttribute("doctorPage", doctorPage);
        model.addAttribute("currentPage", currentPage);
        model.addAttribute("keyword", trimmedKeyword);
        model.addAttribute("isAuthenticated", authentication != null && authentication.isAuthenticated()
                && !"anonymousUser".equals(authentication.getName()));
        model.addAttribute("isPatient", authentication != null
                && authentication.getAuthorities().stream().anyMatch(a -> "ROLE_PATIENT".equals(a.getAuthority())));
        return "home";
    }

    @GetMapping("/courses")
    public String courses() {
        return "courses";
    }
}
