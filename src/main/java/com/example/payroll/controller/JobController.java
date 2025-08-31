package com.example.payroll.controller;

import com.example.payroll.model.Job;
import com.example.payroll.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/jobs")
public class JobController {
    @Autowired private JobService svc;

    @GetMapping
    public List<Job> all() { return svc.findAll(); }

    @GetMapping("/{id}")
    public Job get(@PathVariable Long id) { return svc.findById(id).orElseThrow(() -> new RuntimeException("Not found")); }

    @PostMapping
    public Job create(@RequestBody Job j) { return svc.create(j); }

    @PutMapping("/{id}")
    public Job update(@PathVariable Long id, @RequestBody Job j) { return svc.update(id, j); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { svc.delete(id); }
}
