package com.champion.EmsApplication.controller;

import com.champion.EmsApplication.dto.request.SalaryRequestDto;
import com.champion.EmsApplication.dto.response.SalaryResponseDto;
import com.champion.EmsApplication.entity.SalaryStatus;
import com.champion.EmsApplication.service.SalaryService;
import com.champion.EmsApplication.until.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/salaries")
public class SalaryController {

    private final SalaryService salaryService;

    public SalaryController(
            SalaryService salaryService) {

        this.salaryService = salaryService;
    }

    @PostMapping
    public ApiResponse<SalaryResponseDto> createSalary(
            @Valid @RequestBody SalaryRequestDto request) {

        return new ApiResponse<>(
                true,
                "Salary created successfully",
                salaryService.createSalary(request)
        );
    }

    @GetMapping
    public ApiResponse<List<SalaryResponseDto>>
    getAllSalaries() {

        return new ApiResponse<>(
                true,
                "Salaries fetched successfully",
                salaryService.getAllSalaries()
        );
    }

    @GetMapping("/{id}")
    public ApiResponse<SalaryResponseDto>
    getSalaryById(
            @PathVariable Long id) {

        return new ApiResponse<>(
                true,
                "Salary fetched successfully",
                salaryService.getSalaryById(id)
        );
    }

    @GetMapping("/employee/{employeeId}")
    public ApiResponse<List<SalaryResponseDto>>
    getEmployeeSalaries(
            @PathVariable Long employeeId) {

        return new ApiResponse<>(
                true,
                "Employee salaries fetched successfully",
                salaryService.getEmployeeSalaries(
                        employeeId
                )
        );
    }

    @PutMapping("/{id}/status")
    public ApiResponse<SalaryResponseDto>
    updateSalaryStatus(
            @PathVariable Long id,
            @RequestParam SalaryStatus status) {

        return new ApiResponse<>(
                true,
                "Salary status updated successfully",
                salaryService.updateSalaryStatus(
                        id,
                        status
                )
        );
    }
}
