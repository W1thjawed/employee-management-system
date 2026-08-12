package com.champion.EmsApplication.service.impl;

import com.champion.EmsApplication.dto.request.LeaveRequestDto;
import com.champion.EmsApplication.dto.response.LeaveResponseDto;
import com.champion.EmsApplication.entity.Employee;
import com.champion.EmsApplication.entity.Leave;
import com.champion.EmsApplication.entity.LeaveStatus;
import com.champion.EmsApplication.exception.ResourceNotFoundException;
import com.champion.EmsApplication.mapper.LeaveMapper;
import com.champion.EmsApplication.repository.EmployeeRepository;
import com.champion.EmsApplication.repository.LeaveRepository;
import com.champion.EmsApplication.service.LeaveService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LeaveServiceImpl implements LeaveService {

    private final LeaveRepository leaveRepository;
    private final EmployeeRepository employeeRepository;
    private final LeaveMapper leaveMapper;

    public LeaveServiceImpl(
            LeaveRepository leaveRepository,
            EmployeeRepository employeeRepository,
            LeaveMapper leaveMapper ) {

        this.leaveRepository = leaveRepository;
        this.employeeRepository = employeeRepository;
        this.leaveMapper = leaveMapper;
    }

    @Override
    public LeaveResponseDto applyLeave(
            LeaveRequestDto request) {

        Employee employee =
                employeeRepository.findById(
                        request.getEmployeeId()

                ).orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee Not Found with id: "
                                        + request.getEmployeeId()
                        ));

        if (request.getEndDate()
                .isBefore(request.getStartDate())) {

            throw new IllegalArgumentException(
                    "End date cannot be before start date"
            );
        }

        boolean leaveExists =
                leaveRepository
                        .existsByEmployeeIdAndStartDateLessThanEqualAndEndDateGreaterThanEqual(
                                request.getEmployeeId(),
                                request.getEndDate(),
                                request.getStartDate()
                        );

        if (leaveExists) {

            throw new IllegalArgumentException(
                    "Employee already has a leave during this period"
            );
        }

        Leave leave = new Leave();

        leave.setEmployee(employee);
        leave.setStartDate(request.getStartDate());
        leave.setEndDate(request.getEndDate());
        leave.setReason(request.getReason());

        leave.setStatus(LeaveStatus.PENDING);

        Leave savedLeave =
                leaveRepository.save(leave);

        return leaveMapper.toResponseDto(savedLeave);
    }

    @Override
    public List<LeaveResponseDto> getAllLeaves() {

        return leaveRepository.findAll()
                .stream()
                .map(leaveMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public LeaveResponseDto getLeaveById(Long id) {

        Leave leave =
                leaveRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Leave Not Found with id: "
                                                + id
                                ));

        return leaveMapper.toResponseDto(leave);
    }

    @Override
    public List<LeaveResponseDto> getEmployeeLeaves(
            Long employeeId) {

        if (!employeeRepository.existsById(employeeId)) {
            throw new ResourceNotFoundException(
                    "Employee Not Found with id: "
                            + employeeId
            );
        }

        return leaveRepository
                .findByEmployeeId(employeeId)
                .stream()
                .map(leaveMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public LeaveResponseDto updateLeaveStatus(
            Long id,
            LeaveStatus status) {

        Leave leave =
                leaveRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Leave Not Found with id: "
                                                + id
                                ));

        leave.setStatus(status);

        Leave updatedLeave =
                leaveRepository.save(leave);

        return leaveMapper.toResponseDto(
                updatedLeave
        );
    }
}
