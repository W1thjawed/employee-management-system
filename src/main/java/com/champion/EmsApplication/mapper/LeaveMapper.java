package com.champion.EmsApplication.mapper;

import com.champion.EmsApplication.dto.response.LeaveResponseDto;
import com.champion.EmsApplication.entity.Leave;
import org.springframework.stereotype.Component;

@Component
public class LeaveMapper {

    public LeaveResponseDto toResponseDto(Leave leave) {

        LeaveResponseDto dto =
                new LeaveResponseDto();

        dto.setId(leave.getId());

        dto.setEmployeeId(
                leave.getEmployee().getId()
        );

        dto.setEmployeeName(
                leave.getEmployee().getName()
        );

        dto.setStartDate(
                leave.getStartDate()
        );

        dto.setEndDate(
                leave.getEndDate()
        );

        dto.setReason(
                leave.getReason()
        );

        dto.setStatus(
                leave.getStatus()
        );

        return dto;
    }
}