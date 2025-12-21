package com.zisco.app.smart.classroom.dto.response;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public record ReservationResponse(
        Long id,
        Long classroomId,
        Long userId,
        LocalDate day,
        LocalTime startTime,
        LocalTime endTime,
        Long statusId,
        Boolean isEnabled,
        Boolean isDeleted,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}
