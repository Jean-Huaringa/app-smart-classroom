package com.zisco.app.smart.classroom.service;

import com.zisco.app.smart.classroom.dto.response.ScheduleResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ScheduleService {
    Flux<ScheduleResponse> getByClassroomId(Long classroomId);
    Mono<ScheduleResponse> getById(Long classroomId);
}
