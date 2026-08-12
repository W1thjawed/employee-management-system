package com.champion.EmsApplication.controller;

import com.champion.EmsApplication.dto.request.AttendanceRequestDto;
import com.champion.EmsApplication.dto.response.AttendanceResponseDto;
import com.champion.EmsApplication.service.AttendanceService;
import com.champion.EmsApplication.until.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;

    public AttendanceController(
            AttendanceService attendanceService) {

        this.attendanceService = attendanceService;
    }

    @PostMapping
    public ApiResponse<AttendanceResponseDto>
    markAttendance(
            @Valid @RequestBody AttendanceRequestDto request) {

        return new ApiResponse<>(
                true,
                "Attendance marked successfully",
                attendanceService.markAttendance(request)
        );
    }

    @GetMapping
    public ApiResponse<List<AttendanceResponseDto>>
    getAllAttendance() {

        return new ApiResponse<>(
                true,
                "Attendance fetched successfully",
                attendanceService.getAllAttendance()
        );
    }

    @GetMapping("/{id}")
    public ApiResponse<AttendanceResponseDto>
    getAttendanceById(@PathVariable Long id) {

        return new ApiResponse<>(
                true,
                "Attendance fetched successfully",
                attendanceService.getAttendanceById(id)
        );
    }

    @GetMapping("/employee/{employeeId}")
    public ApiResponse<List<AttendanceResponseDto>>
    getEmployeeAttendance(
            @PathVariable Long employeeId) {

        return new ApiResponse<>(
                true,
                "Employee attendance fetched successfully",
                attendanceService.getEmployeeAttendance(
                        employeeId
                )
        );
    }

    @GetMapping("/date/{date}")
    public ApiResponse<List<AttendanceResponseDto>>
    getAttendanceByDate(
            @PathVariable LocalDate date) {

        return new ApiResponse<>(
                true,
                "Attendance fetched successfully",
                attendanceService.getAttendanceByDate(date)
        );
    }
}