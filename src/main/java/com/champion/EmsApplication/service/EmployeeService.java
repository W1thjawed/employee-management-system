package com.champion.EmsApplication.service;


import com.champion.EmsApplication.dto.request.EmployeeRequestDto;
import com.champion.EmsApplication.dto.response.EmployeeResponseDto;
import com.champion.EmsApplication.entity.Employee;

import java.util.List;

public interface EmployeeService {

    EmployeeResponseDto saveEmployee(EmployeeRequestDto employeeRequestDto);

    List<EmployeeResponseDto> getAllEmployees();

    EmployeeResponseDto getEmployeeById(Long id);

    EmployeeResponseDto updateEmployee(Long id , EmployeeRequestDto employeeRequestDto);

    void deleteEmployee(Long id);


}
