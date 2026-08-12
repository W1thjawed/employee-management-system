package com.champion.EmsApplication.mapper;

import com.champion.EmsApplication.dto.response.AttendanceResponseDto;
import com.champion.EmsApplication.entity.Attendance;
import org.springframework.stereotype.Component;

@Component
public class AttendanceMapper {

    public AttendanceResponseDto toResponseDto(
            Attendance attendance) {

        AttendanceResponseDto dto =
                new AttendanceResponseDto();

        dto.setId(attendance.getId());

        dto.setEmployeeId(
                attendance.getEmployee().getId()
        );

        dto.setEmployeeName(
                attendance.getEmployee().getName()
        );

        dto.setAttendanceDate(
                attendance.getAttendanceDate()
        );

        dto.setCheckIn(
                attendance.getCheckIn()
        );

        dto.setCheckOut(
                attendance.getCheckOut()
        );

        dto.setStatus(
                attendance.getStatus()
        );

        return dto;
    }
}
