package com.example.payroll.controller;

import com.example.payroll.model.Employee;
import com.example.payroll.model.PayrollItem;
import com.example.payroll.model.PayrollRun;
import com.example.payroll.model.User;
import com.example.payroll.repository.EmployeeRepository;
import com.example.payroll.repository.PayrollItemRepository;
import com.example.payroll.repository.PayrollRunRepository;
import com.example.payroll.repository.UserRepository;
import com.example.payroll.service.PayrollService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.List;

@RestController
@RequestMapping("/api/v1/payroll")
public class PayrollController {

    @Autowired
    private PayrollService svc;
    @Autowired
    private PayrollRunRepository runRepo;
    @Autowired
    private PayrollItemRepository itemRepo;
    @Autowired
    private EmployeeRepository employeeRepository;
    @Autowired
    private UserRepository userRepository;

    // === ADMIN ENDPOINTS ===
    @PostMapping("/runs")
    public PayrollRun createRun(@RequestParam int year, @RequestParam int month) {
        return svc.createRun(year, month);
    }

    @PostMapping("/runs/{id}/process")
    public PayrollRun process(@PathVariable Long id) {
        return svc.processRun(id);
    }

    @PostMapping("/runs/{id}/lock")
    public PayrollRun lock(@PathVariable Long id) {
        return svc.lockRun(id);
    }

    @GetMapping("/runs/{id}/items")
    public List<PayrollItem> items(@PathVariable Long id) {
        return svc.itemsForRun(id);
    }

    // === EMPLOYEE SELF-SERVICE ===
    @GetMapping("/my/{year}/{month}")
    public PayrollItem myPayroll(@PathVariable int year,
                                 @PathVariable int month,
                                 Authentication authentication) {

        String username = authentication.getName();

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Employee employee = employeeRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Employee profile not found"));

        return itemRepo.findAll().stream()
                .filter(i -> i.getPayrollRun().getYear() == year
                        && i.getPayrollRun().getMonth() == month
                        && i.getEmployee().getId().equals(employee.getId()))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Payroll item not found"));
    }

    @GetMapping("/payroll-runs")
    public List<PayrollRun> getAllPayrollRuns() {
        return runRepo.findAll();
    }

    // === ADMIN DASHBOARD SUMMARY ===
    @GetMapping("/payroll-runs/summary")
    public Map<String, Object> getPayrollRunSummary() {
        long count = runRepo.count();
        return Map.of("totalPayrollRuns", count);
    }
}
