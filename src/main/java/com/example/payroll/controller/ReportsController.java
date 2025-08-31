package com.example.payroll.controller;

import com.example.payroll.model.PayrollItem;
import com.example.payroll.repository.PayrollItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/v1/reports")
public class ReportsController {
    @Autowired private PayrollItemRepository itemRepo;

    @GetMapping("/payroll-summary")
    public Map<String, Object> payrollSummary(@RequestParam int year, @RequestParam int month) {
        List<PayrollItem> items = itemRepo.findAll();
        double totalGross = items.stream().filter(i -> i.getPayrollRun().getYear()==year && i.getPayrollRun().getMonth()==month).mapToDouble(i->i.getGrossSalary()).sum();
        double totalNet = items.stream().filter(i -> i.getPayrollRun().getYear()==year && i.getPayrollRun().getMonth()==month).mapToDouble(i->i.getNetSalary()).sum();
        Map<String,Object> m = new HashMap<>(); m.put("year", year); m.put("month", month); m.put("totalGross", totalGross); m.put("totalNet", totalNet);
        return m;
    }

    @GetMapping("/department-cost")
    public List<Map<String,Object>> departmentCost(@RequestParam int year, @RequestParam int month) {
        List<PayrollItem> items = itemRepo.findAll();
        Map<String, Double> byDept = new HashMap<>();
        for (PayrollItem pi : items) {
            if (pi.getPayrollRun().getYear()!=year || pi.getPayrollRun().getMonth()!=month) continue;
            String dept = pi.getEmployee()!=null ? pi.getEmployee().getDepartment() : "Unknown";
            byDept.put(dept, byDept.getOrDefault(dept, 0.0) + (pi.getNetSalary()==null?0.0:pi.getNetSalary()));
        }
        return byDept.entrySet().stream().map(e->{
            Map<String,Object> m=new HashMap(); m.put("department", e.getKey()); m.put("cost", e.getValue()); return m;
        }).collect(Collectors.toList());
    }
}
