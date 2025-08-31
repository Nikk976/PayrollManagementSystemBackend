package com.example.payroll.controller;

import com.example.payroll.model.LeaveRequest;
import com.example.payroll.model.LeaveStatus;
import com.example.payroll.model.Employee;
import com.example.payroll.model.User;
import com.example.payroll.repository.LeaveRepository;
import com.example.payroll.repository.EmployeeRepository;
import com.example.payroll.repository.UserRepository;
import com.example.payroll.service.LeaveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.List;

@RestController
@RequestMapping("/api/v1/leaves")
public class LeaveController {

    @Autowired
    private LeaveService svc;
    @Autowired
    private LeaveRepository leaveRepository;
    @Autowired
    private EmployeeRepository employeeRepository;
    @Autowired
    private UserRepository userRepository;

    // === Existing endpoints ===
    @PostMapping
    public LeaveRequest request(@RequestBody LeaveRequest req) {
        return svc.requestLeave(req);
    }

    @GetMapping("/employee/{empId}")
    public List<LeaveRequest> forEmployee(@PathVariable Long empId) {
        return svc.forEmployee(empId);
    }

    @PostMapping("/{id}/status")
    public LeaveRequest updateStatus(@PathVariable Long id, @RequestParam LeaveStatus status) {
        return svc.updateStatus(id, status);
    }

    // === New endpoints for frontend ===

    // Admin: Get all leaves
    @GetMapping
    public List<LeaveRequest> getAllLeaves() {
        return leaveRepository.findAll();
    }

    // Employee: Get own leaves
    @GetMapping("/my")
    public List<LeaveRequest> getMyLeaves(Authentication auth) {
        String username = auth.getName();

        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Employee employee = employeeRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        return leaveRepository.findByEmployee(employee);
    }

    // ✅ Admin Dashboard Summary Endpoint
    @GetMapping("/summary")
    public Map<String, Object> getLeaveSummary() {
        long pendingCount = leaveRepository.countByStatus("PENDING");
        return Map.of("pendingLeaves", pendingCount);
    }
}
