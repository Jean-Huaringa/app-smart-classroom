package com.zisco.app.smart.classroom.dto.response;

import java.time.LocalDateTime;

public record ClassroomResponse(
        Long id,
        Long campusId,
        String classCode,
        String description,
        Integer capacity,
        String features,
        String floor,
        Boolean isEnabled,
        Boolean isDeleted,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
