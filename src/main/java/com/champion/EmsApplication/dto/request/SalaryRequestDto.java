package com.champion.EmsApplication.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SalaryRequestDto {

    @NotNull(message = "Employee ID is required")
    private Long employeeId;

    @NotBlank(message = "Month is required")
    private String month;

    @NotNull(message = "Basic salary is required")
    @PositiveOrZero(message = "Basic salary cannot be negative")
    private Double basicSalary;

    @NotNull(message = "Allowance is required")
    @PositiveOrZero(message = "Allowance cannot be negative")
    private Double allowance;

    @NotNull(message = "Deduction is required")
    @PositiveOrZero(message = "Deduction cannot be negative")
    private Double deduction;
}
