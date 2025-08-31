package com.example.payroll.service;

import com.example.payroll.model.Department;
import com.example.payroll.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DepartmentService {
    @Autowired private DepartmentRepository repo;

    public Department create(Department d) { return repo.save(d); }
    public Department update(Long id, Department updated) {
        Department existing = repo.findById(id).orElseThrow(() -> new RuntimeException("Department not found"));
        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        return repo.save(existing);
    }
    public List<Department> findAll() { return repo.findAll(); }
    public Department findById(Long id) { return repo.findById(id).orElseThrow(() -> new RuntimeException("Not found")); }
    public void delete(Long id) { repo.deleteById(id); }
}
