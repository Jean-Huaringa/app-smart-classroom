package com.zisco.app.smart.classroom.service;

import com.zisco.app.smart.classroom.common.PaginatedResponse;
import com.zisco.app.smart.classroom.dto.request.ReservationRequest;
import com.zisco.app.smart.classroom.dto.response.ReservationResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDate;

public interface ReservationService {
    Flux<ReservationResponse> getByAllDay(Long userId, Long statusId, LocalDate day);

    Flux<ReservationResponse> getByAllDayFuture(Long userId, Long statusId, LocalDate day);

    Mono<ReservationResponse> getById(Long id);

    Mono<ReservationResponse> add(ReservationRequest request);

    Mono<ReservationResponse> updateStatusById(Long id, Long statusId);
}
