package com.example.payroll.service;

import com.example.payroll.model.Department;
import com.example.payroll.model.Employee;
import com.example.payroll.repository.DepartmentRepository;
import com.example.payroll.repository.EmployeeRepository;
import com.example.payroll.repository.UserRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository repository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private DepartmentRepository departmentRepository;

    // Create employee
    public Employee create(Employee e) {
        if (e.getDepartment() != null && e.getDepartment().getId() != null) {
            Department dept = departmentRepository.findById(e.getDepartment().getId())
                    .orElseThrow(() -> new RuntimeException("Department not found"));
            e.setDepartment(dept);
        }
        return repository.save(e);
    }

    // Update employee
    public Employee update(Long id, Employee updated) {
        Employee existing = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Employee not found"));

        // Update basic details
        existing.setFirstName(updated.getFirstName());
        existing.setLastName(updated.getLastName());
        existing.setPhone(updated.getPhone());
        existing.setAddress(updated.getAddress());
        existing.setEmployeeCode(updated.getEmployeeCode());
        existing.setDateOfJoining(updated.getDateOfJoining());
        existing.setJobTitle(updated.getJobTitle());

        // Update department if provided
        if (updated.getDepartment() != null && updated.getDepartment().getId() != null) {
            Department dept = departmentRepository.findById(updated.getDepartment().getId())
                    .orElseThrow(() -> new RuntimeException("Department not found"));
            existing.setDepartment(dept);
        }

        // Update linked user details if provided
        if (existing.getUser() != null && updated.getUser() != null) {
            if (updated.getUser().getUsername() != null) {
                existing.getUser().setUsername(updated.getUser().getUsername());
            }
            if (updated.getUser().getEmail() != null) {
                existing.getUser().setEmail(updated.getUser().getEmail());
            }
            if (updated.getUser().getPassword() != null && !updated.getUser().getPassword().isEmpty()) {
                existing.getUser().setPassword(updated.getUser().getPassword());
                // ⚠ Make sure to hash the password if needed
            }
            userRepository.save(existing.getUser());
        }

        return repository.save(existing);
    }

    // Find by ID
    public Optional<Employee> findById(Long id) {
        return repository.findById(id);
    }

    // Get all employees
    public List<Employee> findAll() {
        return repository.findAll();
    }

    // Delete employee
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
