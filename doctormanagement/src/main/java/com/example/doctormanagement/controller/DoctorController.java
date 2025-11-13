package com.example.doctormanagement.controller;

import com.example.doctormanagement.model.Doctor;
import com.example.doctormanagement.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/doctors")
public class DoctorController {

    @Autowired
    private DoctorService doctorService;

    @GetMapping
    public String listDoctors(Model model) {
        model.addAttribute("doctors", doctorService.getAllDoctors());
        return "doctor-list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("doctor", new Doctor());
        return "doctor-form";
    }

    @PostMapping("/add")
    public String addDoctor(@ModelAttribute Doctor doctor, Model model) {
        try {
            doctorService.addDoctor(doctor);
            return "redirect:/doctors";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "doctor-form";
        }
    }

    @GetMapping("/edit/{code}")
    public String showEditForm(@PathVariable String code, Model model) throws Exception {
        Doctor doctor = doctorService.getAllDoctors().stream()
                .filter(d -> d.getCode().equals(code))
                .findFirst()
                .orElseThrow(() -> new Exception("Doctor code doesn’t exist"));
        model.addAttribute("doctor", doctor);
        return "doctor-form";
    }

    @PostMapping("/edit")
    public String editDoctor(@ModelAttribute Doctor doctor, Model model) {
        try {
            doctorService.updateDoctor(doctor);
            return "redirect:/doctors";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "doctor-form";
        }
    }

    @GetMapping("/delete/{code}")
    public String deleteDoctor(@PathVariable String code, Model model) {
        try {
            doctorService.deleteDoctor(code);
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }
        return "redirect:/doctors";
    }

    @GetMapping("/search")
    public String searchDoctor(@RequestParam String keyword, Model model) {
        model.addAttribute("doctors", doctorService.searchDoctor(keyword));
        return "doctor-list";
    }
}
