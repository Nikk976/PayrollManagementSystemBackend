package com.example.payroll.controller;

import com.example.payroll.model.PayrollItem;
import com.example.payroll.model.PayrollRun;
import com.example.payroll.model.Employee;
import com.example.payroll.repository.EmployeeRepository;
import com.example.payroll.repository.PayrollItemRepository;
import com.example.payroll.service.PayrollService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/payroll")
public class PayrollController {
    @Autowired private PayrollService svc;
    @Autowired private PayrollItemRepository itemRepo;
    @Autowired private EmployeeRepository empRepo;

    @PostMapping("/runs")
    public PayrollRun createRun(@RequestParam int year, @RequestParam int month) {
        return svc.createRun(year, month);
    }

    @PostMapping("/runs/{id}/process")
    public PayrollRun process(@PathVariable Long id) {
        return svc.processRun(id);
    }

    @PostMapping("/runs/{id}/lock")
    public PayrollRun lockRun(@PathVariable Long id) {
        return svc.lockRun(id);
    }

    @GetMapping("/runs/{id}/items")
    public List<PayrollItem> items(@PathVariable Long id) {
        return svc.itemsForRun(id);
    }

    // employee self-service: get payroll item for employee for year/month
    @GetMapping("/my/{year}/{month}")
    public PayrollItem myPayroll(@RequestParam(required = false) Long empId, @PathVariable int year, @PathVariable int month) {
        List<PayrollItem> all = itemRepo.findAll();
        Optional<PayrollItem> found = all.stream()
            .filter(i -> i.getPayrollRun().getYear()==year && i.getPayrollRun().getMonth()==month && (empId==null || i.getEmployee().getId().equals(empId)))
            .findFirst();
        return found.orElseThrow(() -> new RuntimeException("Payroll item not found"));
    }
}
