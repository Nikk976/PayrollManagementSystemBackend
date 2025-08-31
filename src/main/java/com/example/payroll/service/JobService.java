package com.example.payroll.service;

import com.example.payroll.model.Job;
import com.example.payroll.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class JobService {
    @Autowired private JobRepository repo;

    public Job create(Job j) { return repo.save(j); }
    public Job update(Long id, Job updated) {
        Job existing = repo.findById(id).orElseThrow(() -> new RuntimeException("Job not found"));
        existing.setTitle(updated.getTitle());
        existing.setDescription(updated.getDescription());
        return repo.save(existing);
    }
    public List<Job> findAll() { return repo.findAll(); }
    public Optional<Job> findById(Long id) { return repo.findById(id); }
    public void delete(Long id) { repo.deleteById(id); }
}
