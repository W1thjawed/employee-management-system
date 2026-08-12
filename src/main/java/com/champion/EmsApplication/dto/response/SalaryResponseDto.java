package com.champion.EmsApplication.dto.response;

import com.champion.EmsApplication.entity.SalaryStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SalaryResponseDto {

    private Long id;

    private Long employeeId;

    private String employeeName;

    private String month;

    private Double basicSalary;

    private Double allowance;

    private Double deduction;

    private Double netSalary;

    private SalaryStatus status;
}