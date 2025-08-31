package com.example.payroll.controller;

import com.example.payroll.model.Department;
import com.example.payroll.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/departments")
public class DepartmentController {
    @Autowired private DepartmentService svc;

    @GetMapping
    public List<Department> all() { return svc.findAll(); }

    @GetMapping("/{id}")
    public Department get(@PathVariable Long id) { return svc.findById(id); }

    @PostMapping
    public Department create(@RequestBody Department d) { return svc.create(d); }

    @PutMapping("/{id}")
    public Department update(@PathVariable Long id, @RequestBody Department d) { return svc.update(id, d); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { svc.delete(id); }
}
