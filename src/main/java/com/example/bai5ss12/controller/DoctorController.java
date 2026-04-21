package com.example.bai5ss12.controller;

import com.example.bai5ss12.models.Doctor;
import com.example.bai5ss12.services.DoctorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/doctors")
public class DoctorController {

    private final DoctorService service;

    public DoctorController(DoctorService service) {
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("doctors", service.findAll());
        return "list";
    }

    @GetMapping("/add")
    public String addForm(Model model) {
        model.addAttribute("doctor", new Doctor());
        return "form";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Doctor doctor) {
        service.add(doctor);
        return "redirect:/doctors";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable String id, Model model) {
        model.addAttribute("doctor", service.findById(id));
        return "form";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute Doctor doctor) {
        service.update(doctor);
        return "redirect:/doctors";
    }

    @GetMapping("/search")
    public String search(@RequestParam String phone, Model model) {
        model.addAttribute("doctor", service.findByPhone(phone));
        return "result";
    }
}
