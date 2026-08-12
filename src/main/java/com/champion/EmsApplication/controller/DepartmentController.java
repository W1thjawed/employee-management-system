package com.champion.EmsApplication.controller;

import com.champion.EmsApplication.dto.request.DepartmentRequestDto;
import com.champion.EmsApplication.dto.response.DepartmentResponseDto;
import com.champion.EmsApplication.service.DepartmentService;
import com.champion.EmsApplication.until.ApiResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/departments")
@RequiredArgsConstructor
public class DepartmentController {

    private final DepartmentService departmentService;

    @PostMapping
    public ApiResponse<DepartmentResponseDto> createDepartment(
            @Valid @RequestBody DepartmentRequestDto request) {

        return new ApiResponse<>(
                true,
                "Department created successfully",
                departmentService.createDepartment(request)
        );
    }

    @GetMapping
    public ApiResponse<List<DepartmentResponseDto>>
    getAllDepartments() {

        return new ApiResponse<>(
                true,
                "Departments fetched successfully",
                departmentService.getAllDepartments()
        );
    }

    @GetMapping("/{id}")
    public ApiResponse<DepartmentResponseDto>
    getDepartmentById(@PathVariable Long id) {

        return new ApiResponse<>(
                true,
                "Department fetched successfully",
                departmentService.getDepartmentById(id)
        );
    }

    @PutMapping("/{id}")
    public ApiResponse<DepartmentResponseDto> updateDepartment(
            @PathVariable Long id,
            @Valid @RequestBody DepartmentRequestDto request) {

        return new ApiResponse<>(
                true,
                "Department updated successfully",
                departmentService.updateDepartment(id, request)
        );
    }

    @DeleteMapping("/{id}")
    public ApiResponse<String> deleteDepartment(
            @PathVariable Long id) {

        departmentService.deleteDepartment(id);

        return new ApiResponse<>(
                true,
                "Department deleted successfully",
                null
        );
    }
}