package com.example.payroll.service;

import com.example.payroll.model.LeaveRequest;
import com.example.payroll.model.LeaveStatus;
import com.example.payroll.repository.LeaveRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LeaveService {
    @Autowired private LeaveRepository repo;

    public LeaveRequest requestLeave(LeaveRequest req) {
        req.setStatus(LeaveStatus.PENDING);
        return repo.save(req);
    }

    public List<LeaveRequest> forEmployee(Long empId) { return repo.findByEmployeeId(empId); }

    public Optional<LeaveRequest> find(Long id) { return repo.findById(id); }

    public LeaveRequest updateStatus(Long id, LeaveStatus status) {
        var lr = repo.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
        lr.setStatus(status);
        return repo.save(lr);
    }
}
