package com.student_management_system.StudentApp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.student_management_system.StudentApp.service.StudentService;





@Controller
public class HomeController {


     private final StudentService service;

    public HomeController(StudentService service) {
        this.service = service;
    }


    @GetMapping("/students")
    public String getAllStudents(Model model) {
        model.addAttribute("students",service.getAllStudentList());
        return "students";
    }
    


    @GetMapping("/home")
    public String hello(){
        return "home";
    }
}
