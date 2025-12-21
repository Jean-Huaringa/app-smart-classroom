package com.zisco.app.smart.classroom.dto.response;

import java.time.LocalDate;
import java.time.LocalTime;

public record ScheduleResponse (
        Long id,
        Long classroomId,
        LocalDate day,
        LocalTime startTime,
        LocalTime endTime
){
}
