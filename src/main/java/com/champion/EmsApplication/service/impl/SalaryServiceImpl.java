package com.champion.EmsApplication.service.impl;

import com.champion.EmsApplication.dto.request.SalaryRequestDto;
import com.champion.EmsApplication.dto.response.SalaryResponseDto;
import com.champion.EmsApplication.entity.Employee;
import com.champion.EmsApplication.entity.Salary;
import com.champion.EmsApplication.entity.SalaryStatus;
import com.champion.EmsApplication.exception.ResourceNotFoundException;
import com.champion.EmsApplication.mapper.SalaryMapper;
import com.champion.EmsApplication.repository.EmployeeRepository;
import com.champion.EmsApplication.repository.SalaryRepository;
import com.champion.EmsApplication.service.SalaryService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SalaryServiceImpl implements SalaryService {

    private final SalaryRepository salaryRepository;
    private final EmployeeRepository employeeRepository;
    private final SalaryMapper salaryMapper;

    public SalaryServiceImpl(
            SalaryRepository salaryRepository,
            EmployeeRepository employeeRepository,
            SalaryMapper salaryMapper) {

        this.salaryRepository = salaryRepository;
        this.employeeRepository = employeeRepository;
        this.salaryMapper = salaryMapper;
    }

    @Override
    public SalaryResponseDto createSalary(
            SalaryRequestDto request) {

        Employee employee =
                employeeRepository.findById(
                        request.getEmployeeId()
                ).orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee Not Found with id: "
                                        + request.getEmployeeId()
                        ));

        boolean salaryExists =
                salaryRepository.existsByEmployeeIdAndMonth(
                        request.getEmployeeId(),
                        request.getMonth()
                );

        if (salaryExists) {
            throw new IllegalArgumentException(
                    "Salary already exists for employee "
                            + request.getEmployeeId()
                            + " for month "
                            + request.getMonth()
            );
        }

        Salary salary = new Salary();

        salary.setEmployee(employee);

        salary.setMonth(
                request.getMonth()
        );

        salary.setBasicSalary(
                request.getBasicSalary()
        );

        salary.setAllowance(
                request.getAllowance()
        );

        salary.setDeduction(
                request.getDeduction()
        );

        // Net Salary Calculation
        double netSalary =
                request.getBasicSalary()
                        + request.getAllowance()
                        - request.getDeduction();

        salary.setNetSalary(netSalary);

        // Newly generated salary is always pending
        salary.setStatus(
                SalaryStatus.PENDING
        );

        Salary savedSalary =
                salaryRepository.save(salary);

        return salaryMapper.toResponseDto(
                savedSalary
        );
    }

    @Override
    public List<SalaryResponseDto> getAllSalaries() {

        return salaryRepository.findAll()
                .stream()
                .map(salaryMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public SalaryResponseDto getSalaryById(
            Long id) {

        Salary salary =
                salaryRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Salary Not Found with id: "
                                                + id
                                ));

        return salaryMapper.toResponseDto(
                salary
        );
    }

    @Override
    public List<SalaryResponseDto> getEmployeeSalaries(
            Long employeeId) {

        if (!employeeRepository.existsById(employeeId)) {
            throw new ResourceNotFoundException(
                    "Employee Not Found with id: "
                            + employeeId
            );
        }

        return salaryRepository
                .findByEmployeeId(employeeId)
                .stream()
                .map(salaryMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public SalaryResponseDto updateSalaryStatus(
            Long id,
            SalaryStatus status) {

        Salary salary =
                salaryRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Salary Not Found with id: "
                                                + id
                                ));

        if (salary.getStatus() == SalaryStatus.PAID
                && status == SalaryStatus.PENDING) {

            throw new IllegalArgumentException(
                    "Paid salary cannot be changed back to pending"
            );
        }

        salary.setStatus(status);

        Salary updatedSalary =
                salaryRepository.save(salary);

        return salaryMapper.toResponseDto(
                updatedSalary
        );
    }
}