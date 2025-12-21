package com.zisco.app.smart.classroom.dto.request;

import java.time.LocalDate;
import java.time.LocalTime;

public record ReservationRequest(
        Long id,
        Long classroomId,
        Long userId,
        LocalDate day,
        LocalTime startTime,
        LocalTime endTime,
        Long statusId
) {
}
