package com.example.payroll.controller;

import com.example.payroll.model.SalaryStructure;
import com.example.payroll.repository.SalaryStructureRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/salaries")
public class SalaryController {
    @Autowired private SalaryStructureRepository repo;

    @PostMapping
    public SalaryStructure create(@RequestBody SalaryStructure s) { return repo.save(s); }

    @GetMapping("/employee/{empId}")
    public List<SalaryStructure> forEmployee(@PathVariable Long empId) { return repo.findByEmployeeIdOrderByEffectiveFromDesc(empId); }
}
