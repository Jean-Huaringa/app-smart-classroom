package com.zisco.app.smart.classroom.dto.request;

public record ClassroomRequest(
        Long id,
        Long campusId,
        String classCode,
        String description,
        Integer capacity,
        String features,
        String floor
) {
}
