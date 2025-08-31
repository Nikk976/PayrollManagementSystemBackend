package com.example.payroll.service;

import com.example.payroll.model.Employee;
import com.example.payroll.repository.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {
    @Autowired private EmployeeRepository repository;

    public Employee create(Employee e) { return repository.save(e); }
    public Employee update(Long id, Employee updated) {
    Employee existing = repository.findById(id)
        .orElseThrow(() -> new RuntimeException("Employee not found"));

    existing.setFirstName(updated.getFirstName());
    existing.setLastName(updated.getLastName());
    existing.setPhone(updated.getPhone());
    existing.setAddress(updated.getAddress());
    existing.setEmployeeCode(updated.getEmployeeCode());
    existing.setDateOfJoining(updated.getDateOfJoining());
    existing.setJobTitle(updated.getJobTitle());
    existing.setDepartment(updated.getDepartment());

    return repository.save(existing);
}
    public Optional<Employee> findById(Long id) { return repository.findById(id); }
    public List<Employee> findAll() { return repository.findAll(); }
    public void delete(Long id) { repository.deleteById(id); }
}
