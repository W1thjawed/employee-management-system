package com.champion.EmsApplication.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Employees")
@Data
@Entity
@Getter
@Setter
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false, unique = true, length = 10)
    private String phone;

    private LocalDate dateOfBirth;

    private String gender;

    @ManyToOne
    @JoinColumn(name = "department_id")
    private Department department;

    private String jobTitle;

    private double salary;

    private LocalDate joiningDate;

    private String status;
}