package com.zisco.app.smart.classroom.dto.response;

import java.time.LocalDateTime;

public record UserResponse(
        Long id,
        Long roleId,
        String firebaseUid,
        Long institutionId,
        String name,
        String email,
        String password,
        String photoUrl,
        Boolean isEnabled,
        Boolean isDeleted,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
