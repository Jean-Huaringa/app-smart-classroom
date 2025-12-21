package com.zisco.app.smart.classroom.dto.response;

import java.time.LocalDateTime;

public record AppResponse(
        Long id,
        String name,
        String description,
        Boolean isEnabled,
        Boolean isDeleted,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
