package com.example.payroll.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "payroll_items")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PayrollItem {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name="employee_id")
    private PayrollRun payrollRun;

    @ManyToOne
    @JoinColumn(name="payroll_run_id")
    private Employee employee;

    private Double grossSalary;
    private Double totalDeductions;
    private Double netSalary;
}
