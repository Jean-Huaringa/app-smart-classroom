package com.zisco.app.smart.classroom.service.impl;

import com.zisco.app.smart.classroom.common.PaginatedResponse;
import com.zisco.app.smart.classroom.dto.request.ClassroomRequest;
import com.zisco.app.smart.classroom.dto.response.ClassroomResponse;
import com.zisco.app.smart.classroom.mapper.ClassroomMapper;
import com.zisco.app.smart.classroom.model.Classroom;
import com.zisco.app.smart.classroom.repository.ClassroomRepository;
import com.zisco.app.smart.classroom.service.ClassroomService;
import com.zisco.app.smart.classroom.validator.ClassroomValidatorService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class ClassroomServiceImpl implements ClassroomService {

    private final ClassroomRepository repository;
    private final ClassroomMapper mapper;
    private final ClassroomValidatorService validator;

    @Override
    public Flux<ClassroomResponse> getByAll(Long campusId, Long appId, LocalDate day) {
        return repository.getAll( campusId, appId, day)
                .map(mapper::toResponse);
    }

    @Override
    public Mono<ClassroomResponse> getById(Long id) {
        return validator.findByIdOrError(id)
                .map(mapper::toResponse);
    }

}
