package com.example.payroll.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "payroll_runs")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PayrollRun {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int year;
    private int month;
    private LocalDate processedAt;
    private boolean locked;

    @OneToMany(mappedBy = "payrollRun", cascade = CascadeType.ALL)
    private List<PayrollItem> items;
}
