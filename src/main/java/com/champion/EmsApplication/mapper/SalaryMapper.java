package com.champion.EmsApplication.mapper;

import com.champion.EmsApplication.dto.response.SalaryResponseDto;
import com.champion.EmsApplication.entity.Salary;
import org.springframework.stereotype.Component;

@Component
public class SalaryMapper {

    public SalaryResponseDto toResponseDto(Salary salary) {

        SalaryResponseDto dto =
                new SalaryResponseDto();

        dto.setId(salary.getId());

        dto.setEmployeeId(
                salary.getEmployee().getId()
        );

        dto.setEmployeeName(
                salary.getEmployee().getName()
        );

        dto.setMonth(
                salary.getMonth()
        );

        dto.setBasicSalary(
                salary.getBasicSalary()
        );

        dto.setAllowance(
                salary.getAllowance()
        );

        dto.setDeduction(
                salary.getDeduction()
        );

        dto.setNetSalary(
                salary.getNetSalary()
        );

        dto.setStatus(
                salary.getStatus()
        );

        return dto;
    }
}