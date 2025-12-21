package com.zisco.app.smart.classroom.service.impl;

import com.zisco.app.smart.classroom.dto.response.ScheduleResponse;
import com.zisco.app.smart.classroom.mapper.ScheduleMapper;
import com.zisco.app.smart.classroom.repository.ScheduleRepository;
import com.zisco.app.smart.classroom.service.ScheduleService;
import com.zisco.app.smart.classroom.validator.ScheduleValidatorService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@AllArgsConstructor
public class ScheduleServiceImpl implements ScheduleService {

    private final ScheduleRepository repository;
    private final ScheduleMapper mapper;
    private final ScheduleValidatorService validator;


    // @Override
    public Flux<ScheduleResponse> getByClassroomId(Long classroomId) {
        return repository.getByClassroomId(classroomId)
                .map(mapper::toResponse);
    }

    @Override
    public Mono<ScheduleResponse> getById(Long id) {
        return validator.findByIdOrError(id)
                .map(mapper::toResponse);
    }
}
