package com.champion.EmsApplication.controller;


import com.champion.EmsApplication.dto.request.EmployeeRequestDto;
import com.champion.EmsApplication.dto.response.EmployeeResponseDto;
import com.champion.EmsApplication.entity.Employee;
import com.champion.EmsApplication.service.EmployeeService;
import com.champion.EmsApplication.until.ApiResponse;
import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService){
        this.employeeService = employeeService;
    }

    @PostMapping
    public ApiResponse<EmployeeResponseDto> saveEmployee(
                                            @Valid @RequestBody EmployeeRequestDto employeeRequestDto
                                                        ){

        EmployeeResponseDto employee = employeeService.saveEmployee(employeeRequestDto);

        return new ApiResponse<>(
                         true,
                        "Employee Successfully Created ",
                          employee
                                 );
    }

    @GetMapping
    public ApiResponse<List<EmployeeResponseDto>> getAllEmployees(){
       return new ApiResponse<>(
                true,
                "Employee fetched successfully",
                employeeService.getAllEmployees()
                                 );
    }

    @GetMapping("/{id}")
    public ApiResponse<EmployeeResponseDto> getEmployeeById(@PathVariable Long id){

        return new ApiResponse<>(
                        true,
                        "Employee fetched successfully",
                        employeeService.getEmployeeById(id)
                              );
    }

    @PutMapping("/{id}")
    public ApiResponse<EmployeeResponseDto> updateEmployee(@PathVariable Long id ,
                                @Valid   @RequestBody EmployeeRequestDto employeeRequestDto){

        return new ApiResponse<>(
                true,
                "Employee updated successfully",
                employeeService.updateEmployee(id , employeeRequestDto)
                               );
    }

    @DeleteMapping("/{id}")
        public ApiResponse<String> deleteEmployee(@PathVariable Long id){
        employeeService.deleteEmployee(id);
        return new ApiResponse<>(
                true,
                "Employee deleted successfully",
                null
        );

        }

}
