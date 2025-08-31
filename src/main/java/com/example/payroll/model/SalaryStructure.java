package com.example.payroll.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "salary_structures")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class SalaryStructure {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Employee employee;

    private Double basicSalary;
    private Double hra;
    private Double allowances;
    private Double deductions;

    private LocalDate effectiveFrom;
    private LocalDate effectiveTo;
}
