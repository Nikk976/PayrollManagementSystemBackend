package com.example.payroll.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "employees")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne
    @JoinColumn(name = "user_id", unique = true)
    private User user;

    private String firstName;
    private String lastName;
    private String phone;
    private String address;
    private String employeeCode;
    private LocalDate dateOfJoining;
    private String jobTitle;

    // ✅ Changed from String to ManyToOne mapping
    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;
}
