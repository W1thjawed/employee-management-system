package com.champion.EmsApplication.dto.request;


import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class EmployeeRequestDto {

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Phone is required")
    @Pattern(
            regexp = "^[0-9]{10}$",
            message = "Phone must contain exactly 10 digits"
    )
    private String phone;

    @NotNull(message = "Date-of-Birth is Required")
    private LocalDate dateOfBirth;

    @NotBlank(message = "Gender is Required")
    private String gender;

    @NotNull(message = "Department ID is required")
    private Long departmentId;

    @NotBlank(message = "JobTitle is Required")
    private String jobTitle;

    @NotNull(message = "Salary is required")
    @Positive(message = "Salary must be greater than zero")
    private Double salary;

    @NotNull(message = "joining Date is required")
    private LocalDate joiningDate;

    @NotNull(message = "Status is Required")
    private String status;
}

