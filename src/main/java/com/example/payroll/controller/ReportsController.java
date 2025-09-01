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

    @Autowired
    private PayrollItemRepository itemRepo;

    @GetMapping("/payroll-summary")
    public Map<String, Object> payrollSummary(@RequestParam int year, @RequestParam int month) {
        List<PayrollItem> items = itemRepo.findAll();
        double totalGross = items.stream()
                .filter(i -> i.getPayrollRun().getYear() == year && i.getPayrollRun().getMonth() == month)
                .mapToDouble(i -> Optional.ofNullable(i.getGrossSalary()).orElse(0.0))
                .sum();
        double totalNet = items.stream()
                .filter(i -> i.getPayrollRun().getYear() == year && i.getPayrollRun().getMonth() == month)
                .mapToDouble(i -> Optional.ofNullable(i.getNetSalary()).orElse(0.0))
                .sum();
        Map<String, Object> m = new HashMap<>();
        m.put("year", year);
        m.put("month", month);
        m.put("totalGross", totalGross);
        m.put("totalNet", totalNet);
        return m;
    }

    @GetMapping("/department-cost")
    public List<Map<String, Object>> departmentCost(@RequestParam int year, @RequestParam int month) {
        List<PayrollItem> items = itemRepo.findAll();
        Map<String, Double> byDept = new HashMap<>();
        for (PayrollItem pi : items) {
            if (pi.getPayrollRun().getYear() != year || pi.getPayrollRun().getMonth() != month) continue;
            String dept = (pi.getEmployee() != null && pi.getEmployee().getDepartment() != null)
                    ? pi.getEmployee().getDepartment().getName()
                    : "Unknown";
            byDept.put(dept, byDept.getOrDefault(dept, 0.0) +
                    (pi.getNetSalary() == null ? 0.0 : pi.getNetSalary()));
        }
        return byDept.entrySet().stream().map(e -> {
            Map<String, Object> m = new HashMap<>();
            m.put("department", e.getKey());
            m.put("cost", e.getValue());
            return m;
        }).collect(Collectors.toList());
    }

    // ✅ New endpoint for full salary summary across all runs (safe version)
    @GetMapping("/salary-summary")
    public List<Map<String, Object>> salarySummary() {
        List<PayrollItem> items = itemRepo.findAll();

        // Group items by payroll run
        Map<Long, List<PayrollItem>> grouped = items.stream()
                .collect(Collectors.groupingBy(i -> i.getPayrollRun().getId()));

        List<Map<String, Object>> result = new ArrayList<>();
        for (Map.Entry<Long, List<PayrollItem>> entry : grouped.entrySet()) {
            List<PayrollItem> runItems = entry.getValue();
            if (runItems.isEmpty()) continue;

            Map<String, Object> map = new HashMap<>();
            map.put("year", runItems.get(0).getPayrollRun().getYear());
            map.put("month", runItems.get(0).getPayrollRun().getMonth());
            map.put("totalEmployees", runItems.size());
            map.put("totalGross", runItems.stream()
                    .mapToDouble(i -> Optional.ofNullable(i.getGrossSalary()).orElse(0.0))
                    .sum());
            map.put("totalNet", runItems.stream()
                    .mapToDouble(i -> Optional.ofNullable(i.getNetSalary()).orElse(0.0))
                    .sum());

            result.add(map);
        }
        return result;
    }
}
