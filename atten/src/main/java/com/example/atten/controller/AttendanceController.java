package com.example.atten.controller;

import com.example.atten.dto.AttendanceRequest;
import com.example.atten.service.AttendanceService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AttendanceController {
    private final AttendanceService service;

    public AttendanceController(AttendanceService service) {
        this.service = service;
    }

    @GetMapping("/attendance")
    public String page(Model model){
        model.addAttribute("form",new AttendanceRequest());
        model.addAttribute("list",service.todayList());
        return "attendance";
    }

    @PostMapping("/attendance")
    public String attend(@Valid @ModelAttribute("form") AttendanceRequest form,
                         BindingResult result,
                         Model model){
        boolean success=service.attend(form.getName());
        if(!success){
            result.reject("duplicate","이미 오늘 출석했습니다.");
            return "attendance";
        }
        return "redirect:/attendance";
    }
}
