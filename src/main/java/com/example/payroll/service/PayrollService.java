package com.example.payroll.service;

import com.example.payroll.model.*;
import com.example.payroll.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
public class PayrollService {
    @Autowired private PayrollRunRepository runRepo;
    @Autowired private PayrollItemRepository itemRepo;
    @Autowired private EmployeeRepository empRepo;
    @Autowired private SalaryStructureRepository salaryRepo;

    public PayrollRun createRun(int year, int month) {
        PayrollRun run = PayrollRun.builder().year(year).month(month).locked(false).processedAt(null).build();
        return runRepo.save(run);
    }

    @Transactional
    public PayrollRun processRun(Long runId) {
        PayrollRun run = runRepo.findById(runId).orElseThrow(() -> new RuntimeException("Run not found"));
        if (run.isLocked()) throw new RuntimeException("Run locked");
        List<Employee> employees = empRepo.findAll();
        for (Employee e : employees) {
            // pick latest salary
            var list = salaryRepo.findByEmployeeIdOrderByEffectiveFromDesc(e.getId());
            double basic = list.isEmpty() ? 0.0 : (list.get(0).getBasicSalary()==null?0.0:list.get(0).getBasicSalary());
            double hra = list.isEmpty() ? 0.0 : (list.get(0).getHra()==null?0.0:list.get(0).getHra());
            double allowances = list.isEmpty() ? 0.0 : (list.get(0).getAllowances()==null?0.0:list.get(0).getAllowances());
            double deductions = list.isEmpty() ? 0.0 : (list.get(0).getDeductions()==null?0.0:list.get(0).getDeductions());
            double gross = basic + hra + allowances;
            double net = gross - deductions;
            PayrollItem item = PayrollItem.builder().payrollRun(run).employee(e).grossSalary(gross).totalDeductions(deductions).netSalary(net).build();
            itemRepo.save(item);
        }
        run.setProcessedAt(LocalDate.now());
        runRepo.save(run);
        return run;
    }

    public List<PayrollItem> itemsForRun(Long runId) {
        return itemRepo.findByPayrollRunId(runId);
    }
    public PayrollRun lockRun(Long runId) {
    PayrollRun run = runRepo.findById(runId).orElseThrow(() -> new RuntimeException("Run not found"));
    run.setLocked(true);
    return runRepo.save(run);
}

}
