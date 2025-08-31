package com.example.payroll.controller;

import com.example.payroll.model.LeaveRequest;
import com.example.payroll.model.LeaveStatus;
import com.example.payroll.service.LeaveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/leaves")
public class LeaveController {
    @Autowired private LeaveService svc;

    @PostMapping
    public LeaveRequest request(@RequestBody LeaveRequest req) { return svc.requestLeave(req); }

    @GetMapping("/employee/{empId}")
    public List<LeaveRequest> forEmployee(@PathVariable Long empId) { return svc.forEmployee(empId); }

    @PostMapping("/{id}/status")
    public LeaveRequest updateStatus(@PathVariable Long id, @RequestParam LeaveStatus status) { return svc.updateStatus(id, status); }
}
