package com.champion.EmsApplication.service;

import com.champion.EmsApplication.dto.request.DepartmentRequestDto;
import com.champion.EmsApplication.dto.response.DepartmentResponseDto;

import java.util.List;

public interface DepartmentService {

    DepartmentResponseDto createDepartment(
            DepartmentRequestDto request);

    List<DepartmentResponseDto> getAllDepartments();

    DepartmentResponseDto getDepartmentById(Long id);

    DepartmentResponseDto updateDepartment(
            Long id,
            DepartmentRequestDto request);

    void deleteDepartment(Long id);
}