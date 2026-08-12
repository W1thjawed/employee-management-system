package com.champion.EmsApplication.service;

import com.champion.EmsApplication.dto.request.SalaryRequestDto;
import com.champion.EmsApplication.dto.response.SalaryResponseDto;
import com.champion.EmsApplication.entity.SalaryStatus;

import java.util.List;

public interface SalaryService {

    SalaryResponseDto createSalary(
            SalaryRequestDto request
    );

    List<SalaryResponseDto> getAllSalaries();

    SalaryResponseDto getSalaryById(
            Long id
    );

    List<SalaryResponseDto> getEmployeeSalaries(
            Long employeeId
    );

    SalaryResponseDto updateSalaryStatus(
            Long id,
            SalaryStatus status
    );
}