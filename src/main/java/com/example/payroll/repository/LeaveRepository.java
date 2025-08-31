package com.example.payroll.repository;

import com.example.payroll.model.Employee;
import com.example.payroll.model.LeaveRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LeaveRepository extends JpaRepository<LeaveRequest, Long> {
    List<LeaveRequest> findByEmployeeId(Long employeeId);
    List<LeaveRequest> findByEmployee(Employee employee);

    // ✅ Add this for the dashboard summary
    long countByStatus(String status);
}
