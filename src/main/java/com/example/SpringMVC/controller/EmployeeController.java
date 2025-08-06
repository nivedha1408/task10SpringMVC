package com.example.SpringMVC.controller;

import com.example.SpringMVC.service.EmployeeService;
import com.example.SpringMVC.model.Employee;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

import java.util.List;
import java.util.Optional;

@Controller
public class EmployeeController {

    @Autowired
    private EmployeeService service;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("employee", new Employee());
        return "index";
    }

    @PostMapping("/addEmployee")
    public String saveEmployee(@ModelAttribute Employee employee) {
        service.save(employee);
        return "redirect:/displayAll";
    }

    @GetMapping("/displayAll")
    public String displayAll(Model model) {
        List<Employee> employees = service.getAll();
        model.addAttribute("employees", employees);
        return "displayAll";
    }

    @GetMapping("/displayAll/{id}")
    public String getById(@PathVariable String id, Model model) {
        Optional<Employee> emp = service.getById(id);
        emp.ifPresent(e -> model.addAttribute("employee", e));
        return "displayOne";
    }
}
