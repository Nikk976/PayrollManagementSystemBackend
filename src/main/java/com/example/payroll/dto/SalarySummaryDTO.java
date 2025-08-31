package com.example.payroll.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SalarySummaryDTO {
    private int year;
    private int month;
    private long totalEmployees;
    private double totalBasicSalary;
    private double totalAllowances;
    private double totalDeductions;
    private double totalNetSalary;
}
