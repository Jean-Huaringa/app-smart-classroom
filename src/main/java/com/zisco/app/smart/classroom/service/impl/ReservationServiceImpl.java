package com.zisco.app.smart.classroom.service.impl;

import com.zisco.app.smart.classroom.common.PaginatedResponse;
import com.zisco.app.smart.classroom.dto.request.ReservationRequest;
import com.zisco.app.smart.classroom.dto.response.ReservationResponse;
import com.zisco.app.smart.classroom.mapper.ReservationMapper;
import com.zisco.app.smart.classroom.model.Reservation;
import com.zisco.app.smart.classroom.repository.ReservationRepository;
import com.zisco.app.smart.classroom.service.ReservationService;
import com.zisco.app.smart.classroom.validator.ReservationValidatorService;
import lombok.AllArgsConstructor;
import org.springframework.cglib.core.Local;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class ReservationServiceImpl implements ReservationService {

    private final ReservationRepository repository;
    private final ReservationMapper mapper;
    private final ReservationValidatorService validator;

    @Override
    public Flux<ReservationResponse> getByAllDay(Long userId, Long statusId, LocalDate day) {
        return repository.getAll(userId, statusId, day, null)
                .map(mapper::toResponse);
    }

    @Override
    public Flux<ReservationResponse> getByAllDayFuture(Long userId, Long statusId, LocalDate day) {
        return repository.getAll(userId, statusId, null, day)
                .map(mapper::toResponse);
    }


    @Override
    public Mono<ReservationResponse> getById(Long id) {
        return validator.findByIdOrError(id)
                .map(mapper::toResponse);
    }

    @Override
    public Mono<ReservationResponse> add(ReservationRequest request) {
        Reservation entity = mapper.toEntity(request);
        entity.setIsEnabled(true);
        entity.setIsDeleted(false);
        entity.setStatusId(1L);

        return validator.validateData(entity)
                .then( // Falta revisar esto
                        repository.save(entity)
                                .map(mapper::toResponse)
                );
    }

    @Override
    public Mono<ReservationResponse> updateStatusById(Long id, Long statusId) {
        return validator.findByIdOrError(id)
                .flatMap(reservation -> {
                    reservation.setStatusId(statusId);
                    reservation.setUpdatedAt(LocalDateTime.now());
                    return repository.save(reservation);
                })
                .map(mapper::toResponse);
    }

}
