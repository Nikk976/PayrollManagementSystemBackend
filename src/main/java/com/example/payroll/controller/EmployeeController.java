package com.example.payroll.controller;

import com.example.payroll.model.Employee;
import com.example.payroll.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService svc;

    // Get all employees
    @GetMapping
    public List<Employee> all() {
        return svc.findAll();
    }

    // Get employee by ID
    @GetMapping("/{id}")
    public Employee get(@PathVariable Long id) {
        return svc.findById(id)
                  .orElseThrow(() -> new RuntimeException("Not found"));
    }

    // Create new employee
    @PostMapping
    public Employee create(@RequestBody Employee e) {
        return svc.create(e);
    }

    // Update employee
    @PutMapping("/{id}")
    public Employee update(@PathVariable Long id, @RequestBody Employee e) {
        return svc.update(id, e);
    }

    // Delete employee
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        svc.delete(id);
    }

    // Admin Dashboard Summary Endpoint
    @GetMapping("/summary")
    public Map<String, Long> employeeSummary() {
        long count = svc.findAll().size(); // Could also use repository.count()
        return Map.of("totalEmployees", count);
    }
}
