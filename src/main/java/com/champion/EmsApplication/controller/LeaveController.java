package com.champion.EmsApplication.controller;

import com.champion.EmsApplication.dto.request.LeaveRequestDto;
import com.champion.EmsApplication.dto.response.LeaveResponseDto;
import com.champion.EmsApplication.entity.LeaveStatus;
import com.champion.EmsApplication.service.LeaveService;
import com.champion.EmsApplication.until.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leaves")
public class LeaveController {

    private final LeaveService leaveService;

    public LeaveController(LeaveService leaveService) {
        this.leaveService = leaveService;
    }

    @PostMapping
    public ApiResponse<LeaveResponseDto> applyLeave(
            @Valid @RequestBody LeaveRequestDto request) {

        return new ApiResponse<>(
                true,
                "Leave applied successfully",
                leaveService.applyLeave(request)
        );
    }

    @GetMapping
    public ApiResponse<List<LeaveResponseDto>>
    getAllLeaves() {

        return new ApiResponse<>(
                true,
                "Leaves fetched successfully",
                leaveService.getAllLeaves()
        );
    }

    @GetMapping("/{id}")
    public ApiResponse<LeaveResponseDto>
    getLeaveById(@PathVariable Long id) {

        return new ApiResponse<>(
                true,
                "Leave fetched successfully",
                leaveService.getLeaveById(id)
        );
    }

    @GetMapping("/employee/{employeeId}")
    public ApiResponse<List<LeaveResponseDto>>
    getEmployeeLeaves(
            @PathVariable Long employeeId) {

        return new ApiResponse<>(
                true,
                "Employee leaves fetched successfully",
                leaveService.getEmployeeLeaves(employeeId)
        );
    }

    @PutMapping("/{id}/status")
    public ApiResponse<LeaveResponseDto>
    updateLeaveStatus(
            @PathVariable Long id,
            @RequestParam LeaveStatus status) {

        return new ApiResponse<>(
                true,
                "Leave status updated successfully",
                leaveService.updateLeaveStatus(
                        id,
                        status
                )
        );
    }
}