package com.champion.EmsApplication.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class DepartmentRequestDto {

    @NotBlank(message = "Department name is required")
    @Size(min = 2, max = 100,
            message = "Department name must be between 2 and 100 characters")
    private String name;

    @NotBlank(message = "Department description is required")
    @Size(min = 5, max = 255,
            message = "Department description must be between 5 and 255 characters")
    private String description;
}