package com.champion.EmsApplication.service;

import com.champion.EmsApplication.dto.request.AttendanceRequestDto;
import com.champion.EmsApplication.dto.response.AttendanceResponseDto;

import java.time.LocalDate;
import java.util.List;

public interface AttendanceService {

    AttendanceResponseDto markAttendance(
            AttendanceRequestDto request);

    List<AttendanceResponseDto> getAllAttendance();

    AttendanceResponseDto getAttendanceById(Long id);

    List<AttendanceResponseDto> getEmployeeAttendance(
            Long employeeId);

    List<AttendanceResponseDto> getAttendanceByDate(
            LocalDate date);
}
