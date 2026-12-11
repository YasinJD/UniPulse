package com.cortex.unipulse.appeal.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record AppealDto(
        UUID id,
        String message,
        String category,
        String priority,
        String status,
        String building,
        String responsibleDepartment,
        LocalDateTime createdAt
) {
}
