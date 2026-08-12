package com.champion.EmsApplication.service.impl;

import com.champion.EmsApplication.dto.request.EmployeeRequestDto;
import com.champion.EmsApplication.dto.response.EmployeeResponseDto;
import com.champion.EmsApplication.entity.Employee;
import com.champion.EmsApplication.exception.ResourceNotFoundException;
import com.champion.EmsApplication.mapper.EmployeeMapper;
import com.champion.EmsApplication.repository.EmployeeRepository;
import com.champion.EmsApplication.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.champion.EmsApplication.entity.Department;
import com.champion.EmsApplication.repository.DepartmentRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final DepartmentRepository departmentRepository;
    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;

    public EmployeeServiceImpl(EmployeeRepository employeeRepository ,
                               EmployeeMapper employeeMapper ,
                               DepartmentRepository departmentRepository){

        this.departmentRepository = departmentRepository;

        this.employeeRepository = employeeRepository;
        this.employeeMapper = employeeMapper;

    }

    @Override
    public EmployeeResponseDto saveEmployee(EmployeeRequestDto employeeRequestDto) {

        Employee employee = employeeMapper.toEntity(employeeRequestDto);

        Department department =
                departmentRepository.findById(
                        employeeRequestDto.getDepartmentId()
                ).orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Department Not Found with id: "
                                        + employeeRequestDto.getDepartmentId()
                        )
                );

        employee.setDepartment(department);

        Employee savedEmployee = employeeRepository.save(employee);

        return employeeMapper.toResponseDto(savedEmployee);

    }

    @Override
    public List<EmployeeResponseDto> getAllEmployees() {

        return employeeRepository.findAll()
                .stream()
                .map(employeeMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public EmployeeResponseDto getEmployeeById(Long id) {

        Employee emp= employeeRepository.findById(id).orElseThrow(
                                     () -> new ResourceNotFoundException
                                             ("Employee Not Found with id: "+id));


            return employeeMapper.toResponseDto(emp);
    }

    @Override
    public EmployeeResponseDto updateEmployee(Long id, EmployeeRequestDto employeeRequestDto) {
        Employee employee = employeeRepository.findById(id).orElseThrow(
                                                    () -> new ResourceNotFoundException
                                                            ("Employee Not Found with id :"+id)
                                                                       );


        employee.setName(employeeRequestDto.getName());
        employee.setEmail(employeeRequestDto.getEmail());
        employee.setPhone(employeeRequestDto.getPhone());
        employee.setDateOfBirth(employeeRequestDto.getDateOfBirth());
        employee.setGender(employeeRequestDto.getGender());
        Department department =
                departmentRepository.findById(
                        employeeRequestDto.getDepartmentId()
                ).orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Department Not Found with id: "
                                        + employeeRequestDto.getDepartmentId()
                        )
                );

        employee.setDepartment(department);
        employee.setJobTitle(employeeRequestDto.getJobTitle());
        employee.setSalary(employeeRequestDto.getSalary());
        employee.setJoiningDate(employeeRequestDto.getJoiningDate());
        employee.setStatus(employeeRequestDto.getStatus());

        Employee savedEmployee = employeeRepository.save(employee);

        return employeeMapper.toResponseDto(savedEmployee);

    }

    @Override
    public void deleteEmployee(Long id) {

        Employee emp= employeeRepository.findById(id).orElseThrow(
                () -> new ResourceNotFoundException
                        ("Employee Not Found with id: "+id));

             employeeRepository.delete(emp);
    }
}
