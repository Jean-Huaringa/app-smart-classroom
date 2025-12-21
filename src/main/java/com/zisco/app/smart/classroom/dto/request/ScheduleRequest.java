package com.zisco.app.smart.classroom.dto.request;

import java.time.LocalDate;
import java.time.LocalTime;

public record ScheduleRequest (
        Long id,
        Long classroomId,
        LocalDate day,
        LocalTime startTime,
        LocalTime endTime
){
}
