package com.example.payroll.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "leaves")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class LeaveRequest {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private Employee employee;

    private LocalDate fromDate;
    private LocalDate toDate;

    private String type; // e.g. ANNUAL, SICK
    private String reason;

    @Enumerated(EnumType.STRING)
    private LeaveStatus status;
}
