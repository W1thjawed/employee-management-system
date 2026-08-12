package com.champion.EmsApplication.service;

import com.champion.EmsApplication.dto.request.LeaveRequestDto;
import com.champion.EmsApplication.dto.response.LeaveResponseDto;
import com.champion.EmsApplication.entity.LeaveStatus;

import java.util.List;

public interface LeaveService {

    LeaveResponseDto applyLeave(
            LeaveRequestDto request);

    List<LeaveResponseDto> getAllLeaves();

    LeaveResponseDto getLeaveById(Long id);

    List<LeaveResponseDto> getEmployeeLeaves(
            Long employeeId);

    LeaveResponseDto updateLeaveStatus(
            Long id,
            LeaveStatus status);
}