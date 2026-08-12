package com.champion.EmsApplication.service.impl;

import com.champion.EmsApplication.dto.request.AttendanceRequestDto;
import com.champion.EmsApplication.dto.response.AttendanceResponseDto;
import com.champion.EmsApplication.entity.Attendance;
import com.champion.EmsApplication.entity.Employee;
import com.champion.EmsApplication.exception.ResourceNotFoundException;
import com.champion.EmsApplication.mapper.AttendanceMapper;
import com.champion.EmsApplication.repository.AttendanceRepository;
import com.champion.EmsApplication.repository.EmployeeRepository;
import com.champion.EmsApplication.service.AttendanceService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AttendanceServiceImpl
        implements AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final EmployeeRepository employeeRepository;
    private final AttendanceMapper attendanceMapper;

    public AttendanceServiceImpl(
            AttendanceRepository attendanceRepository,
            EmployeeRepository employeeRepository,
            AttendanceMapper attendanceMapper) {

        this.attendanceRepository = attendanceRepository;
        this.employeeRepository = employeeRepository;
        this.attendanceMapper = attendanceMapper;
    }

    @Override
    public AttendanceResponseDto markAttendance(
            AttendanceRequestDto request) {

        Employee employee =
                employeeRepository.findById(
                        request.getEmployeeId()
                ).orElseThrow(() ->
                        new ResourceNotFoundException(
                                "Employee Not Found with id: "
                                        + request.getEmployeeId()
                        ));

        if (attendanceRepository.existsByEmployeeIdAndAttendanceDate(
                request.getEmployeeId(),
                request.getAttendanceDate()
        )) {

            throw new IllegalArgumentException(
                    "Attendance already exists for employee "
                            + request.getEmployeeId()
                            + " on "
                            + request.getAttendanceDate()
            );
        }

        Attendance attendance = new Attendance();

        attendance.setEmployee(employee);
        attendance.setAttendanceDate(
                request.getAttendanceDate()
        );
        attendance.setCheckIn(
                request.getCheckIn()
        );
        attendance.setCheckOut(
                request.getCheckOut()
        );
        attendance.setStatus(
                request.getStatus()
        );

        Attendance savedAttendance =
                attendanceRepository.save(attendance);

        return attendanceMapper.toResponseDto(
                savedAttendance
        );
    }

    @Override
    public List<AttendanceResponseDto> getAllAttendance() {

        return attendanceRepository.findAll()
                .stream()
                .map(attendanceMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public AttendanceResponseDto getAttendanceById(
            Long id) {

        Attendance attendance =
                attendanceRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Attendance Not Found with id: "
                                                + id
                                ));

        return attendanceMapper.toResponseDto(attendance);
    }

    @Override
    public List<AttendanceResponseDto>
    getEmployeeAttendance(Long employeeId) {

        if (!employeeRepository.existsById(employeeId)) {
            throw new ResourceNotFoundException(
                    "Employee Not Found with id: "
                            + employeeId
            );
        }

        return attendanceRepository
                .findByEmployeeId(employeeId)
                .stream()
                .map(attendanceMapper::toResponseDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<AttendanceResponseDto>
    getAttendanceByDate(LocalDate date) {

        return attendanceRepository
                .findByAttendanceDate(date)
                .stream()
                .map(attendanceMapper::toResponseDto)
                .collect(Collectors.toList());
    }
}
