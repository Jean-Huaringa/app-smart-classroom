package com.zisco.app.smart.classroom.service;

import com.zisco.app.smart.classroom.common.PaginatedResponse;
import com.zisco.app.smart.classroom.dto.request.ClassroomRequest;
import com.zisco.app.smart.classroom.dto.response.ClassroomResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDate;

public interface ClassroomService {
    Flux<ClassroomResponse> getByAll(Long campusId, Long appId, LocalDate day);

    Mono<ClassroomResponse> getById(Long id);

}
